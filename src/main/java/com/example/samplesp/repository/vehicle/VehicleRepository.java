package com.example.samplesp.repository.vehicle;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    List<Vehicle> findByTypeAndManufactureYear(String type, int manufactureYear);
}
