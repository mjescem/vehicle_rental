package com.example.samplesp.service.booking;

import com.example.samplesp.config.pricing.PricingEngine;
import com.example.samplesp.exception.NotFoundException;
import com.example.samplesp.repository.booking.*;
import com.example.samplesp.repository.pilot.Pilot;
import com.example.samplesp.repository.pilot.PilotRepository;
import com.example.samplesp.repository.vehicle.Vehicle;
import com.example.samplesp.repository.vehicle.VehicleRepository;
import org.springframework.stereotype.Service;

import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class BookingService {
    private final BookingRepository bookingRepository;
    private final PilotRepository pilotRepository;
    private final VehicleRepository vehicleRepository;
    private final PricingEngine pricingEngine;

    public BookingService(BookingRepository bookingRepository,
                          PilotRepository pilotRepository,
                          VehicleRepository vehicleRepository, PricingEngine pricingEngine){
        this.bookingRepository = bookingRepository;
        this.pilotRepository = pilotRepository;
        this.vehicleRepository = vehicleRepository;
        this.pricingEngine = pricingEngine;
    }

    public List<Booking> findByPilot(Long pilotId, BookingStatus status) {
        if (status != null) {
            return bookingRepository.findByPilotIdAndStatus(pilotId, status);
        }
        return bookingRepository.findByPilotId(pilotId);
    }

    public Booking findByPilotAndBooking(long pilotId, long bookingId) {
        return bookingRepository.findByIdAndPilotId(bookingId, pilotId).orElseThrow(()-> new NotFoundException("Booking not found."));
    }

    public Booking create(long pilotId, BookingRequestDTO requestDTO){

        Pilot pilot = pilotRepository.findById(pilotId).orElseThrow(() -> new NotFoundException(("Pilot not found")));

        Vehicle vehicle = vehicleRepository.findById(requestDTO.getVehicleId()).orElseThrow(() -> new NotFoundException("Vehicle not found."));

        int days  = (int) ChronoUnit.DAYS.between(requestDTO.getStartDate(), requestDTO.getEndDate());
        long price = pricingEngine.calculatePrice(vehicle.getType(), days);

        Booking booking = new Booking();
        booking.setPilot(pilot);
        booking.setVehicle(vehicle);
        booking.setStartDate(requestDTO.getStartDate());
        booking.setEndDate(requestDTO.getEndDate());
        booking.setTotalPrice(price);

        return  bookingRepository.save(booking);
    }
}
