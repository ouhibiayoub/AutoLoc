package tn.esprit.autoloc.config.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class PerformanceAspect {

    private static final Logger log = LoggerFactory.getLogger(PerformanceAspect.class);

    @Around("execution(public * tn.esprit.autoloc.service.impl..*(..))"
            + " || execution(public * tn.esprit.autoloc.service.ContratSchedulerService.*(..))"
            + " || execution(public * tn.esprit.autoloc.service.VehiculeSchedulerService.*(..))")
    public Object measureExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.nanoTime();

        try {
            return joinPoint.proceed();
        } finally {
            double elapsedMillis = (System.nanoTime() - start) / 1_000_000.0;
            String method = joinPoint.getSignature().toLongString();

            log.info("Durée d'exécution de {} : {} ms", method, elapsedMillis);
            if (elapsedMillis > 1000.0) {
                log.warn("La méthode {} a dépassé le seuil de 1000 ms ({} ms)",
                        method, elapsedMillis);
            }
        }
    }
}
