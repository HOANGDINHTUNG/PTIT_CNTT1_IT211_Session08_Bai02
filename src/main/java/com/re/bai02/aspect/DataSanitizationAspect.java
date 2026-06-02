package com.re.bai02.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class DataSanitizationAspect {

    @Around("execution(* com.re.bai02.service.TicketService.bookTicket(..))")
    public Object sanitizePassengerName(ProceedingJoinPoint joinPoint) throws Throwable {
        Object[] args = joinPoint.getArgs();

        for (int i = 0; i < args.length; i++) {
            if (args[i] instanceof String paramName) {
                // Giả định tham số có nội dung dài hơn một chút hoặc chứa tên là passengerName
                // Chúng ta sẽ kiểm tra xem tham số thứ 2 là passengerName theo signature: bookTicket(String flightNumber, String passengerName)
                if (i == 1) { // passengerName ở vị trí index 1
                    args[i] = paramName.trim().toUpperCase();
                }
            }
        }

        return joinPoint.proceed(args);
    }
}
