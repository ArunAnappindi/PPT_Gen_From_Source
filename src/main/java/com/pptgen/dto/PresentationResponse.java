package com.pptgen.dto;

import com.pptgen.model.Presentation;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

/**
 * DTO for presentation response
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PresentationResponse {

  private Long id;

  private String title;

  private String description;

  private String status;

  private String downloadUrl;

  private String errorMessage;

  private LocalDateTime createdAt;

  private LocalDateTime updatedAt;

  /**
   * Convert Presentation entity to response DTO
   */
  public static PresentationResponse fromEntity(Presentation presentation) {
    return PresentationResponse.builder()
        .id(presentation.getId())
        .title(presentation.getTitle())
        .description(presentation.getDescription())
        .status(presentation.getStatus().toString())
        .downloadUrl(presentation.getFilePath() != null ? "/api/presentations/" + presentation.getId() + "/download" : null)
        .errorMessage(presentation.getErrorMessage())
        .createdAt(presentation.getCreatedAt())
        .updatedAt(presentation.getUpdatedAt())
        .build();
  }
}

