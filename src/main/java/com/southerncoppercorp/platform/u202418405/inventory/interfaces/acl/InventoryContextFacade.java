package com.southerncoppercorp.platform.u202418405.inventory.interfaces.acl;

import com.southerncoppercorp.platform.u202418405.inventory.domain.model.queries.GetEquipmentBySerialNumberQuery;
import com.southerncoppercorp.platform.u202418405.inventory.domain.services.EquipmentQueryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * Facade exposing inventory capabilities to other bounded contexts (ACL).
 *
 * @author Jean Pierre Condor Sandoval
 */
@Service
@RequiredArgsConstructor
public class InventoryContextFacade {

    private final EquipmentQueryService equipmentQueryService;

    /**
     * Checks whether an equipment exists.
     *
     * @param serialNumber the serial number
     * @return true if it exists
     */
    public boolean existsEquipmentBySerialNumber(String serialNumber) {
        return equipmentQueryService.handle(new GetEquipmentBySerialNumberQuery(serialNumber)).isPresent();
    }
}