package com.southerncoppercorp.platform.u202418405.shared.interfaces.rest;

import com.southerncoppercorp.platform.u202418405.shared.domain.exceptions.BusinessRuleException;
import com.southerncoppercorp.platform.u202418405.shared.domain.exceptions.ResourceNotFoundException;
import com.southerncoppercorp.platform.u202418405.shared.interfaces.rest.resources.ErrorResource;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Global exception handler producing localized (EN / ES) error responses.
 *
 * @author Jean Pierre Condor Sandoval
 */
@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler {

    private final MessageSource messageSource;

    private String msg(String key, Object... args) {
        return messageSource.getMessage(key, args, LocaleContextHolder.getLocale());
    }

    @ExceptionHandler(BusinessRuleException.class)
    public ResponseEntity<ErrorResource> handleBusinessRule(BusinessRuleException ex) {
        return build(HttpStatus.BAD_REQUEST, msg(ex.getMessageKey(), ex.getArgs()), List.of());
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResource> handleNotFound(ResourceNotFoundException ex) {
        return build(HttpStatus.NOT_FOUND, msg(ex.getMessageKey(), ex.getArgs()), List.of());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResource> handleValidation(MethodArgumentNotValidException ex) {
        List<String> details = ex.getBindingResult().getFieldErrors().stream()
                .map(e -> e.getField() + ": " + e.getDefaultMessage())
                .toList();
        return build(HttpStatus.BAD_REQUEST, msg("error.validation"), details);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResource> handleUnreadable(HttpMessageNotReadableException ex) {
        return build(HttpStatus.BAD_REQUEST, msg("error.request.unreadable"), List.of());
    }

    private ResponseEntity<ErrorResource> build(HttpStatus status, String message, List<String> details) {
        return ResponseEntity.status(status)
                .body(new ErrorResource(status.value(), message, details, LocalDateTime.now()));
    }
}