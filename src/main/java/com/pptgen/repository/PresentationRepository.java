package com.pptgen.repository;

import com.pptgen.model.Presentation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * Repository for Presentation entity
 */
@Repository
public interface PresentationRepository extends JpaRepository<Presentation, Long> {

  List<Presentation> findByStatus(Presentation.PresentationStatus status);

  List<Presentation> findByStatusOrderByCreatedAtDesc(Presentation.PresentationStatus status);
}

