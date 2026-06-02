package com.re.bai02.aspect;

import com.re.bai02.entity.ErrorLog;
import com.re.bai02.repository.ErrorLogRepository;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
@RequiredArgsConstructor
public class FailureLoggingAspect {

    private final ErrorLogRepository errorLogRepository;

    @AfterThrowing(pointcut = "execution(* com.re.bai02.service.*.*(..))", throwing = "ex")
    public void logFailure(JoinPoint joinPoint, Exception ex) {
        ErrorLog errorLog = ErrorLog.builder()
                .timestamp(LocalDateTime.now())
                .methodName(joinPoint.getSignature().toShortString())
                .exceptionMessage(ex.getMessage())
                .build();
        errorLogRepository.save(errorLog);
    }
}
