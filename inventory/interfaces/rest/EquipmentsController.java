package com.southerncoppercorp.platform.u202418405.inventory.interfaces.rest;

import com.southerncoppercorp.platform.u202418405.inventory.domain.model.queries.GetAllEquipmentsQuery;
import com.southerncoppercorp.platform.u202418405.inventory.domain.services.EquipmentQueryService;
import com.southerncoppercorp.platform.u202418405.inventory.interfaces.rest.resources.EquipmentResource;
import com.southerncoppercorp.platform.u202418405.inventory.interfaces.rest.transform.EquipmentResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * REST controller for equipments.
 *
 * @author Jean Pierre Condor Sandoval
 */
@RestController
@RequestMapping(value = "/api/v1/equipments", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Equipments", description = "Equipment inventory endpoints")
@RequiredArgsConstructor
public class EquipmentsController {

    private final EquipmentQueryService equipmentQueryService;

    /**
     * Gets all equipments.
     *
     * @return the list of equipments
     */
    @GetMapping
    @Operation(summary = "Get all equipments", description = "Returns every stored equipment")
    @ApiResponses({@ApiResponse(responseCode = "200", description = "Equipments retrieved")})
    public ResponseEntity<List<EquipmentResource>> getAllEquipments() {
        var resources = equipmentQueryService.handle(new GetAllEquipmentsQuery()).stream()
                .map(EquipmentResourceFromEntityAssembler::toResourceFromEntity)
                .toList();
        return ResponseEntity.ok(resources);
    }
}