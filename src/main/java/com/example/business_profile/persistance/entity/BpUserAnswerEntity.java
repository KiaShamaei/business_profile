package com.example.business_profile.persistance.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "business_profile_user_responses")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class BpUserAnswerEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long userId; // Reference to User table (not implemented here)

    @Column(nullable = false)
    private String questionnaireType; // "INDIVIDUAL_PARTNER" or "FOUNDER"

    @OneToMany(fetch = FetchType.LAZY)
    @JoinColumn(name = "question-item_id")
    @JsonBackReference
    private List<BpQuestionItemEntity> questionItemIds = new ArrayList<>();

    @Column(nullable = false)
    private Boolean isCompleted = false;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "submitted_at")
    private LocalDateTime submittedAt;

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
