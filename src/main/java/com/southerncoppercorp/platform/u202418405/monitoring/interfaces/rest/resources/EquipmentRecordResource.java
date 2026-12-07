package com.southerncoppercorp.platform.u202418405.monitoring.interfaces.rest.resources;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;
import java.util.Date;

/**
 * Equipment record response (includes audit attributes).
 *
 * @author Jean Pierre Condor Sandoval
 */
public record EquipmentRecordResource(
        Long id,
        String equipmentSerialNumber,
        String operationMode,
        Double targetLoad,
        Double currentLoad,
        String equipmentState,
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime generatedAt,
        Date createdAt,
        Date updatedAt) {
}