package com.guidance.career.dto;

public class QuestionAnswer {
    private String answer;
    private Long timeTakenMs;
    private String customOtherInput;

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public Long getTimeTakenMs() {
        return timeTakenMs;
    }

    public void setTimeTakenMs(Long timeTakenMs) {
        this.timeTakenMs = timeTakenMs;
    }

    public String getCustomOtherInput() {
        return customOtherInput;
    }

    public void setCustomOtherInput(String customOtherInput) {
        this.customOtherInput = customOtherInput;
    }
}
