package com.pptgen.service;

import com.pptgen.dto.ExtractedContent;
import com.pptgen.dto.GeneratePresentationRequest;
import com.pptgen.model.Presentation;
import com.pptgen.repository.PresentationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.concurrent.CompletableFuture;

/**
 * Orchestration service for presentation generation workflow
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class PresentationService {

  private final PresentationRepository presentationRepository;
  private final ContentFetcherService contentFetcherService;
  private final ContentSummarizerService summarizerService;
  private final PresentationGeneratorService generatorService;

  /**
   * Create and process presentation generation request
   */
  public Presentation createPresentationJob(GeneratePresentationRequest request) {
    log.info("Creating presentation job with {} URLs", request.getUrls().size());

    // Validate URLs
    List<String> validUrls = new ArrayList<>();
    for (String url : request.getUrls()) {
      if (contentFetcherService.isValidUrl(url)) {
        validUrls.add(url);
      } else {
        log.warn("Invalid URL provided: {}", url);
      }
    }

    if (validUrls.isEmpty()) {
      log.error("No valid URLs provided");
      throw new IllegalArgumentException("No valid URLs provided in the request");
    }

    // Create presentation entity
    Presentation presentation = Presentation.builder()
        .title(request.getTitle())
        .description(request.getDescription())
        .status(Presentation.PresentationStatus.PENDING)
        .filePath("") // initialize empty to avoid NULL insertion on older schemas
        .build();

    Presentation savedPresentation = presentationRepository.save(presentation);
    log.info("Presentation job created with ID: {}", savedPresentation.getId());

    // Process asynchronously
    processPresentation(savedPresentation.getId(), validUrls, request);

    return savedPresentation;
  }

  /**
   * Async processing of presentation generation
   */
  @Async
  public void processPresentation(Long presentationId, List<String> urls, GeneratePresentationRequest request) {
    log.info("Starting async processing for presentation ID: {}", presentationId);

    try {
      Presentation presentation = presentationRepository.findById(presentationId)
          .orElseThrow(() -> new IllegalArgumentException("Presentation not found"));

      presentation.setStatus(Presentation.PresentationStatus.PROCESSING);
      presentationRepository.save(presentation);

      // Extract content from all URLs
      List<ExtractedContent> allContents = new ArrayList<>();
      List<String> failedUrls = new ArrayList<>();

      for (String url : urls) {
        try {
          ExtractedContent content = contentFetcherService.extractWebContent(url);
          allContents.add(content);
          log.info("Successfully extracted content from: {}", url);
        } catch (Exception e) {
          log.error("Failed to extract content from URL: {}", url, e);
          failedUrls.add(url);
        }
      }

      if (allContents.isEmpty()) {
        log.error("Failed to extract content from all URLs");
        presentation.setStatus(Presentation.PresentationStatus.FAILED);
        presentation.setErrorMessage("Failed to extract content from all provided URLs");
        presentationRepository.save(presentation);
        return;
      }

      // Generate presentation
      String filePath = generatorService.generatePresentation(
          presentation.getTitle(),
          allContents,
          request.isIncludeSummary(),
          request.isIncludeGlossary(),
          request.isIncludeReferences()
      );

      // Update presentation
      presentation.setStatus(Presentation.PresentationStatus.COMPLETED);
      presentation.setFilePath(filePath);

      if (!failedUrls.isEmpty()) {
        presentation.setErrorMessage("Partially completed. Failed URLs: " + String.join(", ", failedUrls));
      }

      presentationRepository.save(presentation);
      log.info("Presentation ID {} processed successfully", presentationId);

    } catch (Exception e) {
      log.error("Error processing presentation ID: {}", presentationId, e);
      try {
        Presentation presentation = presentationRepository.findById(presentationId)
            .orElseThrow(() -> new IllegalArgumentException("Presentation not found"));
        presentation.setStatus(Presentation.PresentationStatus.FAILED);
        presentation.setErrorMessage("Error during processing: " + e.getMessage());
        presentationRepository.save(presentation);
      } catch (Exception innerE) {
        log.error("Failed to update presentation status", innerE);
      }
    }
  }

  /**
   * Get presentation by ID
   */
  public Presentation getPresentation(Long id) {
    return presentationRepository.findById(id)
        .orElseThrow(() -> new IllegalArgumentException("Presentation not found with ID: " + id));
  }

  /**
   * Get all presentations
   */
  public List<Presentation> getAllPresentations() {
    return presentationRepository.findAll();
  }

  /**
   * Get presentations by status
   */
  public List<Presentation> getPresentationsByStatus(Presentation.PresentationStatus status) {
    return presentationRepository.findByStatusOrderByCreatedAtDesc(status);
  }
}

