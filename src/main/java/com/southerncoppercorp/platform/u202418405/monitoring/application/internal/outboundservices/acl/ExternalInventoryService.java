package com.southerncoppercorp.platform.u202418405.monitoring.application.internal.outboundservices.acl;

import com.southerncoppercorp.platform.u202418405.inventory.interfaces.acl.InventoryContextFacade;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * Anti-Corruption Layer: monitoring's gateway to the inventory bounded context.
 *
 * @author Jean Pierre Condor Sandoval
 */
@Service
@RequiredArgsConstructor
public class ExternalInventoryService {

    private final InventoryContextFacade inventoryContextFacade;

    /**
     * Checks if an equipment exists in inventory.
     *
     * @param serialNumber the serial number
     * @return true if it exists
     */
    public boolean existsEquipmentBySerialNumber(String serialNumber) {
        return inventoryContextFacade.existsEquipmentBySerialNumber(serialNumber);
    }
}