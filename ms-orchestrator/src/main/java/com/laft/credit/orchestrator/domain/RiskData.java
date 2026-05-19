package com.laft.credit.orchestrator.domain;

import java.math.BigDecimal;
import java.util.List;

public class RiskData {
    private final int score;
    private final BigDecimal totalMonthlyDebts;
    private final List<DebtInfo> debts;

    public RiskData(int score, BigDecimal totalMonthlyDebts, List<DebtInfo> debts) {
        this.score = score;
        this.totalMonthlyDebts = totalMonthlyDebts;
        this.debts = debts;
    }

    public int getScore() { return score; }
    public BigDecimal getTotalMonthlyDebts() { return totalMonthlyDebts; }
    public List<DebtInfo> getDebts() { return debts; }

    public static class DebtInfo {
        private String description;
        private BigDecimal monthlyPayment;

        public DebtInfo(String description, BigDecimal monthlyPayment) {
            this.description = description;
            this.monthlyPayment = monthlyPayment;
        }

        public String getDescription() { return description; }
        public BigDecimal getMonthlyPayment() { return monthlyPayment; }
    }
}
