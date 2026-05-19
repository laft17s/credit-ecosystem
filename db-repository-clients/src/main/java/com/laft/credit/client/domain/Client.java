package com.laft.credit.client.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;

@Entity
@Table(name = "client")
public class Client {

    @Id
    private String cedula;
    private BigDecimal salario;

    public Client() {}

    public Client(String cedula, BigDecimal salario) {
        this.cedula = cedula;
        this.salario = salario;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public BigDecimal getSalario() {
        return salario;
    }

    public void setSalario(BigDecimal salario) {
        this.salario = salario;
    }
}
