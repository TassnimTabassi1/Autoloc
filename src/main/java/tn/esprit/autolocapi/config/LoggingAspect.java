package tn.esprit.autolocapi.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.Arrays;

// Question 1 : Logging Aspect
@Aspect
@Component
@Slf4j
public class LoggingAspect {

    // @Before : s'execute AVANT chaque methode de la couche service
    @Before("execution(* tn.esprit.autolocapi.service.*.*(..))")
    public void logAvant(JoinPoint joinPoint) {
        String methode = joinPoint.getSignature().getName();
        String parametres = Arrays.toString(joinPoint.getArgs());
        log.info("[LOGGING] Debut de la methode : " + methode + " | Parametres : " + parametres);
    }

    // @After : s'execute APRES chaque methode de la couche service
    @After("execution(* tn.esprit.autolocapi.service.*.*(..))")
    public void logApres(JoinPoint joinPoint) {
        String methode = joinPoint.getSignature().getName();
        log.info("[LOGGING] Fin de la methode : " + methode);
    }
}
