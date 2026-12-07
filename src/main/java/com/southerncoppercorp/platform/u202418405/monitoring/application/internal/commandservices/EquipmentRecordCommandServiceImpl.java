package com.southerncoppercorp.platform.u202418405.monitoring.application.internal.commandservices;

import com.southerncoppercorp.platform.u202418405.monitoring.application.internal.outboundservices.acl.ExternalInventoryService;
import com.southerncoppercorp.platform.u202418405.monitoring.domain.model.aggregates.EquipmentRecord;
import com.southerncoppercorp.platform.u202418405.monitoring.domain.model.commands.CreateEquipmentRecordCommand;
import com.southerncoppercorp.platform.u202418405.monitoring.domain.model.events.EquipmentRecordRegisteredEvent;
import com.southerncoppercorp.platform.u202418405.monitoring.domain.services.EquipmentRecordCommandService;
import com.southerncoppercorp.platform.u202418405.monitoring.infrastructure.persistence.jpa.repositories.EquipmentRecordRepository;
import com.southerncoppercorp.platform.u202418405.shared.domain.exceptions.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Implementation of {@link EquipmentRecordCommandService}.
 *
 * @author Jean Pierre Condor Sandoval
 */
@Service
@RequiredArgsConstructor
public class EquipmentRecordCommandServiceImpl implements EquipmentRecordCommandService {

    private final EquipmentRecordRepository equipmentRecordRepository;
    private final ExternalInventoryService externalInventoryService;
    private final ApplicationEventPublisher eventPublisher;

    @Override
    @Transactional
    public EquipmentRecord handle(CreateEquipmentRecordCommand command) {
        var record = new EquipmentRecord(command); // validates domain rules
        if (!externalInventoryService.existsEquipmentBySerialNumber(command.equipmentSerialNumber())) {
            throw new ResourceNotFoundException("error.equipment.notFound", command.equipmentSerialNumber());
        }
        var saved = equipmentRecordRepository.save(record);
        eventPublisher.publishEvent(new EquipmentRecordRegisteredEvent(
                saved.getEquipmentSerialNumber(), saved.getTargetLoad()));
        return saved;
    }
}