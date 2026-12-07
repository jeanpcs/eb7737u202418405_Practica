package com.southerncoppercorp.platform.u202418405.shared.domain.exceptions;

import lombok.Getter;

/**
 * Thrown when a business rule is violated. Carries a message key resolved through i18n.
 *
 * @author Jean Pierre Condor Sandoval
 */
@Getter
public class BusinessRuleException extends RuntimeException {
    private final String messageKey;
    private final transient Object[] args;

    public BusinessRuleException(String messageKey, Object... args) {
        super(messageKey);
        this.messageKey = messageKey;
        this.args = args;
    }
}