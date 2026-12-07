package com.southerncoppercorp.platform.u202418405.inventory.application.internal.commandservices;

import com.southerncoppercorp.platform.u202418405.inventory.domain.model.aggregates.Equipment;
import com.southerncoppercorp.platform.u202418405.inventory.domain.model.commands.SeedEquipmentsCommand;
import com.southerncoppercorp.platform.u202418405.inventory.domain.model.commands.UpdateEquipmentPreferredLoadCommand;
import com.southerncoppercorp.platform.u202418405.inventory.domain.model.valueobjects.SerialNumber;
import com.southerncoppercorp.platform.u202418405.inventory.domain.services.EquipmentCommandService;
import com.southerncoppercorp.platform.u202418405.inventory.infrastructure.persistence.jpa.repositories.EquipmentRepository;
import com.southerncoppercorp.platform.u202418405.shared.domain.exceptions.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Objects;

/**
 * Implementation of {@link EquipmentCommandService}.
 *
 * @author Jean Pierre Condor Sandoval
 */
@Service
@RequiredArgsConstructor
public class EquipmentCommandServiceImpl implements EquipmentCommandService {

    private final EquipmentRepository equipmentRepository;

    @Override
    public void handle(SeedEquipmentsCommand command) {
        seed("TRX-793A-PE-0001", 101L, 350.0);
        seed("CAT-992K-MX-0045", 205L, 400.0);
        seed("KOM-PC4000-PE-0112", 101L, 450.5);
        seed("CAT-777G-MX-0301", 205L, 380.0);
    }

    @Override
    public void handle(UpdateEquipmentPreferredLoadCommand command) {
        var serial = new SerialNumber(command.serialNumber());
        var equipment = equipmentRepository.findBySerialNumber(serial)
                .orElseThrow(() -> new ResourceNotFoundException("error.equipment.notFound", command.serialNumber()));
        if (!Objects.equals(equipment.getPreferredLoad(), command.preferredLoad())) {
            equipment.updatePreferredLoad(command.preferredLoad());
            equipmentRepository.save(equipment);
        }
    }

    private void seed(String serialNumber, Long siteId, Double preferredLoad) {
        if (!equipmentRepository.existsBySerialNumber(new SerialNumber(serialNumber))) {
            equipmentRepository.save(new Equipment(serialNumber, siteId, preferredLoad));
        }
    }
}