package com.laft.credit.risks.infrastructure.web.dto;

import java.math.BigDecimal;

public class DebtDto {
    private String description;
    private BigDecimal monthlyPayment;

    public DebtDto(String description, BigDecimal monthlyPayment) {
        this.description = description;
        this.monthlyPayment = monthlyPayment;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getMonthlyPayment() {
        return monthlyPayment;
    }
}
