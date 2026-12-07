package com.southerncoppercorp.platform.u202418405.inventory.application.internal.queryservices;

import com.southerncoppercorp.platform.u202418405.inventory.domain.model.aggregates.Equipment;
import com.southerncoppercorp.platform.u202418405.inventory.domain.model.queries.GetAllEquipmentsQuery;
import com.southerncoppercorp.platform.u202418405.inventory.domain.model.queries.GetEquipmentBySerialNumberQuery;
import com.southerncoppercorp.platform.u202418405.inventory.domain.model.valueobjects.SerialNumber;
import com.southerncoppercorp.platform.u202418405.inventory.domain.services.EquipmentQueryService;
import com.southerncoppercorp.platform.u202418405.inventory.infrastructure.persistence.jpa.repositories.EquipmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Implementation of {@link EquipmentQueryService}.
 *
 * @author Jean Pierre Condor Sandoval
 */
@Service
@RequiredArgsConstructor
public class EquipmentQueryServiceImpl implements EquipmentQueryService {

    private final EquipmentRepository equipmentRepository;

    @Override
    public List<Equipment> handle(GetAllEquipmentsQuery query) {
        return equipmentRepository.findAll();
    }

    @Override
    public Optional<Equipment> handle(GetEquipmentBySerialNumberQuery query) {
        return equipmentRepository.findBySerialNumber(new SerialNumber(query.serialNumber()));
    }
}