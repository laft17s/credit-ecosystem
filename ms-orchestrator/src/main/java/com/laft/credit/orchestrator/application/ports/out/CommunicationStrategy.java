package com.laft.credit.orchestrator.application.ports.out;

import com.laft.credit.orchestrator.domain.RiskData;

import com.laft.credit.orchestrator.domain.EvaluationRequest;
import com.laft.credit.orchestrator.domain.EvaluationResult;

public interface CommunicationStrategy {
    boolean validateDni(String cedula);
    RiskData getRiskData(String cedula);
    EvaluationResult evaluateFullCredit(EvaluationRequest request, String lang);
    String getMode();
}
