package com.pptgen.service;

import com.pptgen.dto.ExtractedContent;
import com.pptgen.exception.PresentationGenerationException;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.xslf.usermodel.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * Service for generating PowerPoint presentations using Apache POI
 */
@Service
@Slf4j
public class PresentationGeneratorService {

  @Value("${pptgen.upload-dir:./uploads}")
  private String uploadDir;

  // Use Double for POI's setFontSize which expects Double
  private static final double TITLE_FONT_SIZE = 44.0;
  private static final double HEADING_FONT_SIZE = 32.0;
  private static final double BODY_FONT_SIZE = 18.0;
  private static final double BULLET_FONT_SIZE = 16.0;

  /**
   * Generate PowerPoint presentation from extracted content
   */
  public String generatePresentation(String presentationTitle,
                                     List<ExtractedContent> contents,
                                     boolean includeSummary,
                                     boolean includeGlossary,
                                     boolean includeReferences) {
    log.info("Starting presentation generation with {} sources", contents.size());

    try {
      // Ensure upload directory exists
      Files.createDirectories(Paths.get(uploadDir));

      // Create presentation
      XMLSlideShow presentation = new XMLSlideShow();
      presentation.setPageSize(new java.awt.Dimension(960, 720));

      // Add slides
      addTitleSlide(presentation, presentationTitle);

      // Add content slides for each URL
      for (int i = 0; i < contents.size(); i++) {
        ExtractedContent content = contents.get(i);
        if (content.isSuccessful()) {
          addContentSlides(presentation, content, i + 1);
        }
      }

      // Add optional slides
      if (includeSummary) {
        addSummarySlide(presentation, contents);
      }

      if (includeGlossary) {
        addGlossarySlides(presentation, contents);
      }

      if (includeReferences) {
        addReferencesSlide(presentation, contents);
      }

      // Add conclusion slide
      addConclusionSlide(presentation);

      // Save presentation
      String filename = generateFileName(presentationTitle);
      String filePath = Paths.get(uploadDir, filename).toString();

      try (FileOutputStream fos = new FileOutputStream(filePath)) {
        presentation.write(fos);
      }

      log.info("Presentation generated successfully: {}", filePath);
      return filePath;

    } catch (IOException e) {
      log.error("Error generating presentation", e);
      throw new PresentationGenerationException("IOException occurred during generation", e);
    } catch (Exception e) {
      log.error("Unexpected error during presentation generation", e);
      throw new PresentationGenerationException("Unexpected error during generation", e);
    }
  }

