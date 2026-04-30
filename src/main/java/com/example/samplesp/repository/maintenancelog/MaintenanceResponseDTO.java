package com.example.samplesp.repository.maintenancelog;

import java.time.LocalDate;

public record MaintenanceResponseDTO(
        Long id,
        Long vehicleId,
        LocalDate serviceDate,
        String description,
        String technician
) {}
