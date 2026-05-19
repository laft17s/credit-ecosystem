package com.laft.credit.orchestrator.infrastructure.external.rest;

import java.math.BigDecimal;

public class DebtDto {
    private String description;
    private BigDecimal monthlyPayment;

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getMonthlyPayment() {
        return monthlyPayment;
    }

    public void setMonthlyPayment(BigDecimal monthlyPayment) {
        this.monthlyPayment = monthlyPayment;
    }
}
