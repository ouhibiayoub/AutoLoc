package tn.esprit.autoloc.config.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ExceptionHandlingAspect {

    private static final Logger log = LoggerFactory.getLogger(ExceptionHandlingAspect.class);

    @AfterThrowing(
            pointcut = "execution(public * tn.esprit.autoloc.service.impl..*(..))"
                    + " || execution(public * tn.esprit.autoloc.service.ContratSchedulerService.*(..))"
                    + " || execution(public * tn.esprit.autoloc.service.VehiculeSchedulerService.*(..))",
            throwing = "exception")
    public void logException(JoinPoint joinPoint, Throwable exception) {
        log.error("Exception dans {}.{} : {}",
                joinPoint.getSignature().getDeclaringTypeName(),
                joinPoint.getSignature().getName(),
                exception.getMessage(),
                exception);
    }
}
