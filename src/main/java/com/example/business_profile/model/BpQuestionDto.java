package com.example.business_profile.model;


import com.example.business_profile.enumeration.BpQuestionType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BpQuestionDto {
    private Long id;
    private String questionnaireType;
    private String sectionName;
    private Integer questionNumber;
    private String questionText;
    private String description;
    private String note;
    private BpQuestionType questionType;
    private Boolean isRequired;
    private Boolean allowMultiple;
    private Boolean hasOtherOption;
    private String otherOptionLabel;
    private Integer displayOrder;
    private List<BpQuestionItemDto> options;
}
