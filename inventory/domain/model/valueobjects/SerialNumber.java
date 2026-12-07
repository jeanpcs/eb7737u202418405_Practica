package com.southerncoppercorp.platform.u202418405.inventory.domain.model.valueobjects;

import com.southerncoppercorp.platform.u202418405.shared.domain.exceptions.BusinessRuleException;
import jakarta.persistence.Embeddable;

import java.util.regex.Pattern;

/**
 * Value object for an equipment serial number. Format: PREFIX-MODEL-COUNTRY-NUMBER.
 *
 * @param serialNumber the serial number text
 * @author Jean Pierre Condor Sandoval
 */
@Embeddable
public record SerialNumber(String serialNumber) {

    private static final Pattern FORMAT = Pattern.compile("^[A-Z]{3}-[A-Z0-9]{2,10}-[A-Z]{2}-\\d{4}$");

    public SerialNumber {
        if (serialNumber == null || !FORMAT.matcher(serialNumber).matches()) {
            throw new BusinessRuleException("error.serialNumber.invalid", serialNumber);
        }
    }
}