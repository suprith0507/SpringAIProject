package com.spring.LearnSpringAI.aspects;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
@Slf4j
public class CustomAspect {

    @Pointcut("execution(* com.spring.LearnSpringAI.services.*.*(..))")
    public void AllServiceMethods() {

    }
    //@Before("execution( *  com.spring.LearnSpringAI.services.WeatherTools.*(..))")
    //@Before("within(com.spring.LearnSpringAI.services.WeatherTools)")
    //@Before("@annotation(org.springframework.ai.tool.annotation.Tool)")
    @Before("AllServiceMethods()")
    public void before( JoinPoint joinPoint) {

        log.info("before method {} ", joinPoint.getSignature());

    }

    @After("AllServiceMethods()")
    public void afterMethodInterceptor( JoinPoint joinPoint) {

        log.info("after service method {} ", joinPoint.getSignature());

    }

    @AfterReturning(value = "AllServiceMethods()",returning = "responseObject")
    public void afterReturningMethodInterceptor( JoinPoint joinPoint,Object responseObject) {

        log.info("after service method {} ", joinPoint.getSignature());
        log.info(responseObject.toString());

    }
    @AfterThrowing(value = "AllServiceMethods()",throwing = "exp")
    public void afterExceptionMethodInterceptor( JoinPoint joinPoint,Throwable   exp) {

        log.info("after service method {} ", joinPoint.getSignature());
        log.info(exp.getLocalizedMessage());

    }
    @Around(value = "AllServiceMethods()")
    public Object afterExceptionMethodInterceptor(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {

        long starttime = System.currentTimeMillis();
        var response = proceedingJoinPoint.proceed();
        long endtime = System.currentTimeMillis();

        System.out.println(endtime-starttime);
        return response;

    }


}
