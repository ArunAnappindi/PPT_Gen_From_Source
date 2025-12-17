package com.pptgen.exception;

/**
 * Base exception for PPT Generator application
 */
public class PptGeneratorException extends RuntimeException {

  public PptGeneratorException(String message) {
    super(message);
  }

  public PptGeneratorException(String message, Throwable cause) {
    super(message, cause);
  }
}

