package com.example.samplesp.service.booking;

import com.example.samplesp.config.pricing.PricingEngine;
import com.example.samplesp.exception.NotFoundException;
import com.example.samplesp.repository.booking.*;
import com.example.samplesp.repository.pilot.Pilot;
import com.example.samplesp.repository.pilot.PilotRepository;
import com.example.samplesp.repository.vehicle.Vehicle;
import com.example.samplesp.repository.vehicle.VehicleRepository;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Locale;

@Service
public class BookingService {
    private final BookingRepository bookingRepository;
    private final PilotRepository pilotRepository;
    private final VehicleRepository vehicleRepository;
    private final PricingEngine pricingEngine;
    private final MessageSource messageSource;

    public BookingService(BookingRepository bookingRepository,
                          PilotRepository pilotRepository,
                          VehicleRepository vehicleRepository,
                          PricingEngine pricingEngine,
                          MessageSource messageSource){
        this.bookingRepository = bookingRepository;
        this.pilotRepository = pilotRepository;
        this.vehicleRepository = vehicleRepository;
        this.pricingEngine = pricingEngine;
        this.messageSource = messageSource;
    }

    public List<BookingResponseDTO> findByPilot(Long pilotId, BookingStatus status) {
        if (status != null) {
            return bookingRepository.findByPilotIdAndStatus(pilotId, status).stream().map(b -> toResponse(b, null)).toList();
        }
        return bookingRepository.findByPilotId(pilotId).stream().map(b -> toResponse(b, null)).toList();
    }

    public BookingResponseDTO findByPilotAndBooking(long pilotId, long bookingId) {
        return toResponse(bookingRepository.findByIdAndPilotId(bookingId, pilotId).orElseThrow(()-> new NotFoundException(
                messageSource.getMessage("booking.not_found", new Object[]{bookingId}, LocaleContextHolder.getLocale())
        )), null);
    }

    public BookingResponseDTO create(long pilotId, BookingRequestDTO requestDTO){

        Pilot pilot = pilotRepository.findById(pilotId).orElseThrow(() -> new NotFoundException(
                messageSource.getMessage("pilot.not_found", new Object[]{pilotId}, LocaleContextHolder.getLocale())
        ));

        Vehicle vehicle = vehicleRepository.findById(requestDTO.vehicleId()).orElseThrow(() -> new NotFoundException(
                messageSource.getMessage("vehicle.not_found", new Object[]{requestDTO.vehicleId()}, LocaleContextHolder.getLocale())
        ));

        int days  = (int) ChronoUnit.DAYS.between(requestDTO.startDate(), requestDTO.endDate());
        long price = pricingEngine.calculatePrice(vehicle.getType(), days);

        Booking booking = new Booking();
        booking.setPilot(pilot);
        booking.setVehicle(vehicle);
        booking.setStartDate(requestDTO.startDate());
        booking.setEndDate(requestDTO.endDate());
        booking.setTotalPrice(price);

        Booking savedBooking =  bookingRepository.save(booking);

        String msg = messageSource.getMessage("booking.created", new Object[]{pilot.getName()}, LocaleContextHolder.getLocale());

        return toResponse(savedBooking, msg);
    }

    private BookingResponseDTO toResponse(Booking b, String message) {
        return new BookingResponseDTO(
                b.getId(),
                b.getPilot().getId(),
                b.getVehicle().getId(),
                b.getStartDate(),
                b.getEndDate(),
                b.getTotalPrice(),
                b.getStatus().name(),
                message
        );
    }
}


