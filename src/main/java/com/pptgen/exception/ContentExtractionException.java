package com.pptgen.exception;

/**
 * Exception thrown when URL content cannot be fetched or extracted
 */
public class ContentExtractionException extends PptGeneratorException {

  private final String url;

  public ContentExtractionException(String url, String message) {
    super("Failed to extract content from URL: " + url + ". Reason: " + message);
    this.url = url;
  }

  public ContentExtractionException(String url, String message, Throwable cause) {
    super("Failed to extract content from URL: " + url + ". Reason: " + message, cause);
    this.url = url;
  }

  public String getUrl() {
    return url;
  }
}

