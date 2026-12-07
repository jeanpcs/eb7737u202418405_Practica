package com.southerncoppercorp.platform.u202418405.monitoring.interfaces.rest.transform;

import com.southerncoppercorp.platform.u202418405.monitoring.domain.model.aggregates.EquipmentRecord;
import com.southerncoppercorp.platform.u202418405.monitoring.interfaces.rest.resources.EquipmentRecordResource;

/**
 * Assembler: {@link EquipmentRecord} to {@link EquipmentRecordResource}.
 *
 * @author Jean Pierre Condor Sandoval
 */
public class EquipmentRecordResourceFromEntityAssembler {
    private EquipmentRecordResourceFromEntityAssembler() {
    }

    public static EquipmentRecordResource toResourceFromEntity(EquipmentRecord entity) {
        return new EquipmentRecordResource(entity.getId(), entity.getEquipmentSerialNumber(),
                entity.getOperationMode().name(), entity.getTargetLoad(), entity.getCurrentLoad(),
                entity.getEquipmentState().name(), entity.getGeneratedAt(),
                entity.getCreatedAt(), entity.getUpdatedAt());
    }
}