package com.bulkflow.supply.platform.u202421618.supply.interfaces.rest;

import com.bulkflow.supply.platform.u202421618.supply.application.queries.GetAllMaterialSilosQuery;
import com.bulkflow.supply.platform.u202421618.supply.application.queryservices.MaterialSiloQueryService;
import com.bulkflow.supply.platform.u202421618.supply.interfaces.rest.resources.MaterialSiloResource;
import com.bulkflow.supply.platform.u202421618.supply.interfaces.rest.transform.MaterialSiloResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api/v1/material-silos") @RequiredArgsConstructor @Tag(name="Material Silos")
public class MaterialSilosController {
    private final MaterialSiloQueryService service;
    @GetMapping
    @Operation(summary="List material silos",description="Returns current stock and calculated silo status.",responses=@ApiResponse(responseCode="200",description="Silos retrieved"))
    public List<MaterialSiloResource> getAllMaterialSilos() {
        return service.handle(new GetAllMaterialSilosQuery()).stream().map(MaterialSiloResourceFromEntityAssembler::toResourceFromEntity).toList();
    }
}
