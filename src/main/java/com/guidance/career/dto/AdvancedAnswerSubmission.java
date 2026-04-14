package com.guidance.career.dto;

import java.util.Map;

public class AdvancedAnswerSubmission {
    private String username;

    private Map<Long, QuestionAnswer> advancedAnswers;
    private String customInterests;

    private String personalCareerGoal;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public Map<Long, QuestionAnswer> getAdvancedAnswers() {
        return advancedAnswers;
    }

    public void setAdvancedAnswers(Map<Long, QuestionAnswer> advancedAnswers) {
        this.advancedAnswers = advancedAnswers;
    }

    public String getCustomInterests() {
        return customInterests;
    }

    public void setCustomInterests(String customInterests) {
        this.customInterests = customInterests;
    }

    public String getPersonalCareerGoal() {
        return personalCareerGoal;
    }

    public void setPersonalCareerGoal(String personalCareerGoal) {
        this.personalCareerGoal = personalCareerGoal;
    }
}
