package com.example.ex1.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    @Before("execution(* com.example.bookaop.controller.*.*(..))")
    public void logBeforeControllerMethod(JoinPoint joinPoint) {
        System.out.println("===== @Before Controller =====");
        System.out.println("Method được gọi: " + joinPoint.getSignature().getName());
        System.out.println("Tham số đầu vào: " + Arrays.toString(joinPoint.getArgs()));
    }

    @AfterReturning(
            pointcut = "execution(* com.example.bookaop.service.*.*(..))",
            returning = "result"
    )
    public void logAfterServiceMethod(JoinPoint joinPoint, Object result) {
        System.out.println("===== @AfterReturning Service =====");
        System.out.println("Method: " + joinPoint.getSignature().getName());
        System.out.println("Kết quả trả về: " + result);
    }

    @Around("execution(* com.example.bookaop.controller.*.*(..))")
    public Object logExecutionTime(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();

        Object result = proceedingJoinPoint.proceed();

        long endTime = System.currentTimeMillis();

        System.out.println("===== @Around Controller =====");
        System.out.println("Method: " + proceedingJoinPoint.getSignature().getName());
        System.out.println("Thời gian thực thi: " + (endTime - startTime) + " ms");

        return result;
    }
}