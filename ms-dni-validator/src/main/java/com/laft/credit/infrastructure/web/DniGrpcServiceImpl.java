package com.laft.credit.infrastructure.web;

import com.laft.credit.application.ports.in.ValidateDniUseCase;
import com.laft.credit.dni.infrastructure.grpc.DniRequest;
import com.laft.credit.dni.infrastructure.grpc.DniResponse;
import com.laft.credit.dni.infrastructure.grpc.DniService;
import io.quarkus.grpc.GrpcService;
import io.smallrye.mutiny.Uni;
import jakarta.inject.Inject;

import io.smallrye.common.annotation.Blocking;

@GrpcService
@Blocking
public class DniGrpcServiceImpl implements DniService {

    @Inject
    ValidateDniUseCase validateDniUseCase;

    @Override
    public Uni<DniResponse> validateDni(DniRequest request) {
        boolean isValid = validateDniUseCase.validate(request.getCedula());
        String message = isValid ? "DNI is valid" : "DNI is invalid";
        
        return Uni.createFrom().item(DniResponse.newBuilder()
                .setIsValid(isValid)
                .setMessage(message)
                .build());
    }
}
