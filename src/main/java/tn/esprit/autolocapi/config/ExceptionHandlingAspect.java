package tn.esprit.autolocapi.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

// Question 3 : Exception Handling Aspect
@Aspect
@Component
@Slf4j
public class ExceptionHandlingAspect {

    // @AfterThrowing : s'execute quand une methode du package service declenche une exception
    @AfterThrowing(pointcut = "execution(* tn.esprit.autolocapi.service.*.*(..))", throwing = "exception")
    public void gererException(JoinPoint joinPoint, Exception exception) {
        String methode = joinPoint.getSignature().getName();
        log.error("[EXCEPTION] Methode concernee : " + methode);
        log.error("[EXCEPTION] Type de l'exception : " + exception.getClass().getSimpleName());
        log.error("[EXCEPTION] Message d'erreur : " + exception.getMessage());
    }
}
