package com.southerncoppercorp.platform.u202418405.monitoring.domain.model.valueobjects;

import com.southerncoppercorp.platform.u202418405.shared.domain.exceptions.BusinessRuleException;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * Equipment state.
 *
 * @author Jean Pierre Condor Sandoval
 */
@Getter
@RequiredArgsConstructor
public enum EquipmentState {
    OPERATING(0),
    MAINTENANCE(1);

    private final int id;

    /**
     * Parses a String into an {@link EquipmentState}.
     *
     * @param value the text (case-insensitive)
     * @return the matching state
     */
    public static EquipmentState fromString(String value) {
        if (value == null) throw new BusinessRuleException("error.field.required", "equipmentState");
        try {
            return EquipmentState.valueOf(value.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new BusinessRuleException("error.equipmentState.invalid", value);
        }
    }
}