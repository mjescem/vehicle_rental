package com.example.samplesp.repository.vehicle;

public record VehicleRequestDTO( String name,
                                 String type,
                                 int capacity,
                                 int manufactureYear,
                                 boolean available) {
}
