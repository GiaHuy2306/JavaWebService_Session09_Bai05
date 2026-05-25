package com.ex05.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Slf4j
@Aspect
@Component
public class SystemFailureMonitorAspect {

    @AfterThrowing(
            pointcut = "execution(* com.ex05.service.OrderService.*(..))",
            throwing = "e")
    public void logSystemFailure(Exception e) {
        try{
            String requestId = UUID.randomUUID().toString();
            MDC.put("requestId", requestId);

            log.error("Hệ thống lỗi: {}", e.getMessage(), e);
        }finally {
            MDC.clear();
        }
    }
}
