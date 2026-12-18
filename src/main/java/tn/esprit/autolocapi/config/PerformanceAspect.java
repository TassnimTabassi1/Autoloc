package tn.esprit.autolocapi.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

// Question 2 : Performance Aspect
@Aspect
@Component
@Slf4j
public class PerformanceAspect {

    // @Around : entoure l'execution de chaque methode du package service
    @Around("execution(* tn.esprit.autolocapi.service.*.*(..))")
    public Object mesurerTemps(ProceedingJoinPoint joinPoint) throws Throwable {
        long debut = System.currentTimeMillis();

        Object resultat = joinPoint.proceed(); // execution de la methode interceptee

        long duree = System.currentTimeMillis() - debut;
        String methode = joinPoint.getSignature().getName();
        log.info("[PERFORMANCE] " + methode + " executee en " + duree + " ms");

        // signaler les methodes lentes (plus de 1000 ms)
        if (duree > 1000) {
            log.warn("[PERFORMANCE] ATTENTION : la methode " + methode + " est lente (" + duree + " ms > 1000 ms)");
        }

        return resultat; // retourner le resultat de la methode
    }
}
