package com.laft.credit.risks.application.service;

import com.laft.credit.risks.application.ports.in.GetDebtsUseCase;
import com.laft.credit.risks.application.ports.in.GetRiskScoreUseCase;
import com.laft.credit.risks.application.ports.in.EvaluateFullCreditUseCase;
import com.laft.credit.risks.domain.Debt;
import com.laft.credit.risks.domain.RiskScore;
import com.laft.credit.risks.domain.FullEvaluationResult;
import com.laft.credit.client.domain.Client;
import com.laft.credit.client.infrastructure.repository.ClientRepository;
import com.laft.credit.evaluation.domain.CreditEvaluation;
import com.laft.credit.evaluation.infrastructure.repository.CreditEvaluationRepository;
import com.laft.credit.movement.infrastructure.repository.MovementRepository;
import com.laft.credit.movement.domain.Movement;
import com.laft.credit.dni.infrastructure.grpc.DniService;
import com.laft.credit.dni.infrastructure.grpc.DniRequest;
import com.laft.credit.dni.infrastructure.grpc.DniResponse;

import io.quarkus.grpc.GrpcClient;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import io.quarkus.narayana.jta.QuarkusTransaction;
import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

@ApplicationScoped
public class RiskEvaluationService implements GetRiskScoreUseCase, GetDebtsUseCase, EvaluateFullCreditUseCase {

    private final Random random = new Random();

    @Inject
    MovementRepository movementRepository;

    @Inject
    ClientRepository clientRepository;

    @Inject
    CreditEvaluationRepository creditRepository;

    @GrpcClient("dni")
    DniService dniService;

    public void ensureClientExists(String cedula, double salary) {
        Client existingClient = QuarkusTransaction.requiringNew().call(() -> clientRepository.findById(cedula));
        
        if (existingClient == null) {
            QuarkusTransaction.requiringNew().run(() -> {
                clientRepository.persist(new Client(cedula, BigDecimal.valueOf(salary)));
            });
            QuarkusTransaction.requiringNew().run(() -> {
                int numMovements = random.nextInt(3) + 3;
                for (int i = 0; i < numMovements; i++) {
                    movementRepository.persist(new Movement(
                        cedula,
                        "MOCK_TX_" + (i+1),
                        BigDecimal.valueOf(random.nextInt(500) + 100),
                        LocalDateTime.now().minusDays(random.nextInt(30))
                    ));
                }
            });
        }
    }

    @Override
    public FullEvaluationResult evaluate(String cedula, double amount, int years, double salary, String lang) {
        // This method is now legacy or can be used for backward compatibility.
        // It's better if Orchestrator calls specific data endpoints.
        ensureClientExists(cedula, salary);
        
        DniResponse dniRes = dniService.validateDni(DniRequest.newBuilder().setCedula(cedula).build())
            .await().atMost(Duration.ofSeconds(5));
        
        if (!dniRes.getIsValid()) {
            return saveAndReturn(cedula, amount, years, FullEvaluationResult.RECHAZADO, dniRes.getMessage());
        }

        int score = getRiskScore(cedula).score();
        
        BigDecimal totalMonthlyDebts = getDebts(cedula).stream()
            .map(Debt::getMonthlyPayment)
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        // Calculate monthly payment for the requested credit: (Amount / (Years * 12))
        BigDecimal requestedMonthlyPayment = BigDecimal.valueOf(amount)
            .divide(BigDecimal.valueOf(years * 12), 2, java.math.RoundingMode.HALF_UP);

        boolean hasGoodScore = score >= 40; // Lowered threshold from 70 to 40 for prototype
        BigDecimal totalImpact = totalMonthlyDebts.add(requestedMonthlyPayment);
        BigDecimal maxAllowed = BigDecimal.valueOf(salary).multiply(new BigDecimal("0.45")); // Increased to 45%
        
        boolean hasCapacity = totalImpact.compareTo(maxAllowed) <= 0;

        if (hasGoodScore && hasCapacity) {
            return saveAndReturn(cedula, amount, years, FullEvaluationResult.APROBADO, 
                String.format("Crédito aprobado. Score: %d, Capacidad: %s/%s", score, totalImpact, maxAllowed));
        } else {
            String reason = !hasGoodScore ? "Score insuficiente (" + score + ")." : "Capacidad de pago insuficiente.";
            return saveAndReturn(cedula, amount, years, FullEvaluationResult.RECHAZADO, 
                String.format("No cumple criterios: %s Capacidad: %s/%s", reason, totalImpact, maxAllowed));
        }
    }

    private FullEvaluationResult saveAndReturn(String cedula, double amount, int years, String estado, String msg) {
        return QuarkusTransaction.requiringNew().call(() -> {
            CreditEvaluation eval = new CreditEvaluation();
            eval.setCedula(cedula);
            eval.setMontoSolicitado(BigDecimal.valueOf(amount));
            eval.setTiempoEnAnios(years);
            eval.setFecha(LocalDateTime.now());
            eval.setEstadoFinal(estado);
            eval.setMensaje(msg); // Ensure message is saved if field exists
            creditRepository.persist(eval);
            
            return new FullEvaluationResult(estado, msg);
        });
    }

    @Override
    public List<Debt> getDebts(String cedula) {
        var movements = QuarkusTransaction.requiringNew().call(() -> movementRepository.findByCedula(cedula));
        
        if (movements == null || movements.isEmpty()) {
            return List.of();
        }

        // Mock: Treating 20% of movements as monthly debts to be more realistic
        return movements.stream()
            .map(m -> new Debt(m.getConcept(), m.getAmount().multiply(new BigDecimal("0.20"))))
            .collect(java.util.stream.Collectors.toList());
    }

    @Override
    public RiskScore getRiskScore(String cedula) {
        // Mock score: 40-100 range to be more favorable
        return new RiskScore(random.nextInt(61) + 40);
    }
}
