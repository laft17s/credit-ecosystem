package com.laft.credit.orchestrator.application.service;

import com.laft.credit.orchestrator.application.ports.in.EvaluateCreditUseCase;
import com.laft.credit.orchestrator.application.ports.out.CommunicationStrategy;
import com.laft.credit.orchestrator.domain.EvaluationRequest;
import com.laft.credit.orchestrator.domain.EvaluationResult;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Instance;
import jakarta.inject.Inject;
import org.eclipse.microprofile.config.inject.ConfigProperty;

@ApplicationScoped
public class CreditEvaluationService implements EvaluateCreditUseCase {

    @Inject
    Instance<CommunicationStrategy> communicationStrategies;

    @ConfigProperty(name = "credit.evaluation.default-mode", defaultValue = "GRPC")
    String defaultMode;

    @Override
    public EvaluationResult evaluate(EvaluationRequest request, String mode, String lang) {
        String finalMode = (mode == null || mode.isEmpty()) ? defaultMode : mode;
        CommunicationStrategy strategy = getStrategy(finalMode);
        
        // Delegating all logic (DNI, Risk, Persistance) to the strategy/RiskService
        return strategy.evaluateFullCredit(request, lang);
    }

    @Override
    public boolean validateDni(String cedula) {
        // Use the default strategy (likely GRPC) to validate DNI
        CommunicationStrategy strategy = getStrategy(defaultMode);
        return strategy.validateDni(cedula);
    }

    private CommunicationStrategy getStrategy(String mode) {
        for (CommunicationStrategy strategy : communicationStrategies) {
            if (strategy.getMode().equalsIgnoreCase(mode)) {
                return strategy;
            }
        }
        throw new IllegalArgumentException("Unknown communication mode: " + mode);
    }
}
