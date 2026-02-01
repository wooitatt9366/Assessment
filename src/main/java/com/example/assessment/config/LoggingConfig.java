/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.assessment.config;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Enumeration;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import jakarta.servlet.http.HttpServletRequest;


/**
 *
 * @author ASUS
 */
@Aspect
@Component
public class LoggingConfig {

private final Logger logger = LoggerFactory.getLogger(this.getClass());
    private final ObjectMapper objectMapper = new ObjectMapper();
    
    @Pointcut("within(@org.springframework.web.bind.annotation.RestController *)")
    public void controllerPointcut() {
        // Pointcut for all controllers
    }
    
    @Before("controllerPointcut()")
    public void logRequest(JoinPoint joinPoint) {
        try {
            HttpServletRequest request = 
                ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes())
                .getRequest();
            
            logger.info("========================== REQUEST START ==========================");
            logger.info("API Endpoint : {} {}", request.getMethod(), request.getRequestURI());
            logger.info("Client IP    : {}", request.getRemoteAddr());
            logger.info("Method       : {}", joinPoint.getSignature().getName());
            
            if (joinPoint.getArgs().length > 0) {
                logger.info("Request Body : {}", 
                    objectMapper.writeValueAsString(joinPoint.getArgs()[0]));
            }
            logger.info("=========================== REQUEST END ===========================");
        } catch (Exception e) {
            logger.error("Error logging request: {}", e.getMessage());
        }
    }
    
    @AfterReturning(pointcut = "controllerPointcut()", returning = "result")
    public void logResponse(JoinPoint joinPoint, Object result) {
        try {
            logger.info("========================== RESPONSE START =========================");
            logger.info("Method       : {}", joinPoint.getSignature().getName());
            logger.info("Response     : {}", objectMapper.writeValueAsString(result));
            logger.info("=========================== RESPONSE END ==========================");
        } catch (Exception e) {
            logger.error("Error logging response: {}", e.getMessage());
        }
    }
}
