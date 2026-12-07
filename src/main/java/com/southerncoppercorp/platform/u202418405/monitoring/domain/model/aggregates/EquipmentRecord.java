package com.southerncoppercorp.platform.u202418405.monitoring.domain.model.aggregates;

import com.southerncoppercorp.platform.u202418405.monitoring.domain.model.commands.CreateEquipmentRecordCommand;
import com.southerncoppercorp.platform.u202418405.monitoring.domain.model.valueobjects.EquipmentState;
import com.southerncoppercorp.platform.u202418405.monitoring.domain.model.valueobjects.OperationMode;
import com.southerncoppercorp.platform.u202418405.shared.domain.exceptions.BusinessRuleException;
import com.southerncoppercorp.platform.u202418405.shared.domain.model.aggregates.AuditableAbstractAggregateRoot;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * EquipmentRecord aggregate root of the monitoring bounded context.
 *
 * @author Jean Pierre Condor Sandoval
 */
@Entity
@Getter
@NoArgsConstructor
public class EquipmentRecord extends AuditableAbstractAggregateRoot<EquipmentRecord> {

    private static final double MIN_TARGET_LOAD = 100.0;
    private static final double MAX_TARGET_LOAD = 500.0;

    @Column(nullable = false)
    private String equipmentSerialNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OperationMode operationMode;

    @Column(nullable = false)
    private Double targetLoad;

    @Column(nullable = false)
    private Double currentLoad;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EquipmentState equipmentState;

    @Column(nullable = false)
    private LocalDateTime generatedAt;

    /**
     * Creates an equipment record applying all domain business rules.
     *
     * @param command the creation command
     */
    public EquipmentRecord(CreateEquipmentRecordCommand command) {
        if (command.equipmentSerialNumber() == null || command.equipmentSerialNumber().isBlank())
            throw new BusinessRuleException("error.field.required", "equipmentSerialNumber");
        if (command.operationMode() == null)
            throw new BusinessRuleException("error.field.required", "operationMode");
        if (command.equipmentState() == null)
            throw new BusinessRuleException("error.field.required", "equipmentState");
        if (command.targetLoad() == null || command.targetLoad() <= 0)
            throw new BusinessRuleException("error.load.positive", "targetLoad");
        if (command.targetLoad() < MIN_TARGET_LOAD || command.targetLoad() > MAX_TARGET_LOAD)
            throw new BusinessRuleException("error.targetLoad.range");
        if (command.currentLoad() == null || command.currentLoad() <= 0)
            throw new BusinessRuleException("error.load.positive", "currentLoad");
        if (command.generatedAt() == null)
            throw new BusinessRuleException("error.field.required", "generatedAt");
        if (command.generatedAt().isAfter(LocalDateTime.now()))
            throw new BusinessRuleException("error.generatedAt.future");

        this.equipmentSerialNumber = command.equipmentSerialNumber();
        this.operationMode = command.operationMode();
        this.targetLoad = command.targetLoad();
        this.currentLoad = command.currentLoad();
        this.equipmentState = command.equipmentState();
        this.generatedAt = command.generatedAt();
    }
}