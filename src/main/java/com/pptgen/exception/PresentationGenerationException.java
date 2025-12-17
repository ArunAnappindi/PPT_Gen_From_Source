package com.pptgen.exception;

/**
 * Exception thrown when PPT generation fails
 */
public class PresentationGenerationException extends PptGeneratorException {

  public PresentationGenerationException(String message) {
    super("Failed to generate presentation: " + message);
  }

  public PresentationGenerationException(String message, Throwable cause) {
    super("Failed to generate presentation: " + message, cause);
  }
}

