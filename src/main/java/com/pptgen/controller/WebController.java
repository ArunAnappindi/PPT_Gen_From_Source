package com.pptgen.controller;

import com.pptgen.dto.GeneratePresentationRequest;
import com.pptgen.model.Presentation;
import com.pptgen.service.PresentationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * Web controller for Thymeleaf templates
 */
@Controller
@RequestMapping("/")
@RequiredArgsConstructor
@Slf4j
public class WebController {

  private final PresentationService presentationService;

  /**
   * Home page
   */
  @GetMapping
  public String home(Model model) {
    List<Presentation> recent = presentationService.getPresentationsByStatus(Presentation.PresentationStatus.COMPLETED);
    model.addAttribute("recentPresentations", recent.stream().limit(5).toList());
    model.addAttribute("totalPresentations", presentationService.getAllPresentations().size());
    return "index";
  }

  /**
   * Presentations list page
   */
  @GetMapping("presentations")
  public String presentations(
      @RequestParam(required = false) String status,
      Model model) {
    List<Presentation> presentations;

    if (status != null && !status.isEmpty()) {
      try {
        presentations = presentationService.getPresentationsByStatus(
            Presentation.PresentationStatus.valueOf(status.toUpperCase())
        );
      } catch (IllegalArgumentException e) {
        presentations = presentationService.getAllPresentations();
      }
    } else {
      presentations = presentationService.getAllPresentations();
    }

    model.addAttribute("presentations", presentations);
    model.addAttribute("currentStatus", status);
    return "presentations";
  }

  /**
   * Presentation details page
   */
  @GetMapping("presentation/{id}")
  public String presentationDetails(@PathVariable Long id, Model model) {
    try {
      Presentation presentation = presentationService.getPresentation(id);
      model.addAttribute("presentation", presentation);
      return "presentation-details";
    } catch (IllegalArgumentException e) {
      log.error("Presentation not found: {}", id);
      return "redirect:/presentations";
    }
  }
}

