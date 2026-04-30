package com.example.samplesp.repository.maintenancelog;

import java.time.LocalDate;

public record MaintenanceRequestDTO(
        LocalDate serviceDate,
        String description,
        String technician
) {}
