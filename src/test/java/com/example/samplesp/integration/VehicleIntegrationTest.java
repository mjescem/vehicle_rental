package com.example.samplesp.integration;

import com.example.samplesp.SampleSpApplicationIntegrationTests;
import com.example.samplesp.repository.vehicle.VehicleRequestDTO;
import com.example.samplesp.repository.vehicle.VehicleResponseDTO;
import com.example.samplesp.service.vehicle.VehicleService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class VehicleIntegrationTest extends SampleSpApplicationIntegrationTests {

    @Autowired
    private VehicleService vehicleService;

    @Test
    @DisplayName("Should persist and retrieve a vehicle from the real H2 database")
    void createAndFindVehicleIntegration() {
        // 1. Prepare request
        VehicleRequestDTO request = new VehicleRequestDTO(
                "Integrator-X", "hover-bike", 2, 2024, true);

        // 2. Act: Save via service
        VehicleResponseDTO saved = vehicleService.save(request);
        assertThat(saved.id()).isNotNull();

        // 3. Assert: Retrieve and verify
        VehicleResponseDTO found = vehicleService.findById(saved.id());
        assertThat(found.name()).isEqualTo("Integrator-X");

        List<VehicleResponseDTO> all = vehicleService.findAll();
        assertThat(all).extracting(VehicleResponseDTO::name).contains("Integrator-X");
    }

    @Test
    @DisplayName("Database should be empty at the start of each test due to @Transactional")
    void verifyIsolation() {
        List<VehicleResponseDTO> all = vehicleService.findAll();
        assertThat(all).isEmpty();
    }
}
