package tn.esprit.autoloc.config.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger log = LoggerFactory.getLogger(LoggingAspect.class);

    @Before("execution(public * tn.esprit.autoloc.service.impl..*(..))"
            + " || execution(public * tn.esprit.autoloc.service.ContratSchedulerService.*(..))"
            + " || execution(public * tn.esprit.autoloc.service.VehiculeSchedulerService.*(..))")
    public void logBefore(JoinPoint joinPoint) {
        log.info("Début d'exécution : {}", joinPoint.getSignature().toLongString());
    }

    @After("execution(public * tn.esprit.autoloc.service.impl..*(..))"
            + " || execution(public * tn.esprit.autoloc.service.ContratSchedulerService.*(..))"
            + " || execution(public * tn.esprit.autoloc.service.VehiculeSchedulerService.*(..))")
    public void logAfter(JoinPoint joinPoint) {
        log.info("Fin d'exécution : {}", joinPoint.getSignature().toLongString());
    }
}
