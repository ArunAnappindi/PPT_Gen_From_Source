package com.pptgen.exception;

/**
 * Exception thrown when invalid URL is provided
 */
public class InvalidUrlException extends PptGeneratorException {

  private final String url;

  public InvalidUrlException(String url) {
    super("Invalid URL provided: " + url);
    this.url = url;
  }

  public String getUrl() {
    return url;
  }
}

