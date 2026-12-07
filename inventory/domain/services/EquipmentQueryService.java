package com.southerncoppercorp.platform.u202418405.inventory.domain.services;

import com.southerncoppercorp.platform.u202418405.inventory.domain.model.aggregates.Equipment;
import com.southerncoppercorp.platform.u202418405.inventory.domain.model.queries.GetAllEquipmentsQuery;
import com.southerncoppercorp.platform.u202418405.inventory.domain.model.queries.GetEquipmentBySerialNumberQuery;

import java.util.List;
import java.util.Optional;

/**
 * Query service of the Equipment aggregate.
 *
 * @author Jean Pierre Condor Sandoval
 */
public interface EquipmentQueryService {
    /** @return all stored equipments */
    List<Equipment> handle(GetAllEquipmentsQuery query);

    /** @return the equipment with the given serial number, if any */
    Optional<Equipment> handle(GetEquipmentBySerialNumberQuery query);
}