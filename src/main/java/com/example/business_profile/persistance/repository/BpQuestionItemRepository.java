package com.example.business_profile.persistance.repository;


import com.example.business_profile.persistance.entity.BpQuestionItemEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BpQuestionItemRepository extends JpaRepository<BpQuestionItemEntity, Long> {
        }
