package com.example.samplesp.repository.booking;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByPilotId(Long pilotId);

    List<Booking> findByPilotIdAndStatus(Long pilotId, BookingStatus status);

    Optional<Booking> findByIdAndPilotId(Long id, Long pilotId);
}
