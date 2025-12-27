package com.examly.springapp.aop;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {
    
    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);
    
    @Before("execution(* com.examly.springapp.controller.*.*(..))")
    public void logControllerMethodBefore() {
        logger.info("Controller method executed");
    }
        @After("execution(* com.examly.springapp.controller.*.*(..))")
    public void logControllerMethodAfter() {
        logger.info("Controller method executed");
    }
} 