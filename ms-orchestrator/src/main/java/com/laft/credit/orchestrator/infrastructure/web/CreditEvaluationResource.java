package com.laft.credit.orchestrator.infrastructure.web;

import com.laft.credit.orchestrator.application.ports.in.EvaluateCreditUseCase;
import com.laft.credit.orchestrator.domain.EvaluationRequest;
import com.laft.credit.orchestrator.domain.EvaluationResult;
import com.laft.credit.orchestrator.infrastructure.web.dto.EvaluationRequestDto;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.HeaderParam;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.HeaderParam;
import java.util.Map;

@Path("/v1/credit-evaluations")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CreditEvaluationResource {

    @Inject
    EvaluateCreditUseCase evaluateCreditUseCase;

    @GET
    @Path("/ping")
    public Response ping() {
        return Response.ok(Map.of("status", "UP")).build();
    }

    @GET
    @Path("/validate-dni/{cedula}")
    public Response validateDni(@PathParam("cedula") String cedula) {
        boolean isValid = evaluateCreditUseCase.validateDni(cedula);
        return Response.ok(Map.of("valid", isValid)).build();
    }

    @POST
    public Response evaluate(EvaluationRequestDto dto, @HeaderParam("Accept-Language") String lang) {
        try {
            EvaluationRequest request = new EvaluationRequest.Builder()
                .cedula(dto.getCedula())
                .montoSolicitado(dto.getMontoSolicitado())
                .tiempoEnAnios(dto.getTiempoEnAnios())
                .salario(dto.getSalario())
                .build();
                
            EvaluationResult result = evaluateCreditUseCase.evaluate(request, dto.getCommunicationMode(), lang);
            
            return Response.ok(result).build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                .entity(new EvaluationResult(EvaluationResult.RECHAZADO, e.getMessage()))
                .build();
        }
    }
}
