package com.re.bai02.repository;

import com.re.bai02.entity.Flight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface FlightRepository extends JpaRepository<Flight, Long> {
    Optional<Flight> findByFlightNumber(String flightNumber);

    // Tính toán khoảng cách giờ bay trực tiếp trong CSDL
    @Query(value = "SELECT TIMESTAMPDIFF(HOUR, NOW(), f.departure_time) FROM flight f WHERE f.id = :flightId", nativeQuery = true)
    Long calculateHoursToDeparture(@Param("flightId") Long flightId);
}
