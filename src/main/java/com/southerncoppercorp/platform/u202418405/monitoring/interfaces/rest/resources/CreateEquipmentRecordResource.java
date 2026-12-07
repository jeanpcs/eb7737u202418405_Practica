package com.southerncoppercorp.platform.u202418405.monitoring.interfaces.rest.resources;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

import java.time.LocalDateTime;

/**
 * Request body to register an equipment record.
 *
 * @author Jean Pierre Condor Sandoval
 */
public record CreateEquipmentRecordResource(
        @NotBlank(message = "{validation.required}")
        @Schema(example = "TRX-793A-PE-0001") String equipmentSerialNumber,

        @NotBlank(message = "{validation.required}")
        @Schema(example = "ACTIVE", allowableValues = {"STAND_BY", "ACTIVE"}) String operationMode,

        @NotNull(message = "{validation.required}")
        @DecimalMin(value = "100.0", message = "{validation.targetLoad.range}")
        @DecimalMax(value = "500.0", message = "{validation.targetLoad.range}")
        @Schema(example = "350.0") Double targetLoad,

        @NotNull(message = "{validation.required}")
        @Positive(message = "{validation.positive}")
        @Schema(example = "320.5") Double currentLoad,

        @NotBlank(message = "{validation.required}")
        @Schema(example = "OPERATING", allowableValues = {"OPERATING", "MAINTENANCE"}) String equipmentState,

        @NotNull(message = "{validation.required}")
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
        @Schema(type = "string", example = "2025-06-01 10:30:00") LocalDateTime generatedAt) {
}