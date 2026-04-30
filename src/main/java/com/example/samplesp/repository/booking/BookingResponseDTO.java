package com.example.samplesp.repository.booking;

import java.time.LocalDate;

public record BookingResponseDTO(
        Long id,
        Long pilotId,
        Long vehicleId,
        LocalDate startDate,
        LocalDate endDate,
        long totalPrice,
        String status,
        String message
) {}
