package com.laft.credit.risks.domain;

public record RiskScore(int score) {
    public RiskScore {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("Score must be between 0 and 100");
        }
    }
}
