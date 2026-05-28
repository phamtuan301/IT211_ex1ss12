package com.example.ex1ss12.aspect;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {


    @Before("execution(* com.example.ex1ss12.controller.*.*(..))")
    public void logBeforeController(JoinPoint joinPoint) {

        String methodName = joinPoint.getSignature().getName();

        Object[] args = joinPoint.getArgs();

        System.out.println("========== BEFORE ==========");
        System.out.println("Method called: " + methodName);
        System.out.println("Arguments: " + Arrays.toString(args));
    }


    @AfterReturning(
            pointcut = "execution(* com.example.ex1ss12.service.*.*(..))",
            returning = "result"
    )
    public void logAfterReturningService(
            JoinPoint joinPoint,
            Object result
    ) {

        String methodName = joinPoint.getSignature().getName();

        System.out.println("======= AFTER RETURNING =======");
        System.out.println("Method: " + methodName);
        System.out.println("Return value: " + result);
    }

    @Around("execution(* com.example.ex1ss12.controller.*.*(..))")
    public Object measureExecutionTime(
            ProceedingJoinPoint joinPoint
    ) throws Throwable {

        long start = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long end = System.currentTimeMillis();

        System.out.println("========== AROUND ==========");
        System.out.println(
                joinPoint.getSignature().getName()
                        + " executed in "
                        + (end - start)
                        + " ms"
        );

        return result;
    }
}
