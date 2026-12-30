package tn.esprit.autoloc.config.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.reflect.MethodSignature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Map;
import java.util.Optional;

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

    @AfterReturning(
            pointcut = "execution(public * tn.esprit.autoloc.service.impl..*(..))",
            returning = "result")
    public void logAfterReturning(JoinPoint joinPoint, Object result) {
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        String className = signature.getDeclaringType().getSimpleName();
        String methodName = signature.getName();
        String resultSummary = signature.getReturnType() == void.class
                ? "aucune valeur (void)"
                : summarizeResult(result);

        log.info("Méthode {}.{} exécutée avec succès. Résultat retourné : {}",
                className, methodName, resultSummary);
    }

    private String summarizeResult(Object result) {
        if (result == null) {
            return "null";
        }
        if (result instanceof Collection<?> collection) {
            return result.getClass().getSimpleName() + " ("
                    + collection.size() + " élément(s))";
        }
        if (result instanceof Map<?, ?> map) {
            return result.getClass().getSimpleName() + " ("
                    + map.size() + " entrée(s))";
        }
        if (result.getClass().isArray()) {
            return result.getClass().getComponentType().getSimpleName() + "[] ("
                    + Array.getLength(result) + " élément(s))";
        }
        if (result instanceof Optional<?> optional) {
            return optional.isPresent() ? "Optional (valeur présente)" : "Optional.empty";
        }
        if (result instanceof CharSequence text) {
            return "texte (" + text.length() + " caractère(s), contenu masqué)";
        }
        if (result instanceof Boolean || result instanceof Enum<?>) {
            return result.toString();
        }
        return result.getClass().getSimpleName() + " (détails masqués)";
    }
}
