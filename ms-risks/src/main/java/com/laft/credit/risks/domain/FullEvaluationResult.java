package com.laft.credit.risks.domain;

public record FullEvaluationResult(String estado, String mensaje) {
    public static final String APROBADO = "APROBADO";
    public static final String RECHAZADO = "RECHAZADO";
}
