package com.example.samplesp.controller;

import com.example.samplesp.repository.maintenancelog.MaintenanceLog;
import com.example.samplesp.repository.maintenancelog.MaintenanceRequestDTO;
import com.example.samplesp.repository.maintenancelog.MaintenanceResponseDTO;
import com.example.samplesp.service.maintenancelog.MaintenanceLogService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles/{vehicleId}/maintenance")
public class MaintenanceLogController {

    private final MaintenanceLogService service;

    public MaintenanceLogController(MaintenanceLogService service){
        this.service = service;
    }

    @GetMapping
    public List<MaintenanceResponseDTO> listForVehicle(@PathVariable long vehicleId) {
        return service.findByVehicle(vehicleId);
    }

    @PostMapping
    public MaintenanceResponseDTO addLog(@PathVariable long vehicleId, @RequestBody MaintenanceRequestDTO request) {
        return service.addLog(vehicleId, request);
    }
}
