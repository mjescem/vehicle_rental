package com.example.samplesp.controller;

import com.example.samplesp.repository.maintenancelog.MaintenanceRequestDTO;
import com.example.samplesp.repository.maintenancelog.MaintenanceResponseDTO;
import com.example.samplesp.service.maintenancelog.MaintenanceLogService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles/{vehicleId}/maintenance")
public class MaintenanceLogController {

    private final MaintenanceLogService service;

    public MaintenanceLogController(MaintenanceLogService service){
        this.service = service;
    }

    @GetMapping(produces = "application/json")
    public List<MaintenanceResponseDTO> listForVehicle(@PathVariable long vehicleId) {
        return service.findByVehicle(vehicleId);
    }

    @PostMapping(consumes = "application/json", produces = "application/json")
    @ResponseStatus(HttpStatus.CREATED)
    public MaintenanceResponseDTO addLog(@PathVariable long vehicleId, @RequestBody MaintenanceRequestDTO request) {
        return service.addLog(vehicleId, request);
    }
}
