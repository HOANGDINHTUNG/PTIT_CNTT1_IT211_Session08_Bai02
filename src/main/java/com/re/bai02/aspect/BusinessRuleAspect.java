package com.re.bai02.aspect;

import com.re.bai02.entity.Ticket;
import com.re.bai02.repository.FlightRepository;
import com.re.bai02.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
@RequiredArgsConstructor
public class BusinessRuleAspect {

    private final TicketRepository ticketRepository;
    private final FlightRepository flightRepository;

    @Before("execution(* com.re.bai02.service.TicketService.cancelTicket(..)) && args(ticketId)")
    public void enforceCancellationRule(Long ticketId) {
        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));
        
        Long hoursRemaining = flightRepository.calculateHoursToDeparture(ticket.getFlightId());
        
        if (hoursRemaining != null && hoursRemaining < 24) {
            throw new RuntimeException("Cannot cancel ticket when departure is less than 24 hours away");
        }
    }
}
