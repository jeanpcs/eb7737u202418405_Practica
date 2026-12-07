package com.southerncoppercorp.platform.u202418405.monitoring.domain.model.valueobjects;

import com.southerncoppercorp.platform.u202418405.shared.domain.exceptions.BusinessRuleException;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * Equipment operation mode.
 *
 * @author Jean Pierre Condor Sandoval
 */
@Getter
@RequiredArgsConstructor
public enum OperationMode {
    STAND_BY(0),
    ACTIVE(1);

    private final int id;

    /**
     * Parses a String into an {@link OperationMode}.
     *
     * @param value the text (case-insensitive)
     * @return the matching mode
     */
    public static OperationMode fromString(String value) {
        if (value == null) throw new BusinessRuleException("error.field.required", "operationMode");
        try {
            return OperationMode.valueOf(value.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new BusinessRuleException("error.operationMode.invalid", value);
        }
    }
}