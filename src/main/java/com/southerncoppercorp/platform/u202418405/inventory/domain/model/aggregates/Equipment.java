package com.southerncoppercorp.platform.u202418405.inventory.domain.model.aggregates;

import com.southerncoppercorp.platform.u202418405.inventory.domain.model.valueobjects.SerialNumber;
import com.southerncoppercorp.platform.u202418405.shared.domain.exceptions.BusinessRuleException;
import com.southerncoppercorp.platform.u202418405.shared.domain.model.aggregates.AuditableAbstractAggregateRoot;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * Equipment aggregate root of the inventory bounded context.
 *
 * @author Jean Pierre Condor Sandoval
 */
@Entity
@Getter
@NoArgsConstructor
public class Equipment extends AuditableAbstractAggregateRoot<Equipment> {

    @Embedded
    @AttributeOverride(name = "serialNumber",
            column = @Column(name = "serial_number", nullable = false, unique = true))
    private SerialNumber serialNumber;

    @Column(nullable = false)
    private Long siteId;

    @Column(nullable = false)
    private Double preferredLoad;

    /**
     * Creates an equipment.
     *
     * @param serialNumber  valid serial number text
     * @param siteId        positive site identifier
     * @param preferredLoad preferred load in tons
     */
    public Equipment(String serialNumber, Long siteId, Double preferredLoad) {
        if (siteId == null || siteId <= 0) throw new BusinessRuleException("error.siteId.positive");
        if (preferredLoad == null || preferredLoad <= 0)
            throw new BusinessRuleException("error.load.positive", "preferredLoad");
        this.serialNumber = new SerialNumber(serialNumber);
        this.siteId = siteId;
        this.preferredLoad = preferredLoad;
    }

    /**
     * Updates the preferred load.
     *
     * @param preferredLoad new positive load in tons
     */
    public void updatePreferredLoad(Double preferredLoad) {
        if (preferredLoad == null || preferredLoad <= 0)
            throw new BusinessRuleException("error.load.positive", "preferredLoad");
        this.preferredLoad = preferredLoad;
    }
}