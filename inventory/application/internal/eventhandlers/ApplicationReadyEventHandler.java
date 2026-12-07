package com.southerncoppercorp.platform.u202418405.inventory.application.internal.eventhandlers;

import com.southerncoppercorp.platform.u202418405.inventory.domain.model.commands.SeedEquipmentsCommand;
import com.southerncoppercorp.platform.u202418405.inventory.domain.services.EquipmentCommandService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

/**
 * Seeds the equipments table when the application is ready.
 *
 * @author Jean Pierre Condor Sandoval
 */
@Service("inventoryApplicationReadyEventHandler")
@RequiredArgsConstructor
public class ApplicationReadyEventHandler {

    private final EquipmentCommandService equipmentCommandService;

    /**
     * Handles {@link ApplicationReadyEvent}.
     *
     * @param event the event
     */
    @EventListener
    public void on(ApplicationReadyEvent event) {
        equipmentCommandService.handle(new SeedEquipmentsCommand());
    }
}