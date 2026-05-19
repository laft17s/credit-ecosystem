package com.laft.credit.orchestrator.infrastructure.external.rest;

public class DniRequestDto {
    private String cedula;

    public DniRequestDto(String cedula) {
        this.cedula = cedula;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }
}
