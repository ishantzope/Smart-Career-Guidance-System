package com.guidance.career.dto;

import java.util.Map;

public class AnswerSubmission {
    private String username;

    private Map<Long, String> answers;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public Map<Long, String> getAnswers() {
        return answers;
    }

    public void setAnswers(Map<Long, String> answers) {
        this.answers = answers;
    }
}
