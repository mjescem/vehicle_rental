package com.example.samplesp.integration;

import com.example.samplesp.SampleSpApplicationIntegrationTests;
import com.example.samplesp.repository.booking.BookingRequestDTO;
import com.example.samplesp.repository.booking.BookingResponseDTO;
import com.example.samplesp.repository.pilot.PilotRequestDTO;
import com.example.samplesp.repository.vehicle.VehicleRequestDTO;
import com.example.samplesp.service.booking.BookingService;
import com.example.samplesp.service.pilot.PilotService;
import com.example.samplesp.service.vehicle.VehicleService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class BookingIntegrationTest extends SampleSpApplicationIntegrationTests {

    @Autowired private BookingService bookingService;
    @Autowired private PilotService   pilotService;
    @Autowired private VehicleService vehicleService;
//    @Autowired private FleetMetrics   fleetMetrics;

    @Test
    @DisplayName("Should execute a full booking flow: register pilot, create vehicle, and book")
    void fullBookingIntegrationFlow() {
        // 1. Register a Pilot
        PilotRequestDTO pilotReq = new PilotRequestDTO("Jana Reyes", "PH-2147-AG");
        long pilotId = pilotService.save(pilotReq).id();

        // 2. Create a Vehicle
        VehicleRequestDTO vehicleReq = new VehicleRequestDTO(
                "SkyPod Integration", "sky-pod", 2, 2147, true);
        long vehicleId = vehicleService.save(vehicleReq).id();

        // 3. Create a Booking (3 days)
        BookingRequestDTO bookingReq = new BookingRequestDTO(
                vehicleId, LocalDate.of(2147, 10, 1), LocalDate.of(2147, 10, 4));

        // Get metrics before
//        long initialRevenue = fleetMetrics.getTotalRevenue();

        // 4. Act: Create booking
        BookingResponseDTO booking = bookingService.create(pilotId, bookingReq);

        // 5. Assert:
        assertThat(booking.totalPrice()).isEqualTo(300L);
        assertThat(booking.pilotId()).isEqualTo(pilotId);
        assertThat(booking.vehicleId()).isEqualTo(vehicleId);
        assertThat(booking.status()).isEqualTo("ACTIVE");

        // Verification of Metrics
//        assertThat(fleetMetrics.getTotalRevenue()).isEqualTo(initialRevenue + 300L);

        // Verification of Database
        List<BookingResponseDTO> pilotBookings = bookingService.findByPilot(pilotId, null);
        assertThat(pilotBookings).hasSize(1);
        assertThat(pilotBookings.get(0).id()).isEqualTo(booking.id());
    }
}