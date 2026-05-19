package com.laft.credit.orchestrator.application.ports.in;

import com.laft.credit.orchestrator.domain.EvaluationRequest;
import com.laft.credit.orchestrator.domain.EvaluationResult;

public interface EvaluateCreditUseCase {
    EvaluationResult evaluate(EvaluationRequest request, String communicationMode, String lang);
    boolean validateDni(String cedula);
}
