package com.pptgen.service;

import com.pptgen.dto.ExtractedContent;
import com.pptgen.exception.ContentExtractionException;
import com.pptgen.exception.InvalidUrlException;
import lombok.extern.slf4j.Slf4j;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Service;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.*;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * Service for extracting content from various URL sources
 */
@Service
@Slf4j
public class ContentFetcherService {

  private static final String USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36";
  private static final int TIMEOUT_MS = 15000;
  private static final Pattern URL_PATTERN = Pattern.compile(
      "^(https?|ftp)://[-a-zA-Z0-9+&@#/%?=~_|!:,.;]*[-a-zA-Z0-9+&@#/%=~_|]$"
  );

  /**
   * Validate URL format
   */
  public boolean isValidUrl(String url) {
    if (url == null || url.isEmpty()) {
      return false;
    }
    try {
      new URI(url);
      return URL_PATTERN.matcher(url).matches();
    } catch (URISyntaxException e) {
      return false;
    }
  }

  /**
   * Extract content from a web URL
   */
  public ExtractedContent extractWebContent(String url) {
    log.info("Extracting content from URL: {}", url);

    if (!isValidUrl(url)) {
      throw new InvalidUrlException(url);
    }

    try {
      Document doc = Jsoup.connect(url)
          .userAgent(USER_AGENT)
          .timeout(TIMEOUT_MS)
          .get();

      String title = extractTitle(doc);
      String description = extractDescription(doc);
      String mainContent = extractMainContent(doc);
      List<String> keyPoints = extractKeyPoints(doc);
      List<String> terms = extractTerms(mainContent);

      log.info("Successfully extracted content from: {} - Title: {}", url, title);

      return ExtractedContent.builder()
          .url(url)
          .title(title)
          .description(description)
          .mainContent(mainContent)
          .keyPoints(keyPoints)
          .terms(terms)
          .contentType("WEB")
          .successful(true)
          .build();

    } catch (IOException e) {
      log.error("Failed to fetch content from URL: {}", url, e);
      throw new ContentExtractionException(url, "Unable to connect to the URL", e);
    }
  }

  /**
   * Extract title from document
   */
  private String extractTitle(Document doc) {
    Element titleElement = doc.selectFirst("h1");
    if (titleElement != null) {
      return titleElement.text();
    }
    titleElement = doc.selectFirst("title");
    if (titleElement != null) {
      return titleElement.text();
    }
    return "Untitled Document";
  }

  /**
   * Extract description/meta description
   */
  private String extractDescription(Document doc) {
    Element metaDesc = doc.selectFirst("meta[name=description]");
    if (metaDesc != null) {
      return metaDesc.attr("content");
    }
    Element metaOgDesc = doc.selectFirst("meta[property=og:description]");
    if (metaOgDesc != null) {
      return metaOgDesc.attr("content");
    }
    return "";
  }

  /**
   * Extract main content from document
   */
  private String extractMainContent(Document doc) {
    // Remove unwanted elements
    doc.select("script, style, nav, footer, .advertisement, .ad, .sidebar").remove();

    // Try to find main content area
    Element main = doc.selectFirst("main, article, .content, .main-content, .page-content");
    if (main != null) {
      return cleanText(main.text());
    }

    // Fallback to body
    return cleanText(doc.body().text());
  }

  /**
   * Extract key points from headings and lists
   */
  private List<String> extractKeyPoints(Document doc) {
    List<String> keyPoints = new ArrayList<>();

    // Extract from h2, h3 headings
    doc.select("h2, h3").forEach(heading -> {
      String text = heading.text().trim();
      if (!text.isEmpty()) {
        keyPoints.add(text);
      }
    });

    // Extract from list items
    doc.select("li").stream()
        .limit(10)
        .forEach(li -> {
          String text = li.text().trim();
          if (!text.isEmpty() && text.length() > 10) {
            keyPoints.add(text);
          }
        });

    return keyPoints.stream()
        .distinct()
        .limit(10)
        .collect(Collectors.toList());
  }

  /**
   * Extract important terms from text
   */
  private List<String> extractTerms(String text) {
    if (text == null || text.isEmpty()) {
      return new ArrayList<>();
    }

    // Simple term extraction based on capitalized words and common patterns
    Set<String> terms = new LinkedHashSet<>();
    String[] words = text.split("\\s+");

    for (int i = 0; i < words.length; i++) {
      String word = words[i].replaceAll("[^a-zA-Z0-9]", "");

      // Capture capitalized words (potential proper nouns)
      if (word.length() > 3 && Character.isUpperCase(word.charAt(0))) {
        terms.add(word);
      }

      // Capture multi-word terms (e.g., "Proper Noun Phrase")
      if (i < words.length - 1) {
        String nextWord = words[i + 1].replaceAll("[^a-zA-Z0-9]", "");
        if (word.length() > 3 && nextWord.length() > 3 &&
            Character.isUpperCase(word.charAt(0)) && Character.isUpperCase(nextWord.charAt(0))) {
          terms.add(word + " " + nextWord);
        }
      }
    }

    return terms.stream()
        .limit(15)
        .collect(Collectors.toList());
  }

  /**
   * Clean and normalize text
   */
  private String cleanText(String text) {
    if (text == null) {
      return "";
    }
    return text.replaceAll("\\s+", " ")
        .replaceAll("\\n+", "\n")
        .trim();
  }

  /**
   * Extract YouTube video ID from URL
   */
  public String extractYouTubeVideoId(String url) {
    Pattern pattern = Pattern.compile(
        "(?:https?://)?(?:www\\.)?(?:youtube\\.com|youtu\\.be)/(?:watch\\?v=)?([\\w-]{11})"
    );
    var matcher = pattern.matcher(url);
    if (matcher.find()) {
      return matcher.group(1);
    }
    return null;
  }

  /**
   * Check if URL is YouTube
   */
  public boolean isYouTubeUrl(String url) {
    return url != null && (url.contains("youtube.com") || url.contains("youtu.be"));
  }
}

