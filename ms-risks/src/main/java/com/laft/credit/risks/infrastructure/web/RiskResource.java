package com.laft.credit.risks.infrastructure.web;

import com.laft.credit.risks.application.ports.in.GetDebtsUseCase;
import com.laft.credit.risks.application.ports.in.GetRiskScoreUseCase;
import com.laft.credit.risks.domain.Debt;
import com.laft.credit.risks.domain.RiskScore;
import com.laft.credit.risks.infrastructure.web.dto.DebtDto;
import com.laft.credit.risks.infrastructure.web.dto.RiskScoreResponseDto;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import java.util.stream.Collectors;

@Path("/v1/risks")
@Produces(MediaType.APPLICATION_JSON)
public class RiskResource {

    @Inject
    GetRiskScoreUseCase getRiskScoreUseCase;

    @Inject
    GetDebtsUseCase getDebtsUseCase;

    @GET
    @Path("/score/{cedula}")
    public Response getScore(@PathParam("cedula") String cedula) {
        RiskScore score = getRiskScoreUseCase.getRiskScore(cedula);
        return Response.ok(new RiskScoreResponseDto(score.score())).build();
    }

    @GET
    @Path("/debts/{cedula}")
    public Response getDebts(@PathParam("cedula") String cedula) {
        List<Debt> debts = getDebtsUseCase.getDebts(cedula);
        List<DebtDto> dtos = debts.stream()
            .map(d -> new DebtDto(d.getDescription(), d.getMonthlyPayment()))
            .collect(Collectors.toList());
        return Response.ok(dtos).build();
    }
}
