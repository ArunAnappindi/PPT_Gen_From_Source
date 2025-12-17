package com.pptgen.controller;

import com.pptgen.dto.GeneratePresentationRequest;
import com.pptgen.dto.PresentationResponse;
import com.pptgen.model.Presentation;
import com.pptgen.service.PresentationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.io.File;
import java.util.List;
import java.util.stream.Collectors;

/**
 * REST API controller for presentation generation
 */
@RestController
@RequestMapping("/api/presentations")
@RequiredArgsConstructor
@Slf4j
public class PresentationController {

  private final PresentationService presentationService;

  /**
   * Generate a new presentation
   */
  @PostMapping("/generate")
  public ResponseEntity<PresentationResponse> generatePresentation(
      @Valid @RequestBody GeneratePresentationRequest request) {
    log.info("Received presentation generation request with {} URLs", request.getUrls().size());

    try {
      Presentation presentation = presentationService.createPresentationJob(request);
      return ResponseEntity.accepted()
          .body(PresentationResponse.fromEntity(presentation));
    } catch (IllegalArgumentException e) {
      log.error("Invalid request: {}", e.getMessage());
      return ResponseEntity.badRequest().build();
    } catch (Exception e) {
      log.error("Error generating presentation", e);
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
    }
  }

  /**
   * Get presentation by ID
   */
  @GetMapping("/{id}")
  public ResponseEntity<PresentationResponse> getPresentation(@PathVariable Long id) {
    try {
      Presentation presentation = presentationService.getPresentation(id);
      return ResponseEntity.ok(PresentationResponse.fromEntity(presentation));
    } catch (IllegalArgumentException e) {
      log.error("Presentation not found: {}", e.getMessage());
      return ResponseEntity.notFound().build();
    }
  }

  /**
   * Get all presentations
   */
  @GetMapping
  public ResponseEntity<List<PresentationResponse>> getAllPresentations() {
    List<Presentation> presentations = presentationService.getAllPresentations();
    List<PresentationResponse> responses = presentations.stream()
        .map(PresentationResponse::fromEntity)
        .collect(Collectors.toList());
    return ResponseEntity.ok(responses);
  }

  /**
   * Get presentations by status
   */
  @GetMapping("/status/{status}")
  public ResponseEntity<List<PresentationResponse>> getPresentationsByStatus(
      @PathVariable String status) {
    try {
      Presentation.PresentationStatus presentationStatus = Presentation.PresentationStatus.valueOf(status.toUpperCase());
      List<Presentation> presentations = presentationService.getPresentationsByStatus(presentationStatus);
      List<PresentationResponse> responses = presentations.stream()
          .map(PresentationResponse::fromEntity)
          .collect(Collectors.toList());
      return ResponseEntity.ok(responses);
    } catch (IllegalArgumentException e) {
      log.error("Invalid status: {}", status);
      return ResponseEntity.badRequest().build();
    }
  }

  /**
   * Download generated presentation
   */
  @GetMapping("/{id}/download")
  public ResponseEntity<Resource> downloadPresentation(@PathVariable Long id) {
    try {
      Presentation presentation = presentationService.getPresentation(id);

      if (presentation.getFilePath() == null) {
        log.error("No file path for presentation ID: {}", id);
        return ResponseEntity.notFound().build();
      }

      if (!Presentation.PresentationStatus.COMPLETED.equals(presentation.getStatus())) {
        log.error("Presentation ID {} is not ready for download. Status: {}", id, presentation.getStatus());
        return ResponseEntity.badRequest().build();
      }

      File file = new File(presentation.getFilePath());
      if (!file.exists()) {
        log.error("File not found: {}", presentation.getFilePath());
        return ResponseEntity.notFound().build();
      }

      Resource resource = new FileSystemResource(file);

      return ResponseEntity.ok()
          .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + file.getName() + "\"")
          .header(HttpHeaders.CONTENT_TYPE, "application/vnd.openxmlformats-officedocument.presentationml.presentation")
          .body(resource);

    } catch (IllegalArgumentException e) {
      log.error("Presentation not found: {}", e.getMessage());
      return ResponseEntity.notFound().build();
    } catch (Exception e) {
      log.error("Error downloading presentation", e);
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
    }
  }
}

