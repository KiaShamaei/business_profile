package com.example.business_profile.controller;

import com.example.business_profile.model.BpQuestionDto;
import com.example.business_profile.persistance.repository.BpUserAnswerRepository;
import com.example.business_profile.service.BpQuestionService;
import com.example.business_profile.service.BpUserAnswerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/business-profile")
@RequiredArgsConstructor
public class BusinessProfileController {

    private final BpQuestionService questionService;
    private final BpUserAnswerService userResponseService;

    @GetMapping
    public ResponseEntity<Map<String, Object>> getBusinessProfile(
            @RequestParam String type,
            @RequestParam(required = false) Long userId) {

        Map<String, Object> response = new HashMap<>();

        // Get questions
        List<BpQuestionDto> questions = questionService.getQuestionsByType(type);
        response.put("questions", questions);

        // Get user's previous responses if userId is provided
        if (userId != null) {
            var userResponse = userResponseService.getUserResponse(userId, type);
            response.put("userResponse", userResponse);
        }

        // Add metadata
        if ("INDIVIDUAL_PARTNER".equals(type)) {
            response.put("title", "Individual Partner: Business Profile");
            response.put("description", "Supsindex deeply values partnership with Startup Mentors and Business Consultants who guide the growth of founders and ventures. We are pleased to welcome you to the final stage of the profiling process, where you will provide concise information about your expertise and indicate how collaboration with Supsindex can support your professional practice effectively.");
        } else if ("FOUNDER".equals(type)) {
            response.put("title", "Founder: Business Profile");
            response.put("description", "This initial profiling establishes the foundation for Supsindex assessments. Certain fields — including startup stage, industry, and target ecosystem — will remain editable in your forthcoming dashboard. Please complete the form with care.");
        }

        return ResponseEntity.ok(response);
    }
}
