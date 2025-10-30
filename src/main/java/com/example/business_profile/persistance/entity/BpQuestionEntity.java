package com.example.business_profile.persistance.entity;


import com.example.business_profile.enumeration.BpQuestionType;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@NoArgsConstructor
@Table(name = "business_profile_question")
@Getter
@Setter
public class BpQuestionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    @Column(nullable = false)
    private String questionnaireType; // "PARTNER" or "FOUNDER"

    @Column(nullable = false)
    private String sectionName; // e.g., "industry business"

    @Column(nullable = false)
    private Integer questionNumber;

    @Column(nullable = false, length = 2000)
    private String questionText;

    @Column(length = 2000)
    private String description;

    @Column(length = 1000)
    private String note;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BpQuestionType questionType; // TEXT, DROPDOWN, CHECKBOX, COMBO

    @Column(nullable = false)
    private Boolean isRequired = true;

    @Column(nullable = false)
    private Boolean allowMultiple = false; // For checkboxes

    @Column(nullable = false)
    private Boolean hasOtherOption = false;

    @Column(length = 500)
    private String otherOptionLabel; // Label for "Other" option hamid this is not important remove if you want

    @Column(nullable = false)
    private Integer displayOrder;

    @OneToMany(mappedBy = "question", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    @ToString.Exclude
    private List<BpQuestionItemEntity> questionItemEntities = new ArrayList<>() ;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
