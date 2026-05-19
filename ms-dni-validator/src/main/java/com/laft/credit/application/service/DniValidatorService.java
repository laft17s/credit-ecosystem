package com.laft.credit.application.service;

import com.laft.credit.application.ports.in.ValidateDniUseCase;
import com.laft.credit.dni.infrastructure.repository.ProvinceRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import io.quarkus.narayana.jta.QuarkusTransaction;

@ApplicationScoped
public class DniValidatorService implements ValidateDniUseCase {

    @Inject
    ProvinceRepository provinceRepository;

    @Override
    public boolean validate(String dniStr) {
        if (dniStr == null || dniStr.length() != 10 || !dniStr.matches("^[0-9]+$")) {
            return false;
        }

        // 1. Verificar los dos primeros dígitos (Provincia)
        String provinciaCode = dniStr.substring(0, 2);
        boolean provinceExists = QuarkusTransaction.requiringNew().call(() -> 
            provinceRepository.findByCode(provinciaCode) != null
        );
        
        if (!provinceExists) {
            return false;
        }

        // 2. Validar el tercer dígito (Persona natural < 6)
        int tercerDigito = Character.getNumericValue(dniStr.charAt(2));
        if (tercerDigito >= 6) {
            return false;
        }

        // 3. Aplicar coeficientes y sumatoria (Módulo 10)
        int[] coeficientes = {2, 1, 2, 1, 2, 1, 2, 1, 2};
        int suma = 0;

        for (int i = 0; i < 9; i++) {
            int digito = Character.getNumericValue(dniStr.charAt(i));
            int producto = digito * coeficientes[i];
            if (producto >= 10) {
                producto -= 9;
            }
            suma += producto;
        }

        // 4. Obtener el dígito verificador
        int digitoVerificadorCalculado;
        int residuo = suma % 10;
        if (residuo == 0) {
            digitoVerificadorCalculado = 0;
        } else {
            digitoVerificadorCalculado = 10 - residuo;
        }

        int digitoVerificadorReal = Character.getNumericValue(dniStr.charAt(9));

        return digitoVerificadorCalculado == digitoVerificadorReal;
    }
}
