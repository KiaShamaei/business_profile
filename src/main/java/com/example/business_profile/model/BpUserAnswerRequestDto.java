package com.example.business_profile.model;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BpUserAnswerRequestDto {
    @NotNull
    private Long questionId;
    private String textAnswer;
    private List<Long> selectedOptionIds;
    private String otherOptionText;
}
