package com.pocketlingo.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VocabularyResponse {
    private Long id;
    private String word;
    private String definition;
    private String example;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
