package com.example.samplesp.repository.vehicle;

public record VehicleResponseDTO(Long id,
                                 String name,
                                 String type,
                                 int capacity,
                                 int manufactureYear,
                                 boolean available,
                                 String message) {
}
