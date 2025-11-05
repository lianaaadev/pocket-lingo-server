package com.pocketlingo.model.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VocabularyRequest {

    @NotBlank(message = "Word is required")
    private String word;

    private String definition;

    private String example;
}
