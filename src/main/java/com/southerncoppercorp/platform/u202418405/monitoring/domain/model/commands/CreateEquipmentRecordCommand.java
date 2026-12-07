package com.southerncoppercorp.platform.u202418405.monitoring.domain.model.commands;

import com.southerncoppercorp.platform.u202418405.monitoring.domain.model.valueobjects.EquipmentState;
import com.southerncoppercorp.platform.u202418405.monitoring.domain.model.valueobjects.OperationMode;

import java.time.LocalDateTime;

/**
 * Command to register an equipment record.
 *
 * @param equipmentSerialNumber serial number of an existing equipment
 * @param operationMode         operation mode
 * @param targetLoad            target load in tons (100.0 - 500.0)
 * @param currentLoad           current load in tons
 * @param equipmentState        equipment state
 * @param generatedAt           generation date-time (not in the future)
 * @author Jean Pierre Condor Sandoval
 */
public record CreateEquipmentRecordCommand(String equipmentSerialNumber, OperationMode operationMode,
                                           Double targetLoad, Double currentLoad,
                                           EquipmentState equipmentState, LocalDateTime generatedAt) {
}