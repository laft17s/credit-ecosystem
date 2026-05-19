package com.laft.credit.orchestrator.domain;

import java.math.BigDecimal;
import java.util.List;

public class EvaluationResult {
    public static final String APROBADO = "APROBADO";
    public static final String RECHAZADO = "RECHAZADO";

    private final String estado;
    private final String mensaje;
    private final int score;
    private final BigDecimal totalDebts;
    private final String formula;
    private final List<RiskData.DebtInfo> debtsDetail;

    public EvaluationResult(String estado, String mensaje, int score, BigDecimal totalDebts, String formula, List<RiskData.DebtInfo> debtsDetail) {
        this.estado = estado;
        this.mensaje = mensaje;
        this.score = score;
        this.totalDebts = totalDebts;
        this.formula = formula;
        this.debtsDetail = debtsDetail;
    }

    public EvaluationResult(String estado, String mensaje) {
        this(estado, mensaje, 0, BigDecimal.ZERO, "N/A", java.util.Collections.emptyList());
    }

    public String getEstado() { return estado; }
    public String getMensaje() { return mensaje; }
    public int getScore() { return score; }
    public BigDecimal getTotalDebts() { return totalDebts; }
    public String getFormula() { return formula; }
    public List<RiskData.DebtInfo> getDebtsDetail() { return debtsDetail; }
}
