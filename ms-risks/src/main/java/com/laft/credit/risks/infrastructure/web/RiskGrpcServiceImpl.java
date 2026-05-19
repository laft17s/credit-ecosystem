package com.laft.credit.risks.infrastructure.web;

import com.laft.credit.risks.application.ports.in.GetDebtsUseCase;
import com.laft.credit.risks.application.ports.in.GetRiskScoreUseCase;
import com.laft.credit.risks.application.ports.in.EvaluateFullCreditUseCase;
import com.laft.credit.risks.domain.Debt;
import com.laft.credit.risks.domain.RiskScore;
import com.laft.credit.risks.domain.FullEvaluationResult;
import com.laft.credit.risks.infrastructure.grpc.*;
import com.laft.credit.risks.application.service.RiskEvaluationService;
import io.quarkus.grpc.GrpcService;
import io.smallrye.mutiny.Uni;
import jakarta.inject.Inject;
import java.util.List;
import java.util.stream.Collectors;
import java.time.Duration;

import io.smallrye.common.annotation.Blocking;

@GrpcService
@Blocking
public class RiskGrpcServiceImpl implements RiskEvaluator {

    @Inject
    GetRiskScoreUseCase getRiskScoreUseCase;

    @Inject
    GetDebtsUseCase getDebtsUseCase;

    @Inject
    EvaluateFullCreditUseCase evaluateFullCreditUseCase;

    @Inject
    RiskEvaluationService riskEvaluationService;

    @Override
    public Uni<RiskScoreResponse> getRiskScore(RiskRequest request) {
        riskEvaluationService.ensureClientExists(request.getCedula(), request.getSalario());
        return Uni.createFrom().item(() -> {
            RiskScore score = getRiskScoreUseCase.getRiskScore(request.getCedula());
            return RiskScoreResponse.newBuilder().setScore(score.score()).build();
        }).onItem().delayIt().by(Duration.ofMillis(2000));
    }

    @Override
    public Uni<FullEvaluationResponse> evaluateFullCredit(FullEvaluationRequest request) {
        return Uni.createFrom().item(() -> {
            FullEvaluationResult result = evaluateFullCreditUseCase.evaluate(
                request.getCedula(),
                request.getMontoSolicitado(),
                request.getTiempoEnAnios(),
                request.getSalario(),
                request.getLang()
            );
            return FullEvaluationResponse.newBuilder()
                .setEstado(result.estado())
                .setMensaje(result.mensaje())
                .build();
        });
    }

    @Override
    public Uni<DebtsResponse> getDebts(RiskRequest request) {
        riskEvaluationService.ensureClientExists(request.getCedula(), request.getSalario());
        return Uni.createFrom().item(() -> {
            List<Debt> debts = getDebtsUseCase.getDebts(request.getCedula());
            List<DebtProto> debtProtos = debts.stream()
                .map(d -> DebtProto.newBuilder()
                    .setDescription(d.getDescription())
                    .setMonthlyPayment(d.getMonthlyPayment().doubleValue())
                    .build())
                .collect(Collectors.toList());
            return DebtsResponse.newBuilder().addAllDebts(debtProtos).build();
        }).onItem().delayIt().by(Duration.ofMillis(1500));
    }
}
