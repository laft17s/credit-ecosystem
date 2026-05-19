package com.laft.credit.risks.infrastructure.web.dto;

public class RiskScoreResponseDto {
    private int score;

    public RiskScoreResponseDto(int score) {
        this.score = score;
    }

    public int getScore() {
        return score;
    }
}
