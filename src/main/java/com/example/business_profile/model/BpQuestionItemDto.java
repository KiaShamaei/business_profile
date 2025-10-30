package com.example.business_profile.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BpQuestionItemDto {
    private Long id;
    private String optionText;
    private Integer displayOrder;
    private Boolean isOtherOption;
}
