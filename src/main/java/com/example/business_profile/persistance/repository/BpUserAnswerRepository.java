package com.example.business_profile.persistance.repository;


import com.example.business_profile.persistance.entity.BpUserAnswerEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BpUserAnswerRepository extends JpaRepository<BpUserAnswerEntity, Long> {
    List<BpUserAnswerEntity> findByUserId(Long userId);
    Optional<BpUserAnswerEntity> findByUserIdAndQuestionnaireType(Long userId, String questionnaireType);
}
