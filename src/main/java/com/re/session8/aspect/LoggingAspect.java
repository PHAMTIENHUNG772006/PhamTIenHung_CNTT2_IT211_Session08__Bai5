package com.re.session8.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(1)
public class LoggingAspect {

    @Before(
            "execution(* com.re.session8.service.*.*(..))"
    )
    public void logOrder(
            JoinPoint joinPoint
    ) {

        System.out.println(
                "[LOG] Request tới service: "
                        + joinPoint.getSignature()
                        .getName()
        );
    }
}