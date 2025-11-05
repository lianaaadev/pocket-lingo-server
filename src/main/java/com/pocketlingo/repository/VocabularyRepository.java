package com.pocketlingo.repository;

import com.pocketlingo.model.entity.Vocabulary;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface VocabularyRepository extends JpaRepository<Vocabulary, Long> {
    Page<Vocabulary> findByUserId(Long userId, Pageable pageable);
    Optional<Vocabulary> findByIdAndUserId(Long id, Long userId);
}
