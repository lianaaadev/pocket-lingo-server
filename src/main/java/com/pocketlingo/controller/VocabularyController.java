package com.pocketlingo.controller;

import com.pocketlingo.model.dto.request.VocabularyRequest;
import com.pocketlingo.model.dto.response.ApiResponse;
import com.pocketlingo.model.dto.response.VocabularyResponse;
import com.pocketlingo.security.UserPrincipal;
import com.pocketlingo.service.VocabularyService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/vocabulary")
@RequiredArgsConstructor
@Tag(name = "Vocabulary", description = "Vocabulary management endpoints")
@SecurityRequirement(name = "bearer-jwt")
public class VocabularyController {

    private final VocabularyService vocabularyService;

    @PostMapping
    @Operation(summary = "Create new vocabulary")
    public ResponseEntity<ApiResponse<VocabularyResponse>> createVocabulary(
            @AuthenticationPrincipal UserPrincipal currentUser,
            @Valid @RequestBody VocabularyRequest request) {

        VocabularyResponse response = vocabularyService
                .createVocabulary(currentUser.getId(), request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success(response, "Vocabulary created successfully"));
    }

    @GetMapping
    @Operation(summary = "Get user's vocabulary list")
    public ResponseEntity<Page<VocabularyResponse>> getVocabulary(
            @AuthenticationPrincipal UserPrincipal currentUser,
            Pageable pageable) {

        Page<VocabularyResponse> vocabulary = vocabularyService
                .getUserVocabulary(currentUser.getId(), pageable);

        return ResponseEntity.ok(vocabulary);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get vocabulary by ID")
    public ResponseEntity<ApiResponse<VocabularyResponse>> getVocabularyById(
            @AuthenticationPrincipal UserPrincipal currentUser,
            @PathVariable Long id) {

        VocabularyResponse response = vocabularyService
                .getVocabularyById(currentUser.getId(), id);

        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update vocabulary")
    public ResponseEntity<ApiResponse<VocabularyResponse>> updateVocabulary(
            @AuthenticationPrincipal UserPrincipal currentUser,
            @PathVariable Long id,
            @Valid @RequestBody VocabularyRequest request) {

        VocabularyResponse response = vocabularyService
                .updateVocabulary(currentUser.getId(), id, request);

        return ResponseEntity.ok(
            ApiResponse.success(response, "Vocabulary updated successfully"));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete vocabulary")
    public ResponseEntity<ApiResponse<Void>> deleteVocabulary(
            @AuthenticationPrincipal UserPrincipal currentUser,
            @PathVariable Long id) {

        vocabularyService.deleteVocabulary(currentUser.getId(), id);
        return ResponseEntity.ok(
            ApiResponse.success(null, "Vocabulary deleted successfully"));
    }
}
