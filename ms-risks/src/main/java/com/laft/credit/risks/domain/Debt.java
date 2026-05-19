package com.laft.credit.risks.domain;

import java.math.BigDecimal;

public class Debt {
    private String description;
    private BigDecimal monthlyPayment;

    public Debt(String description, BigDecimal monthlyPayment) {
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
