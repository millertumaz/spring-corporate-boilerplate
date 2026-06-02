package com.corporate.boilerplate.logging;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Aspecto de logging estruturado para camada de controllers REST.
 * Registra entrada, saída e tempo de execução de cada endpoint.
 * Implementação em andamento — Etapa 4 do cronograma (Jun/2026).
 */
@Aspect
public class LoggingAspect {

    @Around("within(@org.springframework.web.bind.annotation.RestController *)")
    public Object logRestControllerExecution(ProceedingJoinPoint joinPoint) throws Throwable {
        Logger log = LoggerFactory.getLogger(joinPoint.getTarget().getClass());
        String method = joinPoint.getSignature().toShortString();
        long start = System.currentTimeMillis();

        log.info("[REQUEST] {}", method);
        try {
            Object result = joinPoint.proceed();
            log.info("[RESPONSE] {} concluído em {}ms", method, System.currentTimeMillis() - start);
            return result;
        } catch (Exception ex) {
            log.error("[ERROR] {} lançou {}: {}", method, ex.getClass().getSimpleName(), ex.getMessage());
            throw ex;
        }
    }
}
