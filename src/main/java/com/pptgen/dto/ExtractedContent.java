package com.pptgen.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

/**
 * DTO for extracted content from a URL
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExtractedContent {

  private String url;

  private String title;

  private String description;

  private String mainContent;

  private List<String> keyPoints;

  private List<String> terms;

  private String contentType; // WEB, VIDEO, AUDIO

  private boolean successful;

  private String errorMessage;
}

