package com.pptgen.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

/**
 * Entity representing a presentation generation job
 */
@Entity
@Table(name = "presentations")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Presentation {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private String title;

  @Column(length = 2000)
  private String description;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private PresentationStatus status;

  // Allow filePath to be null when job is first created; it will be set after generation
  @Column
  private String filePath;

  @Column(length = 5000)
  private String sourceUrls; // JSON array of URLs

  @Column(length = 5000)
  private String errorMessage;

  @Column(nullable = false)
  private LocalDateTime createdAt;

  @Column(nullable = false)
  private LocalDateTime updatedAt;

  @PrePersist
  protected void onCreate() {
    createdAt = LocalDateTime.now();
    updatedAt = LocalDateTime.now();
  }

  @PreUpdate
  protected void onUpdate() {
    updatedAt = LocalDateTime.now();
  }

  /**
   * Enum for presentation generation status
   */
  public enum PresentationStatus {
    PENDING,
    PROCESSING,
    COMPLETED,
    FAILED
  }
}
