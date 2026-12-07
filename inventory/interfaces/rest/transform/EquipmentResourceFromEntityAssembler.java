package com.southerncoppercorp.platform.u202418405.inventory.interfaces.rest.transform;

import com.southerncoppercorp.platform.u202418405.inventory.domain.model.aggregates.Equipment;
import com.southerncoppercorp.platform.u202418405.inventory.interfaces.rest.resources.EquipmentResource;

/**
 * Assembler: {@link Equipment} to {@link EquipmentResource}.
 *
 * @author Jean Pierre Condor Sandoval
 */
public class EquipmentResourceFromEntityAssembler {
    private EquipmentResourceFromEntityAssembler() {
    }

    public static EquipmentResource toResourceFromEntity(Equipment entity) {
        return new EquipmentResource(entity.getId(), entity.getSerialNumber().serialNumber(),
                entity.getSiteId(), entity.getPreferredLoad());
    }
}