package com.southerncoppercorp.platform.u202418405.inventory.application.internal.eventhandlers;

import com.southerncoppercorp.platform.u202418405.inventory.domain.model.commands.UpdateEquipmentPreferredLoadCommand;
import com.southerncoppercorp.platform.u202418405.inventory.domain.services.EquipmentCommandService;
import com.southerncoppercorp.platform.u202418405.monitoring.domain.model.events.EquipmentRecordRegisteredEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

/**
 * Updates the equipment preferred load when a record with a different target load is registered.
 *
 * @author Jean Pierre Condor Sandoval
 */
@Service
@RequiredArgsConstructor
public class EquipmentRecordRegisteredEventHandler {

    private final EquipmentCommandService equipmentCommandService;

    /**
     * Handles {@link EquipmentRecordRegisteredEvent}.
     *
     * @param event the integration event
     */
    @EventListener
    public void on(EquipmentRecordRegisteredEvent event) {
        equipmentCommandService.handle(
                new UpdateEquipmentPreferredLoadCommand(event.equipmentSerialNumber(), event.targetLoad()));
    }
}