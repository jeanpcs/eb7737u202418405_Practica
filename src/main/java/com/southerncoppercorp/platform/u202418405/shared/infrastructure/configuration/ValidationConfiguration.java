package com.southerncoppercorp.platform.u202418405.shared.infrastructure.configuration;

import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Configuration;
import org.springframework.validation.Validator;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Makes Bean Validation messages resolve through the application's MessageSource.
 *
 * @author Jean Pierre Condor Sandoval
 */
@Configuration
@RequiredArgsConstructor
public class ValidationConfiguration implements WebMvcConfigurer {

    private final MessageSource messageSource;

    @Override
    public Validator getValidator() {
        LocalValidatorFactoryBean factory = new LocalValidatorFactoryBean();
        factory.setValidationMessageSource(messageSource);
        return factory;
    }
}