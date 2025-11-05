package com.pocketlingo.service;

import com.pocketlingo.exception.ResourceNotFoundException;
import com.pocketlingo.model.dto.request.VocabularyRequest;
import com.pocketlingo.model.dto.response.VocabularyResponse;
import com.pocketlingo.model.entity.User;
import com.pocketlingo.model.entity.Vocabulary;
import com.pocketlingo.repository.VocabularyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class VocabularyService {

    private final VocabularyRepository vocabularyRepository;
    private final UserService userService;

    public VocabularyResponse createVocabulary(Long userId, VocabularyRequest request) {
        User user = userService.getUserEntityById(userId);

        Vocabulary vocabulary = Vocabulary.builder()
                .word(request.getWord())
                .definition(request.getDefinition())
                .example(request.getExample())
                .user(user)
                .build();

        Vocabulary saved = vocabularyRepository.save(vocabulary);
        return mapToResponse(saved);
    }

    @Transactional(readOnly = true)
    public Page<VocabularyResponse> getUserVocabulary(Long userId, Pageable pageable) {
        return vocabularyRepository.findByUserId(userId, pageable)
                .map(this::mapToResponse);
    }

    @Transactional(readOnly = true)
    public VocabularyResponse getVocabularyById(Long userId, Long vocabId) {
        Vocabulary vocab = vocabularyRepository
                .findByIdAndUserId(vocabId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Vocabulary not found"));
        return mapToResponse(vocab);
    }

    public VocabularyResponse updateVocabulary(
            Long userId, Long vocabId, VocabularyRequest request) {
        Vocabulary vocab = vocabularyRepository
                .findByIdAndUserId(vocabId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Vocabulary not found"));

        vocab.setWord(request.getWord());
        vocab.setDefinition(request.getDefinition());
        vocab.setExample(request.getExample());

        return mapToResponse(vocabularyRepository.save(vocab));
    }

    public void deleteVocabulary(Long userId, Long vocabId) {
        Vocabulary vocab = vocabularyRepository
                .findByIdAndUserId(vocabId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Vocabulary not found"));
        vocabularyRepository.delete(vocab);
    }

    private VocabularyResponse mapToResponse(Vocabulary vocab) {
        return VocabularyResponse.builder()
                .id(vocab.getId())
                .word(vocab.getWord())
                .definition(vocab.getDefinition())
                .example(vocab.getExample())
                .createdAt(vocab.getCreatedAt())
                .updatedAt(vocab.getUpdatedAt())
                .build();
    }
}
