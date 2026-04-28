package com.example.samplesp.repository.booking;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class BookingRequestDTO {
    private Long vehicleId;
    private LocalDate startDate;
    private LocalDate endDate;
}
