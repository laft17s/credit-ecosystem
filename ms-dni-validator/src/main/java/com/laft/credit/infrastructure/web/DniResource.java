package com.laft.credit.infrastructure.web;

import com.laft.credit.application.ports.in.ValidateDniUseCase;
import com.laft.credit.infrastructure.web.dto.DniRequestDto;
import com.laft.credit.infrastructure.web.dto.DniResponseDto;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/v1/dni")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class DniResource {

    @Inject
    ValidateDniUseCase validateDniUseCase;

    @POST
    @Path("/validate")
    public Response validate(DniRequestDto request) {
        boolean isValid = validateDniUseCase.validate(request.getCedula());
        String message = isValid ? "DNI is valid" : "DNI is invalid";
        return Response.ok(new DniResponseDto(isValid, message)).build();
    }
}
