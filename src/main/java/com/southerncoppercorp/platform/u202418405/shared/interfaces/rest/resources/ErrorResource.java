package com.southerncoppercorp.platform.u202418405.shared.interfaces.rest.resources;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Error response body.
 *
 * @param status    HTTP status code
 * @param message   localized main message
 * @param details   localized detail messages
 * @param timestamp moment of the error
 * @author Jean Pierre Condor Sandoval
 */
public record ErrorResource(int status, String message, List<String> details, LocalDateTime timestamp) {
}