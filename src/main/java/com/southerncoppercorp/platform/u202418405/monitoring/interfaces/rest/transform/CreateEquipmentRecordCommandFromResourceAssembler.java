package com.southerncoppercorp.platform.u202418405.monitoring.interfaces.rest.transform;

import com.southerncoppercorp.platform.u202418405.monitoring.domain.model.commands.CreateEquipmentRecordCommand;
import com.southerncoppercorp.platform.u202418405.monitoring.domain.model.valueobjects.EquipmentState;
import com.southerncoppercorp.platform.u202418405.monitoring.domain.model.valueobjects.OperationMode;
import com.southerncoppercorp.platform.u202418405.monitoring.interfaces.rest.resources.CreateEquipmentRecordResource;

/**
 * Assembler: {@link CreateEquipmentRecordResource} to {@link CreateEquipmentRecordCommand}.
 *
 * @author Jean Pierre Condor Sandoval
 */
public class CreateEquipmentRecordCommandFromResourceAssembler {
    private CreateEquipmentRecordCommandFromResourceAssembler() {
    }

    public static CreateEquipmentRecordCommand toCommandFromResource(CreateEquipmentRecordResource resource) {
        return new CreateEquipmentRecordCommand(
                resource.equipmentSerialNumber(),
                OperationMode.fromString(resource.operationMode()),
                resource.targetLoad(),
                resource.currentLoad(),
                EquipmentState.fromString(resource.equipmentState()),
                resource.generatedAt());
    }
}