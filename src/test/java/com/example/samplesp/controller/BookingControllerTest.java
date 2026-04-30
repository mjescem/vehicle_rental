package com.example.samplesp.controller;


import com.example.samplesp.repository.booking.BookingRequestDTO;
import com.example.samplesp.repository.booking.BookingResponseDTO;
import com.example.samplesp.repository.booking.BookingStatus;
import com.example.samplesp.service.booking.BookingService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.mockito.ArgumentMatchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BookingController.class)
class BookingControllerTest {

    @Autowired
    MockMvc mockMvc;
    @Autowired
    ObjectMapper objectMapper;

    @MockitoBean
    BookingService bookingService;

    private BookingResponseDTO sampleResponse() {
        return new BookingResponseDTO(
                1L, 1L, 1L, LocalDate.of(2147, 6, 1), LocalDate.of(2147, 6, 5),
                600L, "ACTIVE", null);
    }

    @Test
    @DisplayName("GET /api/pilots/1/bookings → 200 with list")
    void listForPilot_returns200() throws Exception {
        when(bookingService.findByPilot(1L, null)).thenReturn(List.of(sampleResponse()));

        mockMvc.perform(get("/api/pilots/1/bookings").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].status").value("ACTIVE"))
                .andExpect(jsonPath("$[0].totalPrice").value(600));
    }

    @Test
    @DisplayName("GET /api/pilots/1/bookings?status=ACTIVE → 200 filtered list")
    void listForPilot_withStatusFilter_returns200() throws Exception {
        when(bookingService.findByPilot(1L, BookingStatus.valueOf("ACTIVE"))).thenReturn(List.of(sampleResponse()));

        mockMvc.perform(get("/api/pilots/1/bookings")
                        .param("status", "ACTIVE")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].status").value("ACTIVE"));
    }

    @Test
    @DisplayName("GET /api/pilots/1/bookings/1 → 200 (two @PathVariable bindings)")
    void getOne_returns200() throws Exception {
        when(bookingService.findByPilotAndBooking(1L, 1L)).thenReturn(sampleResponse());

        mockMvc.perform(get("/api/pilots/1/bookings/1").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    @DisplayName("POST /api/pilots/1/bookings → 201 Created with totalPrice")
    void create_returns201() throws Exception {
        BookingRequestDTO request = new BookingRequestDTO(1L, LocalDate.of(2147, 6, 1), LocalDate.of(2147, 6, 5));

        when(bookingService.create(eq(1L), any())).thenReturn(sampleResponse());

        mockMvc.perform(post("/api/pilots/1/bookings")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.totalPrice").value(600));
    }
}
