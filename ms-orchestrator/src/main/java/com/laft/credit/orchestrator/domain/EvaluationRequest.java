package com.laft.credit.orchestrator.domain;

import java.math.BigDecimal;

public class EvaluationRequest {
    private final String cedula;
    private final BigDecimal montoSolicitado;
    private final Integer tiempoEnAnios;
    private final BigDecimal salario;

    private EvaluationRequest(Builder builder) {
        this.cedula = builder.cedula;
        this.montoSolicitado = builder.montoSolicitado;
        this.tiempoEnAnios = builder.tiempoEnAnios;
        this.salario = builder.salario;
    }

    public String getCedula() { return cedula; }
    public BigDecimal getMontoSolicitado() { return montoSolicitado; }
    public Integer getTiempoEnAnios() { return tiempoEnAnios; }
    public BigDecimal getSalario() { return salario; }

    public static class Builder {
        private String cedula;
        private BigDecimal montoSolicitado;
        private Integer tiempoEnAnios;
        private BigDecimal salario;

        public Builder cedula(String cedula) {
            this.cedula = cedula;
            return this;
        }

        public Builder montoSolicitado(BigDecimal montoSolicitado) {
            this.montoSolicitado = montoSolicitado;
            return this;
        }

        public Builder tiempoEnAnios(Integer tiempoEnAnios) {
            this.tiempoEnAnios = tiempoEnAnios;
            return this;
        }

        public Builder salario(BigDecimal salario) {
            this.salario = salario;
            return this;
        }

        public EvaluationRequest build() {
            if (cedula == null || montoSolicitado == null || tiempoEnAnios == null || salario == null) {
                throw new IllegalArgumentException("All fields are required");
            }
            if (montoSolicitado.compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException("Amount must be positive");
            }
            return new EvaluationRequest(this);
        }
    }
}
