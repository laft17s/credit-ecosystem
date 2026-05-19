package com.laft.credit.orchestrator.infrastructure.external.rest;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import java.util.List;

@Path("/v1/risks")
@RegisterRestClient
public interface RiskRestClient {

    @GET
    @Path("/score/{cedula}")
    @Produces(MediaType.APPLICATION_JSON)
    RiskScoreResponseDto getScore(@PathParam("cedula") String cedula);

    @GET
    @Path("/debts/{cedula}")
    @Produces(MediaType.APPLICATION_JSON)
    List<DebtDto> getDebts(@PathParam("cedula") String cedula);
}
