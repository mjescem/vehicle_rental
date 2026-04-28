package com.example.samplesp.repository.maintenancelog;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class MaintenanceRequestDTO {
    private LocalDate serviceDate;
    private String description;
    private String technician;
}
