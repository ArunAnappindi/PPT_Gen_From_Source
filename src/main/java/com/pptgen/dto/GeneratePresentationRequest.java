package com.pptgen.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;

/**
 * DTO for presentation generation request
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GeneratePresentationRequest {

  @NotEmpty(message = "URLs cannot be empty")
  private List<String> urls;

  @NotNull(message = "Title cannot be null")
  private String title;

  private String description;

  private boolean includeSummary = true;

  private boolean includeGlossary = true;

  private boolean includeReferences = true;
}

