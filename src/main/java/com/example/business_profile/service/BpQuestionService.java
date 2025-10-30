package com.example.business_profile.service;



import com.example.business_profile.model.BpQuestionDto;
import com.example.business_profile.model.BpQuestionItemDto;
import com.example.business_profile.persistance.entity.BpQuestionEntity;
import com.example.business_profile.persistance.entity.BpQuestionItemEntity;
import com.example.business_profile.persistance.repository.BpQuestionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BpQuestionService {

    private final BpQuestionRepository bpQuestionRepository;

    @Transactional(readOnly = true)
    public List<BpQuestionDto> getQuestionsByType(String questionnaireType) {
        List<BpQuestionEntity> questions = bpQuestionRepository
                .findByQuestionnaireTypeOrderByDisplayOrderAsc(questionnaireType);

        return questions.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<BpQuestionDto> getQuestionsByTypeAndSection(String questionnaireType, String sectionName) {
        List<BpQuestionEntity> questions = bpQuestionRepository
                .findByQuestionnaireTypeAndSectionNameOrderByDisplayOrderAsc(questionnaireType, sectionName);

        return questions.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public BpQuestionDto createQuestion(BpQuestionDto questionDTO) {
        BpQuestionEntity question = convertToEntity(questionDTO);
        BpQuestionEntity saved = bpQuestionRepository.save(question);
        return convertToDTO(saved);
    }

    private BpQuestionDto convertToDTO(BpQuestionEntity question) {
        BpQuestionDto dto = new BpQuestionDto();
        dto.setId(question.getId());
        dto.setQuestionnaireType(question.getQuestionnaireType());
        dto.setSectionName(question.getSectionName());
        dto.setQuestionNumber(question.getQuestionNumber());
        dto.setQuestionText(question.getQuestionText());
        dto.setDescription(question.getDescription());
        dto.setNote(question.getNote());
        dto.setQuestionType(question.getQuestionType());
        dto.setIsRequired(question.getIsRequired());
        dto.setAllowMultiple(question.getAllowMultiple());
        dto.setHasOtherOption(question.getHasOtherOption());
        dto.setOtherOptionLabel(question.getOtherOptionLabel());
        dto.setDisplayOrder(question.getDisplayOrder());

        List<BpQuestionItemDto> optionDTOs = question.getQuestionItemEntities().stream()
                .map(this::convertOptionToDTO)
                .collect(Collectors.toList());
        dto.setOptions(optionDTOs);

        return dto;
    }

    private BpQuestionItemDto convertOptionToDTO(BpQuestionItemEntity option) {
        BpQuestionItemDto dto = new BpQuestionItemDto();
        dto.setId(option.getId());
        dto.setOptionText(option.getOptionText());
        dto.setDisplayOrder(option.getDisplayOrder());
        dto.setIsOtherOption(option.getIsOtherOption());
        return dto;
    }

    private BpQuestionEntity convertToEntity(BpQuestionDto dto) {
        BpQuestionEntity question = new BpQuestionEntity();
        question.setQuestionnaireType(dto.getQuestionnaireType());
        question.setSectionName(dto.getSectionName());
        question.setQuestionNumber(dto.getQuestionNumber());
        question.setQuestionText(dto.getQuestionText());
        question.setDescription(dto.getDescription());
        question.setNote(dto.getNote());
        question.setQuestionType(dto.getQuestionType());
        question.setIsRequired(dto.getIsRequired());
        question.setAllowMultiple(dto.getAllowMultiple());
        question.setHasOtherOption(dto.getHasOtherOption());
        question.setOtherOptionLabel(dto.getOtherOptionLabel());
        question.setDisplayOrder(dto.getDisplayOrder());

        if (dto.getOptions() != null) {
            List<BpQuestionItemEntity> options = dto.getOptions().stream()
                    .map(optionDTO -> {
                        BpQuestionItemEntity option = new BpQuestionItemEntity();
                        option.setQuestion(question);
                        option.setOptionText(optionDTO.getOptionText());
                        option.setDisplayOrder(optionDTO.getDisplayOrder());
                        option.setIsOtherOption(optionDTO.getIsOtherOption());
                        return option;
                    })
                    .collect(Collectors.toList());
            question.setQuestionItemEntities(options);
        }

        return question;
    }
}
