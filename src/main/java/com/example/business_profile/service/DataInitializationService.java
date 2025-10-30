package com.example.business_profile.service;

import com.example.business_profile.enumeration.BpQuestionType;
import com.example.business_profile.persistance.entity.BpQuestionEntity;
import com.example.business_profile.persistance.entity.BpQuestionItemEntity;
import com.example.business_profile.persistance.repository.BpQuestionItemRepository;
import com.example.business_profile.persistance.repository.BpQuestionRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializationService implements CommandLineRunner {

    private final BpQuestionRepository questionRepository;
    private final BpQuestionItemRepository questionItemRepository;

    @Override
    public void run(String... args) {
        if (questionRepository.count() == 0) {
            initializeIndividualPartnerQuestions();
            initializeFounderQuestions();
        }
    }

    @Transactional
    public void initializeIndividualPartnerQuestions() {
        List<BpQuestionEntity> questions = new ArrayList<>();


        // Question 2: Primary Job Title
        BpQuestionEntity q2 = new BpQuestionEntity();
        q2.setQuestionnaireType("INDIVIDUAL_PARTNER");
        q2.setSectionName("Professional Profile");
        q2.setQuestionNumber(2);
        q2.setQuestionText("Primary Job Title or Role");
        q2.setQuestionType(BpQuestionType.TEXT);
        q2.setIsRequired(true);
        q2.setAllowMultiple(false);
        q2.setHasOtherOption(false);
        q2.setDisplayOrder(1);
        questions.add(q2);
        questionRepository.save(q2);
//         Question 3: Nature of Current Practice
        BpQuestionEntity q3 = new BpQuestionEntity();
        q3.setQuestionnaireType("INDIVIDUAL_PARTNER");
        q3.setSectionName("Professional Profile");
        q3.setQuestionNumber(3);
        q3.setQuestionText("Nature of Your Current Practice");
        q3.setDescription("Select the ONE option that best describes your current professional engagement");
        q3.setNote("If you are affiliated with an organization, please answer in your individual capacity rather than as an official representative.");
        q3.setQuestionType(BpQuestionType.DROPDOWN);
        q3.setIsRequired(true);
        q3.setAllowMultiple(false);
        q3.setHasOtherOption(true);
        q3.setOtherOptionLabel("Other");
        q3.setDisplayOrder(2);
        questionRepository.save(q3);
        List<BpQuestionItemEntity> q3Options = Arrays.asList(
                createOption(q3, "Independent Mentor / Consultant", 1, false),
                createOption(q3, "Independent Investor (e.g., Angel Investor, Private Equity Investor)", 2, false),
                createOption(q3, "Independent Ecosystem Activist (e.g., Blogger, Vlogger, Influencer)", 3, false),
                createOption(q3, "Part of a Mentoring / Consulting Firm", 4, false),
                createOption(q3, "Part of an Incubator / Accelerator Mentoring Team", 5, false)
        );
        q3.setQuestionItemEntities(q3Options);
        questionRepository.save(q3);
//
//        // Question 4: Organization Affiliation
        BpQuestionEntity q4 = new BpQuestionEntity();
        q4.setQuestionnaireType("INDIVIDUAL_PARTNER");
        q4.setSectionName("Professional Profile");
        q4.setQuestionNumber(4);
        q4.setQuestionText("Organization or Firm Affiliation (if applicable)");
        q4.setQuestionType(BpQuestionType.TEXT);
        q4.setIsRequired(false);
        q4.setAllowMultiple(false);
        q4.setHasOtherOption(false);
        q4.setDisplayOrder(3);
        questions.add(q4);
//
//        // Question 5: Primary Areas of Expertise
        BpQuestionEntity q5 = new BpQuestionEntity();
        q5.setQuestionnaireType("INDIVIDUAL_PARTNER");
        q5.setSectionName("Professional Profile");
        q5.setQuestionNumber(5);
        q5.setQuestionText("Primary Areas of Expertise");
        q5.setDescription("Select ALL options that apply");
        q5.setQuestionType(BpQuestionType.CHECKBOX);
        q5.setIsRequired(true);
        q5.setAllowMultiple(true);
        q5.setHasOtherOption(true);
        q5.setOtherOptionLabel("Other");
        q5.setDisplayOrder(4);
        questionRepository.save(q5);
        List<BpQuestionItemEntity> q5Options = Arrays.asList(
                createOption(q5, "Business Strategy and Planning", 1, false),
                createOption(q5, "Product Development and Management", 2, false),
                createOption(q5, "Marketing and Sales", 3, false),
                createOption(q5, "Fundraising and Investor Relations", 4, false),
                createOption(q5, "Financial Modeling and Management", 5, false),
                createOption(q5, "Legal and Compliance", 6, false),
                createOption(q5, "Human Resources and Team Building", 7, false),
                createOption(q5, "Operations and Logistics", 8, false),
                createOption(q5, "Technology and Software Development", 9, false)
        );
        questionItemRepository.saveAll(q5Options);

        q5.setQuestionItemEntities(q5Options);
        questions.add(q5);
//
//
//        // Question 6: Primary Industries of Focus
        BpQuestionEntity q6 = new BpQuestionEntity();
        q6.setQuestionnaireType("INDIVIDUAL_PARTNER");
        q6.setSectionName("Professional Profile");
        q6.setQuestionNumber(6);
        q6.setQuestionText("Primary Industries of Focus");
        q6.setDescription("Select ALL industries in which you most frequently provide mentoring or consulting");
        q6.setQuestionType(BpQuestionType.CHECKBOX);
        q6.setIsRequired(true);
        q6.setAllowMultiple(true);
        q6.setHasOtherOption(true);
        q6.setOtherOptionLabel("My industry is not listed");
        q6.setDisplayOrder(5);
        questionRepository.save(q6);
        List<BpQuestionItemEntity> q6Options = Arrays.asList(
                createOption(q6, "Technology", 1, false),
                createOption(q6, "Healthcare", 2, false),
                createOption(q6, "Finance", 3, false),
                createOption(q6, "Education", 4, false),
                createOption(q6, "Retail", 5, false)
        );
        questionItemRepository.saveAll(q6Options);

        q6.setQuestionItemEntities(q6Options);
        questions.add(q6);
//
//        // Question 7: Primary Geographical Ecosystem

        BpQuestionEntity q7 = new BpQuestionEntity();
        q7.setQuestionnaireType("INDIVIDUAL_PARTNER");
        q7.setSectionName("Professional Profile");
        q7.setQuestionNumber(7);
        q7.setQuestionText("Primary Geographical Ecosystem of Operation");
        q7.setDescription("Select the ONE option that best reflects the main ecosystem in which you operate or focus your services");
        q7.setQuestionType(BpQuestionType.DROPDOWN);
        q7.setIsRequired(true);
        q7.setAllowMultiple(false);
        q7.setHasOtherOption(true);
        q7.setOtherOptionLabel("My ecosystem is not listed");
        q7.setDisplayOrder(6);
        questionRepository.save(q7);

        List<BpQuestionItemEntity> q7Options = Arrays.asList(
                createOption(q7, "Europe", 1, false),
                createOption(q7, "North America", 2, false),
                createOption(q7, "Asia", 3, false),
                createOption(q7, "Africa", 4, false),
                createOption(q7, "South America", 5, false),
                createOption(q7, "Australia / Oceania", 6, false),
                createOption(q7, "United Kingdom", 7, false),
                createOption(q7, "Global / Remote", 8, false)
        );
        questionItemRepository.saveAll(q7Options);

        q7.setQuestionItemEntities(q7Options);
        questions.add(q7);
//
//        // Question 8: Further Geographical Detail
        BpQuestionEntity q8 = new BpQuestionEntity();
        q8.setQuestionnaireType("INDIVIDUAL_PARTNER");
        q8.setSectionName("Professional Profile");
        q8.setQuestionNumber(8);
        q8.setQuestionText("Further detail (optional)");
        q8.setDescription("Enter the exact city, country, or region where you operate");
        q8.setQuestionType(BpQuestionType.TEXT);
        q8.setIsRequired(false);
        q8.setAllowMultiple(false);
        q8.setHasOtherOption(false);
        q8.setDisplayOrder(7);
        questions.add(q8);
//
//        // Question 9: Expected Outcomes

        BpQuestionEntity q9 = new BpQuestionEntity();
        q9.setQuestionnaireType("INDIVIDUAL_PARTNER");
        q9.setSectionName("Purpose of Partnering with Supsindex");
        q9.setQuestionNumber(9);
        q9.setQuestionText("Expected Outcomes of Partnership");
        q9.setDescription("Select ALL options that apply");
        q9.setQuestionType(BpQuestionType.CHECKBOX);
        q9.setIsRequired(true);
        q9.setAllowMultiple(true);
        q9.setHasOtherOption(true);
        q9.setOtherOptionLabel("Other");
        q9.setDisplayOrder(8);
        questionRepository.save(q9);
        List<BpQuestionItemEntity> q9Options = Arrays.asList(
                createOption(q9, "Identify the current position and readiness of my founder clients", 1, false),
                createOption(q9, "Monitor and track the growth and development of my clients over time", 2, false),
                createOption(q9, "Refer clients to the Supsindex platform and access their detailed assessment reports", 3, false),
                createOption(q9, "Provide feedback on the accuracy and reliability of assessments based on clients' real-world progress", 4, false),
                createOption(q9, "Explore income-generating opportunities through collaboration with Supsindex", 5, false)
        );
        questionItemRepository.saveAll(q9Options);

        q9.setQuestionItemEntities(q9Options);
        questions.add(q9);
//
//        // Question 10: Primary Source of Introduction
        BpQuestionEntity q10 = new BpQuestionEntity();
        q10.setQuestionnaireType("INDIVIDUAL_PARTNER");
        q10.setSectionName("Introduction and Contact");
        q10.setQuestionNumber(10);
        q10.setQuestionText("Primary Source of Introduction to Supsindex");
        q10.setDescription("Select the ONE option that best reflects how you first learned about Supsindex");
        q10.setQuestionType(BpQuestionType.DROPDOWN);
        q10.setIsRequired(true);
        q10.setAllowMultiple(false);
        q10.setHasOtherOption(true);
        q10.setOtherOptionLabel("None of the above");
        q10.setDisplayOrder(9);
        questionRepository.save(q10);
        List<BpQuestionItemEntity> q10Options = Arrays.asList(
                createOption(q10, "Referred by an existing Supsindex partner", 1, false),
                createOption(q10, "Online search (e.g., Google, Bing)", 2, false),
                createOption(q10, "Social media (e.g., LinkedIn, X/Twitter)", 3, false),
                createOption(q10, "Industry event or conference", 4, false),
                createOption(q10, "News article or publication", 5, false),
                createOption(q10, "Direct outreach from the Supsindex team", 6, false),
                createOption(q10, "Word of mouth (general)", 7, false)
        );
        questionItemRepository.saveAll(q10Options);

        q10.setQuestionItemEntities(q10Options);
        questions.add(q10);
//
//        // Question 11: Website
        BpQuestionEntity q11 = new BpQuestionEntity();
        q11.setQuestionnaireType("INDIVIDUAL_PARTNER");
        q11.setSectionName("Introduction and Contact");
        q11.setQuestionNumber(11);
        q11.setQuestionText("Professional Website (Optional)");
        q11.setDescription("If applicable, please provide a link to your professional website");
        q11.setQuestionType(BpQuestionType.URL);
        q11.setIsRequired(false);
        q11.setAllowMultiple(false);
        q11.setHasOtherOption(false);
        q11.setDisplayOrder(10);
        questions.add(q11);
//
//        // Question 12: LinkedIn Profile
        BpQuestionEntity q12 = new BpQuestionEntity();
        q12.setQuestionnaireType("INDIVIDUAL_PARTNER");
        q12.setSectionName("Introduction and Contact");
        q12.setQuestionNumber(12);
        q12.setQuestionText("LinkedIn Profile (Optional)");
        q12.setDescription("If applicable, please provide a link to your LinkedIn profile");
        q12.setQuestionType(BpQuestionType.URL);
        q12.setIsRequired(false);
        q12.setAllowMultiple(false);
        q12.setHasOtherOption(false);
        q12.setDisplayOrder(11);
        questions.add(q12);


        questionRepository.saveAll(questions);
    }

    @Transactional
    public void initializeFounderQuestions() {
        List<BpQuestionEntity> questions = new ArrayList<>();
//
//        // Question 1: Startup's Primary Industry
        BpQuestionEntity q1 = new BpQuestionEntity();
        q1.setQuestionnaireType("FOUNDER");
        q1.setSectionName("Business Profile");
        q1.setQuestionNumber(1);
        q1.setQuestionText("Startup's Primary Industry/Field");
        q1.setDescription("Select the ONE category that best represents your primary activity");
        q1.setQuestionType(BpQuestionType.DROPDOWN);
        q1.setIsRequired(true);
        q1.setAllowMultiple(false);
        q1.setHasOtherOption(true);
        q1.setOtherOptionLabel("Other [Please specify]");
        q1.setDisplayOrder(1);
        questionRepository.save(q1);


        List<BpQuestionItemEntity> q1Options = Arrays.asList(
                createOption(q1, "Artificial Intelligence and Machine Learning", 1, false),
                createOption(q1, "Biotechnology and Life Sciences", 2, false),
                createOption(q1, "Software and SaaS", 3, false),
                createOption(q1, "Hardware and IoT (Internet of Things)", 4, false),
                createOption(q1, "E-commerce and Retail", 5, false),
                createOption(q1, "FinTech (Financial Technology)", 6, false),
                createOption(q1, "Energy and CleanTech", 7, false),
                createOption(q1, "Healthcare and Wellness", 8, false),
                createOption(q1, "Education and EdTech", 9, false),
                createOption(q1, "Media and Entertainment", 10, false),
                createOption(q1, "Social Enterprise and Impact", 11, false),
                createOption(q1, "Manufacturing and Industrial", 12, false),
                createOption(q1, "Agriculture and FoodTech", 13, false),
                createOption(q1, "Transportation and Logistics", 14, false),
                createOption(q1, "Creative Industries (e.g., Design, Fashion, Arts)", 15, false),
                createOption(q1, "Tourism and Hospitality", 16, false),
                createOption(q1, "Real Estate and PropTech", 17, false),
                createOption(q1, "LegalTech", 18, false),
                createOption(q1, "Cybersecurity", 19, false),
                createOption(q1, "Robotics", 20, false),
                createOption(q1, "Space Technology", 21, false),
                createOption(q1, "Environmental Technology", 22, false),
                createOption(q1, "Marketing and Advertising Technology", 23, false),
                createOption(q1, "Supply Chain and Logistics Technology", 24, false),
                createOption(q1, "Gaming", 25, false),
                createOption(q1, "Non-profit/Charity (Tech-enabled)", 26, false),
                createOption(q1, "Consulting (with a tech focus)", 27, false),
                createOption(q1, "Market Research and Analytics", 28, false)
        );
        questionItemRepository.saveAll(q1Options);
        q1.setQuestionItemEntities(q1Options);
        questions.add(q1);
//
//        // Question 2: Current Startup Development Stage
        BpQuestionEntity q2 = new BpQuestionEntity();
        q2.setQuestionnaireType("FOUNDER");
        q2.setSectionName("Business Profile");
        q2.setQuestionNumber(2);
        q2.setQuestionText("Current Startup Development Stage");
        q2.setDescription("Select the ONE option that most closely reflects your current stage");
        q2.setQuestionType(BpQuestionType.DROPDOWN);
        q2.setIsRequired(true);
        q2.setAllowMultiple(false);
        q2.setHasOtherOption(false);
        q2.setDisplayOrder(2);
        questionRepository.save(q2);
        List<BpQuestionItemEntity> q2Options = Arrays.asList(
                createOption(q2, "Idea / Conceptualization Phase", 1, false),
                createOption(q2, "Early Prototype / MVP Stage", 2, false),
                createOption(q2, "Building Initial Traction / Early Customers", 3, false),
                createOption(q2, "Generating Revenue", 4, false),
                createOption(q2, "Scaling and Growth Phase", 5, false),
                createOption(q2, "Established and Expanding", 6, false)
        );
        questionItemRepository.saveAll(q2Options);

        q2.setQuestionItemEntities(q2Options);
        questions.add(q2);
//
//        // Question 3: Scientific Expertise
        BpQuestionEntity q3 = new BpQuestionEntity();
        q3.setQuestionnaireType("FOUNDER");
        q3.setSectionName("Business Profile");
        q3.setQuestionNumber(3);
        q3.setQuestionText("Direct Scientific or Experimental Expertise in the Startup's Technology Sector");
        q3.setDescription("Select the ONE option that best reflects your present expertise");
        q3.setQuestionType(BpQuestionType.DROPDOWN);
        q3.setIsRequired(true);
        q3.setAllowMultiple(false);
        q3.setHasOtherOption(false);
        q3.setDisplayOrder(3);
        questionRepository.save(q3);
        List<BpQuestionItemEntity> q3Options = Arrays.asList(
                createOption(q3, "Doctoral or Master's degree with extensive experience (5+ years)", 1, false),
                createOption(q3, "Doctoral or Master's degree with moderate experience (2–5 years)", 2, false),
                createOption(q3, "Doctoral or Master's degree with limited or no relevant experience", 3, false),
                createOption(q3, "Bachelor's degree with extensive experience (5+ years)", 4, false),
                createOption(q3, "Bachelor's degree with moderate experience (2–5 years)", 5, false),
                createOption(q3, "Bachelor's degree with limited or no relevant experience", 6, false),
                createOption(q3, "No direct scientific or experimental knowledge or experience", 7, false)
        );
        questionItemRepository.saveAll(q3Options);

        q3.setQuestionItemEntities(q3Options);
        questions.add(q3);
//
//        // Question 4: Previous Ecosystem Experience
        BpQuestionEntity q4 = new BpQuestionEntity();
        q4.setQuestionnaireType("FOUNDER");
        q4.setSectionName("Business Profile");
        q4.setQuestionNumber(4);
        q4.setQuestionText("Previous Ecosystem Experience");
        q4.setDescription("Select ALL options that apply");
        q4.setQuestionType(BpQuestionType.CHECKBOX);
        q4.setIsRequired(true);
        q4.setAllowMultiple(true);
        q4.setHasOtherOption(false);
        q4.setDisplayOrder(4);
        questionRepository.save(q4);
        List<BpQuestionItemEntity> q4Options = Arrays.asList(
                createOption(q4, "Founded or co-founded a previous startup", 1, false),
                createOption(q4, "Worked in an early-stage startup environment", 2, false),
                createOption(q4, "Participated in incubator or accelerator programs", 3, false),
                createOption(q4, "Engaged with venture capital or angel investment (seeking or secured)", 4, false),
                createOption(q4, "Mentored or advised other startups", 5, false),
                createOption(q4, "Participated actively in local startup community events", 6, false),
                createOption(q4, "No significant prior experience within startup ecosystems", 7, false)
        );
        questionItemRepository.saveAll(q4Options);

        q4.setQuestionItemEntities(q4Options);
        questions.add(q4);
//
//        // Question 5: Target Ecosystem
        BpQuestionEntity q5 = new BpQuestionEntity();
        q5.setQuestionnaireType("FOUNDER");
        q5.setSectionName("Business Profile");
        q5.setQuestionNumber(5);
        q5.setQuestionText("Target Ecosystem");
        q5.setDescription("Select the ONE ecosystem you are planning to enter or expand into");
        q5.setQuestionType(BpQuestionType.COMBO);
        q5.setIsRequired(true);
        q5.setAllowMultiple(false);
        q5.setHasOtherOption(true);
        q5.setOtherOptionLabel("Couldn't find my target ecosystem");
        q5.setDisplayOrder(5);
        questionRepository.save(q5);
        List<BpQuestionItemEntity> q5Options = Arrays.asList(
                createOption(q5, "Silicon Valley", 1, false),
                createOption(q5, "New York", 2, false),
                createOption(q5, "London", 3, false),
                createOption(q5, "Berlin", 4, false),
                createOption(q5, "Tel Aviv", 5, false),
                createOption(q5, "Singapore", 6, false),
                createOption(q5, "Bangalore", 7, false)
        );
        questionItemRepository.saveAll(q5Options);

        q5.setQuestionItemEntities(q5Options);
        questions.add(q5);
//
//        // Question 6: Previous Ecosystem
        BpQuestionEntity q6 = new BpQuestionEntity();
        q6.setQuestionnaireType("FOUNDER");
        q6.setSectionName("Business Profile");
        q6.setQuestionNumber(6);
        q6.setQuestionText("Previous Ecosystem Experience");
        q6.setDescription("Write down the ONE ecosystem where you have acquired the most experience to date");
        q6.setQuestionType(BpQuestionType.TEXT);
        q6.setIsRequired(true);
        q6.setAllowMultiple(false);
        q6.setHasOtherOption(false);
        q6.setDisplayOrder(6);
        questions.add(q6);
//
//        // Question 7: Current Team Size
        BpQuestionEntity q7 = new BpQuestionEntity();
        q7.setQuestionnaireType("FOUNDER");
        q7.setSectionName("Business Profile");
        q7.setQuestionNumber(7);
        q7.setQuestionText("Current Team Size and Employment Status");
        q7.setDescription("Select the ONE option that best reflects your team");
        q7.setQuestionType(BpQuestionType.DROPDOWN);
        q7.setIsRequired(true);
        q7.setAllowMultiple(false);
        q7.setHasOtherOption(false);
        q7.setDisplayOrder(7);
        questionRepository.save(q7);
        List<BpQuestionItemEntity> q7Options = Arrays.asList(
                createOption(q7, "Founders only (no employees)", 1, false),
                createOption(q7, "1–5 employees (excluding founders)", 2, false),
                createOption(q7, "6–15 employees (excluding founders)", 3, false),
                createOption(q7, "16+ employees (excluding founders)", 4, false)
        );
        questionItemRepository.saveAll(q7Options);

        q7.setQuestionItemEntities(q7Options);
        questions.add(q7);
//
//        // Question 8: Spending Pattern
        BpQuestionEntity q8 = new BpQuestionEntity();
        q8.setQuestionnaireType("FOUNDER");
        q8.setSectionName("Business Profile");
        q8.setQuestionNumber(8);
        q8.setQuestionText("Approximate Spending Pattern Over the Last 6 Months");
        q8.setDescription("Select the ONE option that best describes your startup's total expenditure");
        q8.setQuestionType(BpQuestionType.DROPDOWN);
        q8.setIsRequired(true);
        q8.setAllowMultiple(false);
        q8.setHasOtherOption(false);
        q8.setDisplayOrder(8);
        questionRepository.save(q8);
        List<BpQuestionItemEntity> q8Options = Arrays.asList(
                createOption(q8, "Minimal spending (under €10,000 or equivalent)", 1, false),
                createOption(q8, "Low spending (€10,000 – 40,000 or equivalent)", 2, false),
                createOption(q8, "Moderate spending (€40,001 – 150,000 or equivalent)", 3, false),
                createOption(q8, "Significant spending (€150,000+ or equivalent)", 4, false)
        );
        questionItemRepository.saveAll(q8Options);
        q8.setQuestionItemEntities(q8Options);
        questions.add(q8);
//
//        // Question 9: Primary Funding Sources
        BpQuestionEntity q9 = new BpQuestionEntity();
        q9.setQuestionnaireType("FOUNDER");
        q9.setSectionName("Business Profile");
        q9.setQuestionNumber(9);
        q9.setQuestionText("Primary Source(s) of Funding to Date");
        q9.setDescription("Select ALL options that apply");
        q9.setQuestionType(BpQuestionType.CHECKBOX);
        q9.setIsRequired(true);
        q9.setAllowMultiple(true);
        q9.setHasOtherOption(false);
        q9.setDisplayOrder(9);
        questionRepository.save(q9);
        List<BpQuestionItemEntity> q9Options = Arrays.asList(
                createOption(q9, "Founders' personal savings", 1, false),
                createOption(q9, "Friends and family contributions", 2, false),
                createOption(q9, "Grants (government or other)", 3, false),
                createOption(q9, "Angel investment", 4, false),
                createOption(q9, "Venture capital", 5, false),
                createOption(q9, "Revenue from early sales or customers", 6, false),
                createOption(q9, "Loans or other debt financing", 7, false),
                createOption(q9, "Bootstrapping (primarily self-funded through operations)", 8, false)
        );
        questionItemRepository.saveAll(q9Options);
        q9.setQuestionItemEntities(q9Options);
        questions.add(q9);

//        // Question 10: Purpose of Using Supsindex
        BpQuestionEntity q10 = new BpQuestionEntity();
        q10.setQuestionnaireType("FOUNDER");
        q10.setSectionName("Business Profile");
        q10.setQuestionNumber(10);
        q10.setQuestionText("Purpose of Using Supsindex");
        q10.setDescription("Select the ONE option that best reflects your primary goal");
        q10.setQuestionType(BpQuestionType.DROPDOWN);
        q10.setIsRequired(true);
        q10.setAllowMultiple(false);
        q10.setHasOtherOption(true);
        q10.setOtherOptionLabel("Other");
        q10.setDisplayOrder(10);
        questionRepository.save(q10);
        List<BpQuestionItemEntity> q10Options = Arrays.asList(
                createOption(q10, "To objectively assess my/our team's overall capabilities, identifying strengths and weaknesses", 1, false),
                createOption(q10, "To secure a recognized certification that strengthens credibility with investors and partners", 2, false),
                createOption(q10, "To benchmark my/our team's skills against other founders and teams in the ecosystem", 3, false),
                createOption(q10, "To identify specific areas where my/our team could benefit from further development or training", 4, false)
        );
        questionItemRepository.saveAll(q10Options);

        q10.setQuestionItemEntities(q10Options);
        questions.add(q10);

        questionRepository.saveAll(questions);
    }


    // Helper method that sets the question reference
    private BpQuestionItemEntity createOption(BpQuestionEntity question, String text, int order, boolean isOther) {
        BpQuestionItemEntity option = new BpQuestionItemEntity();
        option.setQuestion(question);  // Set the parent reference!
        option.setOptionText(text);
        option.setDisplayOrder(order);
        option.setIsOtherOption(isOther);
        return option;

    }
}


