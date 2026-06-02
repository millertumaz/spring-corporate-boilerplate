package com.corporate.boilerplate.exception;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.context.annotation.Import;

@AutoConfiguration
@ConditionalOnWebApplication
@Import(GlobalExceptionHandler.class)
public class ExceptionHandlerAutoConfiguration {
}
