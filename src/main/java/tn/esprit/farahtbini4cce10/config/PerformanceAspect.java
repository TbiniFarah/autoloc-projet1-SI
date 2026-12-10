package tn.esprit.farahtbini4cce10.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class PerformanceAspect {

    @Around("execution(* tn.esprit.farahtbini4cce10.service..*.*(..))")
    public Object measureExecutionTime(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        String methodName = proceedingJoinPoint.getSignature().getName();
        String className = proceedingJoinPoint.getTarget().getClass().getSimpleName();
        
        // Démarrer le chronomètre
        long start = System.currentTimeMillis();
        
        // Exécuter la méthode
        Object result = proceedingJoinPoint.proceed();
        
        // Arrêter le chronomètre
        long executionTime = System.currentTimeMillis() - start;
        
        // Logger le temps d'exécution
        if (executionTime > 1000) {
            log.warn("[AOP-PERF] ⚠️ {}.{}() exécutée en {} ms (> 1000 ms)", 
                    className, methodName, executionTime);
        } else {
            log.info("[AOP-PERF] {}.{}() exécutée en {} ms", 
                    className, methodName, executionTime);
        }
        
        return result;
    }
}
