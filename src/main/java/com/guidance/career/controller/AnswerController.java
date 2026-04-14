package com.guidance.career.controller;

import com.guidance.career.domain.CareerProfile;
import com.guidance.career.dto.AdvancedAnswerSubmission;
import com.guidance.career.dto.AnswerSubmission;
import com.guidance.career.service.AnswerAnalysisService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/answers")
@CrossOrigin(origins = "*")
public class AnswerController {

    private final AnswerAnalysisService analysisService;

    public AnswerController(AnswerAnalysisService analysisService) {
        this.analysisService = analysisService;
    }


    @PostMapping("/submit")
    public CareerProfile submitAnswers(@RequestBody AnswerSubmission submission) {
        return analysisService.analyzeAnswersAndSave(submission);
    }


    @PostMapping("/submit-advanced")
    public CareerProfile submitAdvancedAnswers(@RequestBody AdvancedAnswerSubmission submission) {
        return analysisService.analyzeAdvancedAnswersAndSave(submission);
    }

    @GetMapping("/admin/all-profiles")
    public List<CareerProfile> getAllProfiles() {
        return analysisService.getAllProfiles();
    }
}
