package com.southerncoppercorp.platform.u202418405.monitoring.domain.services;

import com.southerncoppercorp.platform.u202418405.monitoring.domain.model.aggregates.EquipmentRecord;
import com.southerncoppercorp.platform.u202418405.monitoring.domain.model.commands.CreateEquipmentRecordCommand;

/**
 * Command service of the EquipmentRecord aggregate.
 *
 * @author Jean Pierre Condor Sandoval
 */
public interface EquipmentRecordCommandService {
    /**
     * Registers an equipment record and emits the integration event.
     *
     * @param command the creation command
     * @return the stored record
     */
    EquipmentRecord handle(CreateEquipmentRecordCommand command);
}