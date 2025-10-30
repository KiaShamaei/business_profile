package com.example.business_profile.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BpUserAnswerDetailDto {
    private Long id;
    private Long questionId;
    private String questionText;
    private String textAnswer;
    private List<String> selectedOptions;
    private String otherOptionText;
}
