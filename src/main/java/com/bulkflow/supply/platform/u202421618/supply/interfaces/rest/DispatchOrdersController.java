package com.bulkflow.supply.platform.u202421618.supply.interfaces.rest;

import com.bulkflow.supply.platform.u202421618.shared.application.result.*;
import com.bulkflow.supply.platform.u202421618.supply.application.commandservices.DispatchOrderCommandService;
import com.bulkflow.supply.platform.u202421618.supply.domain.model.aggregates.DispatchOrder;
import com.bulkflow.supply.platform.u202421618.supply.domain.model.exceptions.SupplyException;
import com.bulkflow.supply.platform.u202421618.supply.interfaces.rest.resources.*;
import com.bulkflow.supply.platform.u202421618.supply.interfaces.rest.transform.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/v1/dispatch-orders") @RequiredArgsConstructor @Tag(name="Dispatch Orders")
public class DispatchOrdersController {
    private final DispatchOrderCommandService service;
    @PostMapping
    @Operation(summary="Register a dispatch order",description="Commits material and reserves the silo discharge point.",responses={@ApiResponse(responseCode="201",description="Created"),@ApiResponse(responseCode="400",description="Invalid data"),@ApiResponse(responseCode="404",description="Silo not found"),@ApiResponse(responseCode="409",description="Unavailable silo or concurrent update"),@ApiResponse(responseCode="422",description="Incompatible unit or insufficient stock")})
    public ResponseEntity<DispatchOrderResource> createDispatchOrder(@Valid @RequestBody CreateDispatchOrderResource resource) {
        var result=service.handle(CreateDispatchOrderCommandFromResourceAssembler.toCommandFromResource(resource));
        return switch(result) {
            case Result.Success<DispatchOrder,ApplicationError> success -> ResponseEntity.status(HttpStatus.CREATED).body(DispatchOrderResourceFromEntityAssembler.toResourceFromEntity(success.value()));
            case Result.Failure<DispatchOrder,ApplicationError> failure -> throw new SupplyException(failure.error().status(),failure.error().messageKey());
        };
    }
}
