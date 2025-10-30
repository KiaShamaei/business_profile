package com.example.business_profile.model;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BpSubmitResponseDto {
    @NotNull
    private Long userId;

    @NotNull
    private String questionnaireType;

    @NotNull
    private List<BpUserAnswerRequestDto> answers;
}
