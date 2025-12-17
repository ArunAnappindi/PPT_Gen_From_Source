package com.pptgen.service;

import com.pptgen.dto.ExtractedContent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Service for summarizing content using extractive summarization
 */
@Service
@Slf4j
public class ContentSummarizerService {

  /**
   * Summarize extracted content using extractive summarization
   */
  public String summarizeContent(ExtractedContent content) {
    if (content == null || content.getMainContent() == null) {
      return "";
    }

    log.info("Summarizing content from: {}", content.getUrl());

    // Extract key sentences
    List<String> sentences = extractSentences(content.getMainContent());
    if (sentences.isEmpty()) {
      return content.getMainContent().substring(0, Math.min(500, content.getMainContent().length()));
    }

    // Score sentences
    Map<String, Double> sentenceScores = scoreSentences(sentences, content.getKeyPoints());

    // Select top sentences
    int summaryLength = Math.max(3, sentences.size() / 3);
    List<String> summary = sentences.stream()
        .sorted((s1, s2) -> Double.compare(
            sentenceScores.getOrDefault(s2, 0.0),
            sentenceScores.getOrDefault(s1, 0.0)
        ))
        .limit(summaryLength)
        .sorted((s1, s2) -> Integer.compare(
            sentences.indexOf(s1),
            sentences.indexOf(s2)
        ))
        .collect(Collectors.toList());

    return String.join(" ", summary);
  }

  /**
   * Extract sentences from text
   */
  private List<String> extractSentences(String text) {
    if (text == null || text.isEmpty()) {
      return new ArrayList<>();
    }

    List<String> sentences = new ArrayList<>();
    // Split by common sentence delimiters
    String[] parts = text.split("[.!?]+");

    for (String part : parts) {
      String cleaned = part.trim();
      if (cleaned.length() > 20 && cleaned.split("\\s+").length > 5) {
        sentences.add(cleaned);
      }
    }

    return sentences;
  }

  /**
   * Score sentences based on keyword frequency
   */
  private Map<String, Double> scoreSentences(List<String> sentences, List<String> keywords) {
    Map<String, Double> scores = new HashMap<>();

    for (String sentence : sentences) {
      double score = 0;
      String lowerSentence = sentence.toLowerCase();

      // Score based on keyword matches
      if (keywords != null) {
        for (String keyword : keywords) {
          if (lowerSentence.contains(keyword.toLowerCase())) {
            score += 1.0;
          }
        }
      }

      // Boost score for longer sentences
      int wordCount = sentence.split("\\s+").length;
      if (wordCount > 15) {
        score += 0.5;
      }

      scores.put(sentence, score);
    }

    return scores;
  }

  /**
   * Create glossary from terms
   */
  public Map<String, String> createGlossary(List<ExtractedContent> contents) {
    Map<String, String> glossary = new LinkedHashMap<>();

    for (ExtractedContent content : contents) {
      if (content.getTerms() != null) {
        for (String term : content.getTerms()) {
          if (!glossary.containsKey(term)) {
            // Try to find definition in content
            String definition = extractDefinition(term, content.getMainContent());
            glossary.put(term, definition);
          }
        }
      }
    }

    return glossary;
  }

  /**
   * Extract definition for a term from text
   */
  private String extractDefinition(String term, String text) {
    if (text == null || text.isEmpty()) {
      return "Term from content";
    }

    String lowerText = text.toLowerCase();
    String lowerTerm = term.toLowerCase();
    int index = lowerText.indexOf(lowerTerm);

    if (index == -1) {
      return "Term from content";
    }

    // Try to extract surrounding context
    int startIndex = Math.max(0, index - 100);
    int endIndex = Math.min(text.length(), index + term.length() + 100);

    String context = text.substring(startIndex, endIndex).trim();
    return context.length() > 20 ? context : "Term from content";
  }
}

