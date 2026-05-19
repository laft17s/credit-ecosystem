package com.laft.credit.orchestrator.infrastructure.external.rest;

import com.laft.credit.orchestrator.application.ports.out.CommunicationStrategy;
import com.laft.credit.orchestrator.domain.RiskData;
import com.laft.credit.orchestrator.domain.EvaluationRequest;
import com.laft.credit.orchestrator.domain.EvaluationResult;
import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import java.math.BigDecimal;
import java.util.List;

@ApplicationScoped
public class RestCommunicationStrategy implements CommunicationStrategy {

    @RestClient
    DniRestClient dniRestClient;

    @RestClient
    RiskRestClient riskRestClient;

    @Override
    public boolean validateDni(String cedula) {
        DniResponseDto response = dniRestClient.validateDni(new DniRequestDto(cedula));
        return response.isValid();
    }

    @Override
    public RiskData getRiskData(String cedula) {
        RiskScoreResponseDto scoreRes = riskRestClient.getScore(cedula);
        List<DebtDto> debtsRes = riskRestClient.getDebts(cedula);

        List<RiskData.DebtInfo> debtsList = debtsRes.stream()
            .map(d -> new RiskData.DebtInfo(d.getDescription(), d.getMonthlyPayment()))
            .collect(java.util.stream.Collectors.toList());
        
        BigDecimal totalDebts = debtsList.stream()
            .map(RiskData.DebtInfo::getMonthlyPayment)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
            
        return new RiskData(scoreRes.getScore(), totalDebts, debtsList);
    }

    @Override
    public EvaluationResult evaluateFullCredit(EvaluationRequest request, String lang) {
        return new EvaluationResult(EvaluationResult.RECHAZADO, "Full evaluation not implemented for REST yet. Please use GRPC.");
    }

    @Override
    public String getMode() {
        return "REST";
    }
}
