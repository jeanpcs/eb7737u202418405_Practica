package com.southerncoppercorp.platform.u202418405.monitoring.interfaces.rest;

import com.southerncoppercorp.platform.u202418405.monitoring.domain.services.EquipmentRecordCommandService;
import com.southerncoppercorp.platform.u202418405.monitoring.interfaces.rest.resources.CreateEquipmentRecordResource;
import com.southerncoppercorp.platform.u202418405.monitoring.interfaces.rest.resources.EquipmentRecordResource;
import com.southerncoppercorp.platform.u202418405.monitoring.interfaces.rest.transform.CreateEquipmentRecordCommandFromResourceAssembler;
import com.southerncoppercorp.platform.u202418405.monitoring.interfaces.rest.transform.EquipmentRecordResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller for equipment records.
 *
 * @author Jean Pierre Condor Sandoval
 */
@RestController
@RequestMapping(value = "/api/v1/equipment-records", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Equipment Records", description = "Equipment monitoring endpoints")
@RequiredArgsConstructor
public class EquipmentRecordsController {

    private final EquipmentRecordCommandService equipmentRecordCommandService;

    /**
     * Registers an equipment record.
     *
     * @param resource the request body
     * @return the created record with status 201
     */
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Register an equipment record",
            description = "Registers a record for an existing equipment and emits EquipmentRecordRegisteredEvent")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Equipment record created"),
            @ApiResponse(responseCode = "400", description = "Invalid data or business rule violated"),
            @ApiResponse(responseCode = "404", description = "Equipment not found")})
    public ResponseEntity<EquipmentRecordResource> createEquipmentRecord(
            @Valid @RequestBody CreateEquipmentRecordResource resource) {
        var command = CreateEquipmentRecordCommandFromResourceAssembler.toCommandFromResource(resource);
        var saved = equipmentRecordCommandService.handle(command);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(EquipmentRecordResourceFromEntityAssembler.toResourceFromEntity(saved));
    }
}