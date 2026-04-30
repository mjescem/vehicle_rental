package com.example.samplesp.controller;

import com.example.samplesp.repository.booking.Booking;
import com.example.samplesp.repository.booking.BookingRequestDTO;
import com.example.samplesp.repository.booking.BookingResponseDTO;
import com.example.samplesp.repository.booking.BookingStatus;
import com.example.samplesp.service.booking.BookingService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pilots/{pilotId}/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService){
        this.bookingService = bookingService;
    }

    @GetMapping(produces = "application/json")
    public List<BookingResponseDTO> listForPilot(
            @PathVariable long pilotId,
            @RequestParam(required = false) BookingStatus status) {

        return bookingService.findByPilot(pilotId, status);
    }

    @GetMapping(value = "/{bookingId:\\d+}", produces = "application/json")
    public BookingResponseDTO getOne(@PathVariable long pilotId,
                                  @PathVariable long bookingId) {
        return bookingService.findByPilotAndBooking(pilotId, bookingId);
    }

    @PostMapping(consumes = "application/json", produces = "application/json")
    @ResponseStatus(HttpStatus.CREATED)
    public BookingResponseDTO create(@PathVariable long pilotId, @RequestBody BookingRequestDTO request) {
        return bookingService.create(pilotId, request);
    }
}
