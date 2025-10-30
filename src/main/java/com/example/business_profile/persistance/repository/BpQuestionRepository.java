package com.example.business_profile.persistance.repository;


import com.example.business_profile.persistance.entity.BpQuestionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BpQuestionRepository extends JpaRepository<BpQuestionEntity, Long> {
    List<BpQuestionEntity> findByQuestionnaireTypeOrderByDisplayOrderAsc(String questionnaireType);
    List<BpQuestionEntity> findByQuestionnaireTypeAndSectionNameOrderByDisplayOrderAsc(
            String questionnaireType, String sectionName);
}