  /**
   * Add title slide
   */
  private void addTitleSlide(XMLSlideShow presentation, String title) {
    XSLFSlide slide = presentation.createSlide();

    // Set slide background color (safer across POI versions)
    XSLFBackground bg = slide.getBackground();
    bg.setFillColor(new java.awt.Color(41, 128, 185)); // Professional blue

    // Add title
    XSLFTextBox titleBox = slide.createTextBox();
    titleBox.setAnchor(new java.awt.Rectangle(50, 250, 860, 150));
    XSLFTextRun titleRun = titleBox.addNewTextParagraph().addNewTextRun();
    titleRun.setText(title);
    titleRun.setFontSize(Double.valueOf(TITLE_FONT_SIZE));
    titleRun.setFontColor(new java.awt.Color(255, 255, 255));
    titleRun.setBold(true);

    // Add subtitle
    XSLFTextBox subtitleBox = slide.createTextBox();
    subtitleBox.setAnchor(new java.awt.Rectangle(50, 450, 860, 100));
    XSLFTextRun subtitleRun = subtitleBox.addNewTextParagraph().addNewTextRun();
    subtitleRun.setText("Generated on " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("MMM dd, yyyy HH:mm")));
    subtitleRun.setFontSize(Double.valueOf(14.0));
    subtitleRun.setFontColor(new java.awt.Color(200, 200, 200));
  }

  /**
   * Add content slides for a single source
   */
  private void addContentSlides(XMLSlideShow presentation, ExtractedContent content, int sourceIndex) {
    // Slide 1: Title and description
    XSLFSlide slide1 = presentation.createSlide();
    addTitleAndContentSlide(slide1, "Source " + sourceIndex + ": " + content.getTitle(),
        content.getDescription() != null ? content.getDescription() : content.getUrl());

    // Slide 2: Key points
    if (!content.getKeyPoints().isEmpty()) {
      XSLFSlide slide2 = presentation.createSlide();
      addBulletSlide(slide2, "Key Points from Source " + sourceIndex,
          new ArrayList<>(content.getKeyPoints()));
    }

    // Slide 3: Summary
    String summary = truncateText(content.getMainContent(), 500);
    if (!summary.isEmpty()) {
      XSLFSlide slide3 = presentation.createSlide();
      addTitleAndContentSlide(slide3, "Summary: " + content.getTitle(), summary);
    }
  }

  /**
   * Add summary slide
   */
  private void addSummarySlide(XMLSlideShow presentation, List<ExtractedContent> contents) {
    List<String> summaryPoints = new ArrayList<>();
    summaryPoints.add("This presentation compiled content from " + contents.size() + " source(s)");

    for (int i = 0; i < Math.min(5, contents.size()); i++) {
      ExtractedContent content = contents.get(i);
      if (content.isSuccessful()) {
        summaryPoints.add("• " + content.getTitle());
      }
    }

    summaryPoints.add("For detailed information, please refer to the source URLs in the References slide.");

    XSLFSlide slide = presentation.createSlide();
    addBulletSlide(slide, "Overview", summaryPoints);
  }

  /**
   * Add glossary slides
   */
  private void addGlossarySlides(XMLSlideShow presentation, List<ExtractedContent> contents) {
    Map<String, String> glossary = new LinkedHashMap<>();

    for (ExtractedContent content : contents) {
      if (content.getTerms() != null) {
        for (String term : content.getTerms()) {
          if (!glossary.containsKey(term) && glossary.size() < 50) {
            glossary.put(term, "Key term from content");
          }
        }
      }
    }

    if (glossary.isEmpty()) {
      return;
    }

    // Split glossary into multiple slides
    List<String> glossaryList = new ArrayList<>(glossary.keySet());
    int itemsPerSlide = 10;

    for (int i = 0; i < glossaryList.size(); i += itemsPerSlide) {
      int end = Math.min(i + itemsPerSlide, glossaryList.size());
      List<String> slideItems = new ArrayList<>();
      slideItems.add("Important Terms:");
      slideItems.addAll(glossaryList.subList(i, end));

      XSLFSlide slide = presentation.createSlide();
      addBulletSlide(slide, "Glossary (Part " + (i / itemsPerSlide + 1) + ")", slideItems);
    }
  }

  /**
   * Add references slide
   */
  private void addReferencesSlide(XMLSlideShow presentation, List<ExtractedContent> contents) {
    List<String> references = new ArrayList<>();
    references.add("Sources used in this presentation:");

    for (int i = 0; i < contents.size(); i++) {
      ExtractedContent content = contents.get(i);
      if (content.isSuccessful()) {
        references.add((i + 1) + ". " + content.getUrl());
      }
    }

    XSLFSlide slide = presentation.createSlide();
    addBulletSlide(slide, "References", references);
  }

  /**
   * Add conclusion slide
   */
  private void addConclusionSlide(XMLSlideShow presentation) {
    XSLFSlide slide = presentation.createSlide();
    addTitleAndContentSlide(slide, "Thank You",
        "For more information, please refer to the source URLs listed in this presentation.");
  }

  /**
   * Add a slide with title and content
   */
  private void addTitleAndContentSlide(XSLFSlide slide, String title, String content) {
    // Add title
    XSLFTextBox titleBox = slide.createTextBox();
    titleBox.setAnchor(new java.awt.Rectangle(50, 30, 860, 60));
    XSLFTextParagraph titlePara = titleBox.addNewTextParagraph();
    // removed unsupported setLevel call
    XSLFTextRun titleRun = titlePara.addNewTextRun();
    titleRun.setText(title);
    titleRun.setFontSize(Double.valueOf(HEADING_FONT_SIZE));
    titleRun.setBold(true);
    titleRun.setFontColor(new java.awt.Color(41, 128, 185));

    // Add content
    XSLFTextBox contentBox = slide.createTextBox();
    contentBox.setAnchor(new java.awt.Rectangle(50, 110, 860, 580));
    XSLFTextParagraph contentPara = contentBox.addNewTextParagraph();
    // removed unsupported setLevel call
    XSLFTextRun contentRun = contentPara.addNewTextRun();
    contentRun.setText(content);
    contentRun.setFontSize(Double.valueOf(BODY_FONT_SIZE));
    contentRun.setFontColor(new java.awt.Color(50, 50, 50));

    // Removed unsupported TextAutofit/word wrap call for compatibility
  }

  /**
   * Add a bullet point slide
   */
  private void addBulletSlide(XSLFSlide slide, String title, List<String> bulletPoints) {
    // Add title
    XSLFTextBox titleBox = slide.createTextBox();
    titleBox.setAnchor(new java.awt.Rectangle(50, 30, 860, 60));
    XSLFTextParagraph titlePara = titleBox.addNewTextParagraph();
    // removed unsupported setLevel call
    XSLFTextRun titleRun = titlePara.addNewTextRun();
    titleRun.setText(title);
    titleRun.setFontSize(Double.valueOf(HEADING_FONT_SIZE));
    titleRun.setBold(true);
    titleRun.setFontColor(new java.awt.Color(41, 128, 185));

    // Add bullet points
    XSLFTextBox bulletBox = slide.createTextBox();
    bulletBox.setAnchor(new java.awt.Rectangle(50, 110, 860, 580));

    for (int i = 0; i < bulletPoints.size(); i++) {
      XSLFTextParagraph para = bulletBox.addNewTextParagraph();
      // removed unsupported setLevel call
      para.setBulletCharacter("•");
      XSLFTextRun run = para.addNewTextRun();
      run.setText(truncateText(bulletPoints.get(i), 200));
      run.setFontSize(Double.valueOf(BULLET_FONT_SIZE));
      run.setFontColor(new java.awt.Color(50, 50, 50));

      if (i > 15) break; // Limit bullets per slide
    }
  }

  /**
   * Generate filename for presentation
   */
  private String generateFileName(String title) {
    String sanitized = title
        .replaceAll("[^a-zA-Z0-9\\s]", "")
        .replaceAll("\\s+", "_")
        .toLowerCase();

    String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
    return sanitized + "_" + timestamp + ".pptx";
  }

  /**
   * Truncate text to specified length
   */
  private String truncateText(String text, int maxLength) {
    if (text == null || text.isEmpty()) {
      return "";
    }

    if (text.length() <= maxLength) {
      return text;
    }

    return text.substring(0, maxLength) + "...";
  }
}
