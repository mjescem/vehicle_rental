package com.example.samplesp.controller;


import com.example.samplesp.repository.vehicle.VehicleRequestDTO;
import com.example.samplesp.repository.vehicle.VehicleResponseDTO;
import com.example.samplesp.service.vehicle.VehicleService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.mockito.ArgumentMatchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(VehicleController.class)
class VehicleControllerTest {

    @Autowired
    MockMvc mockMvc;
    @Autowired
    ObjectMapper objectMapper;

    @MockitoBean
    VehicleService vehicleService;

    private VehicleResponseDTO sampleResponse() {
        return new VehicleResponseDTO(1L, "SkyPod X1", "sky-pod", 4, 2147, true, null);
    }

    @Test
    @DisplayName("GET /api/vehicles → 200 with list")
    void listAll_returns200() throws Exception {
        when(vehicleService.findAll()).thenReturn(List.of(sampleResponse()));

        mockMvc.perform(get("/api/vehicles").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("SkyPod X1"));
    }

    @Test
    @DisplayName("GET /api/vehicles/1 → 200 with vehicle")
    void getById_returns200() throws Exception {
        when(vehicleService.findById(1L)).thenReturn(sampleResponse());

        mockMvc.perform(get("/api/vehicles/1").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.type").value("sky-pod"));
    }

    // NOTE: Regex path-variable constraints ({id:\d+}, {year:\d{4}}) and
    // Content-Type negotiation (415) are verified in integration tests
    // (DemoApplicationTests) where the full Spring context including
    // GlobalExceptionHandler is loaded.

    @Test
    @DisplayName("GET /api/vehicles/hover-bike/year/2147 → 200 (valid 4-digit year)")
    void getByTypeAndYear_validYear_returns200() throws Exception {
        when(vehicleService.findByTypeAndYear("hover-bike", 2147))
                .thenReturn(List.of(sampleResponse()));

        mockMvc.perform(get("/api/vehicles/hover-bike/year/2147"))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("POST /api/vehicles → 201 Created")
    void create_returns201() throws Exception {
        VehicleRequestDTO request = new VehicleRequestDTO("SkyPod X1", "sky-pod", 4, 2147, true);

        when(vehicleService.save(any())).thenReturn(sampleResponse());

        mockMvc.perform(post("/api/vehicles")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("SkyPod X1"));
    }

    @Test
    @DisplayName("DELETE /api/vehicles/1 → 204 No Content")
    void delete_returns204() throws Exception {
        mockMvc.perform(delete("/api/vehicles/1"))
                .andExpect(status().isNoContent());
    }
}

