package com.example.todos.logging;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class CustomLoggingAspect {

    @Before("@annotation(com.example.todos.logging.CustomLogging)")
    public void logMethodCall(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().toShortString();
        Object[] args = joinPoint.getArgs();
        System.out.println("[CustomLogging] call: " + methodName +
                " args=" + Arrays.toString(args));
    }
}