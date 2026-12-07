package com.southerncoppercorp.platform.u202418405.inventory.domain.services;

import com.southerncoppercorp.platform.u202418405.inventory.domain.model.commands.SeedEquipmentsCommand;
import com.southerncoppercorp.platform.u202418405.inventory.domain.model.commands.UpdateEquipmentPreferredLoadCommand;

/**
 * Command service of the Equipment aggregate.
 *
 * @author Jean Pierre Condor Sandoval
 */
public interface EquipmentCommandService {
    /** Seeds the initial equipments if they do not exist. */
    void handle(SeedEquipmentsCommand command);

    /** Updates the preferred load of the referenced equipment when it differs. */
    void handle(UpdateEquipmentPreferredLoadCommand command);
}