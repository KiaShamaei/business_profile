package com.example.business_profile.service;


import com.example.business_profile.model.BpSubmitResponseDto;
import com.example.business_profile.model.BpUserAnswerDetailDto;
import com.example.business_profile.model.BpUserAnswerResponseDto;
import com.example.business_profile.persistance.entity.BpQuestionItemEntity;
import com.example.business_profile.persistance.entity.BpUserAnswerEntity;
import com.example.business_profile.persistance.repository.BpQuestionItemRepository;
import com.example.business_profile.persistance.repository.BpQuestionRepository;
import com.example.business_profile.persistance.repository.BpUserAnswerRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BpUserAnswerService {
    private final BpQuestionRepository questionRepository;
    private final BpQuestionItemRepository questionOptionRepository;
    private final BpUserAnswerRepository userResponseRepository;

    @Transactional
    public BpUserAnswerResponseDto submitAnswers(BpSubmitResponseDto request) {
        // Find or create user response
        var userResponse = new BpUserAnswerEntity();
//         userResponse = userResponseRepository
//                .findByUserIdAndQuestionnaireType(request.getUserId(), request.getQuestionnaireType())
//                .orElse(new UserResponse());

        userResponse.setUserId(request.getUserId());
        userResponse.setQuestionnaireType(request.getQuestionnaireType());

        userResponse.setIsCompleted(true);
        userResponse.setSubmittedAt(LocalDateTime.now());
        BpUserAnswerEntity saved = userResponseRepository.save(userResponse);
        return convertToDTO(saved);
    }

    public BpUserAnswerResponseDto getUserResponse(Long userId, String questionnaireType) {
        BpUserAnswerEntity userResponse = userResponseRepository
                .findByUserIdAndQuestionnaireType(userId, questionnaireType)
                .orElse(null);

        if (userResponse == null) {
            return null;
        }
        return convertToDTO(userResponse);
    }


    public List<BpUserAnswerResponseDto> getAllUserResponses(Long userId) {
        List<BpUserAnswerEntity> responses = userResponseRepository.findByUserId(userId);
        return responses.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private BpUserAnswerResponseDto convertToDTO(BpUserAnswerEntity userResponse) {
        BpUserAnswerResponseDto dto = new BpUserAnswerResponseDto();
        dto.setId(userResponse.getId());
        dto.setUserId(userResponse.getUserId());
        dto.setQuestionnaireType(userResponse.getQuestionnaireType());
        dto.setIsCompleted(userResponse.getIsCompleted());
        dto.setCreatedAt(userResponse.getCreatedAt());
        dto.setUpdatedAt(userResponse.getUpdatedAt());
        dto.setSubmittedAt(userResponse.getSubmittedAt());
        List<BpUserAnswerDetailDto> answerDTOs = userResponse.getQuestionItemIds().stream()
                .map(this::convertAnswerToDTO)
                .collect(Collectors.toList());
        dto.setAnswers(answerDTOs);

        return dto;
    }

    private BpUserAnswerDetailDto convertAnswerToDTO(BpQuestionItemEntity answer) {
        var question = questionRepository.findById(answer.getQuestion().getId());
        BpUserAnswerDetailDto dto = new BpUserAnswerDetailDto();
        dto.setId(answer.getId());
        dto.setQuestionId(answer.getQuestion().getId());
        dto.setQuestionText(question.get().getQuestionText());
        dto.setTextAnswer(answer.getOptionText());
        dto.setOtherOptionText(answer.getOptionText());
        return dto;
    }
}
