package com.southerncoppercorp.platform.u202418405.shared.domain.exceptions;

import lombok.Getter;

/**
 * Thrown when a referenced resource does not exist.
 *
 * @author Jean Pierre Condor Sandoval
 */
@Getter
public class ResourceNotFoundException extends RuntimeException {
    private final String messageKey;
    private final transient Object[] args;

    public ResourceNotFoundException(String messageKey, Object... args) {
        super(messageKey);
        this.messageKey = messageKey;
        this.args = args;
    }
}