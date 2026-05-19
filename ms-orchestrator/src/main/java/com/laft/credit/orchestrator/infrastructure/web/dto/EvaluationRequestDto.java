package com.laft.credit.orchestrator.infrastructure.web.dto;

import java.math.BigDecimal;

public class EvaluationRequestDto {
    private String cedula;
    private BigDecimal montoSolicitado;
    private Integer tiempoEnAnios;
    private BigDecimal salario;
    private String communicationMode = "GRPC"; // Default

    public String getCedula() { return cedula; }
    public void setCedula(String cedula) { this.cedula = cedula; }
    public BigDecimal getMontoSolicitado() { return montoSolicitado; }
    public void setMontoSolicitado(BigDecimal montoSolicitado) { this.montoSolicitado = montoSolicitado; }
    public Integer getTiempoEnAnios() { return tiempoEnAnios; }
    public void setTiempoEnAnios(Integer tiempoEnAnios) { this.tiempoEnAnios = tiempoEnAnios; }
    public BigDecimal getSalario() { return salario; }
    public void setSalario(BigDecimal salario) { this.salario = salario; }
    public String getCommunicationMode() { return communicationMode; }
    public void setCommunicationMode(String communicationMode) { this.communicationMode = communicationMode; }
}
