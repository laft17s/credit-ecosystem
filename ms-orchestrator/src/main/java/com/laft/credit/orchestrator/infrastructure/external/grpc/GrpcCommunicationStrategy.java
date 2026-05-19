package com.laft.credit.orchestrator.infrastructure.external.grpc;

import com.laft.credit.orchestrator.application.ports.out.CommunicationStrategy;
import com.laft.credit.orchestrator.domain.RiskData;
import com.laft.credit.risks.infrastructure.grpc.*;
import io.quarkus.grpc.GrpcClient;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import java.math.BigDecimal;
import java.time.Duration;
import java.util.List;

import com.laft.credit.orchestrator.domain.EvaluationRequest;
import com.laft.credit.orchestrator.domain.EvaluationResult;

@ApplicationScoped
public class GrpcCommunicationStrategy implements CommunicationStrategy {

    @GrpcClient("risks")
    com.laft.credit.risks.infrastructure.grpc.RiskEvaluatorGrpc.RiskEvaluatorBlockingStub riskService;

    @GrpcClient("dni")
    com.laft.credit.dni.infrastructure.grpc.DniServiceGrpc.DniServiceBlockingStub dniValidatorService;

    @Override
    public boolean validateDni(String cedula) {
        com.laft.credit.dni.infrastructure.grpc.DniRequest req = com.laft.credit.dni.infrastructure.grpc.DniRequest.newBuilder()
            .setCedula(cedula)
            .build();
        
        com.laft.credit.dni.infrastructure.grpc.DniResponse res = dniValidatorService.validateDni(req);
            
        return res.getIsValid();
    }

    @Override
    public RiskData getRiskData(String cedula) {
        return getRiskData(cedula, 0.0);
    }

    public RiskData getRiskData(String cedula, double salario) {
        RiskRequest req = RiskRequest.newBuilder()
            .setCedula(cedula)
            .setSalario(salario)
            .build();
        
        RiskScoreResponse scoreRes = riskService.getRiskScore(req);
        DebtsResponse debtsRes = riskService.getDebts(req);

        List<RiskData.DebtInfo> debtsList = debtsRes.getDebtsList().stream()
            .map(d -> new RiskData.DebtInfo(d.getDescription(), BigDecimal.valueOf(d.getMonthlyPayment())))
            .collect(java.util.stream.Collectors.toList());

        BigDecimal totalDebts = debtsList.stream()
            .map(RiskData.DebtInfo::getMonthlyPayment)
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        return new RiskData(scoreRes.getScore(), totalDebts, debtsList);
    }

    @Override
    public EvaluationResult evaluateFullCredit(EvaluationRequest request, String lang) {
        FullEvaluationRequest req = FullEvaluationRequest.newBuilder()
            .setCedula(request.getCedula())
            .setMontoSolicitado(request.getMontoSolicitado().doubleValue())
            .setTiempoEnAnios(request.getTiempoEnAnios())
            .setSalario(request.getSalario().doubleValue())
            .setLang(lang != null ? lang : "es")
            .build();

        FullEvaluationResponse res = riskService.evaluateFullCredit(req);

        // Fetch details for the UI
        RiskData riskData = getRiskData(request.getCedula(), request.getSalario().doubleValue());

        String formula = String.format("Calculado en RiskEvaluator para %d años.", request.getTiempoEnAnios());

        return new EvaluationResult(
            res.getEstado(), 
            res.getMensaje(), 
            riskData.getScore(), 
            riskData.getTotalMonthlyDebts(), 
            formula, 
            riskData.getDebts()
        );
    }

    @Override
    public String getMode() {
        return "GRPC";
    }
}
