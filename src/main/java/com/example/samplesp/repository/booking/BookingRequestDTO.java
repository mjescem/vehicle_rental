package com.example.samplesp.repository.booking;

import java.time.LocalDate;

public record BookingRequestDTO(
        Long vehicleId,
        LocalDate startDate,
        LocalDate endDate
) {}