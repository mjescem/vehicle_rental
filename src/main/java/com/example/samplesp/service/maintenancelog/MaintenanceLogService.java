package com.example.samplesp.service.maintenancelog;

import com.example.samplesp.exception.NotFoundException;
import com.example.samplesp.repository.maintenancelog.MaintenanceLog;
import com.example.samplesp.repository.maintenancelog.MaintenanceLogRepository;
import com.example.samplesp.repository.maintenancelog.MaintenanceRequestDTO;
import com.example.samplesp.repository.vehicle.Vehicle;
import com.example.samplesp.repository.vehicle.VehicleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MaintenanceLogService {
    private final MaintenanceLogRepository maintenanceLogRepository;
    private final VehicleRepository vehicleRepository;

    public MaintenanceLogService(MaintenanceLogRepository maintenanceLogRepository, VehicleRepository vehicleRepository){
        this.maintenanceLogRepository = maintenanceLogRepository;
        this.vehicleRepository = vehicleRepository;
    }

    public List<MaintenanceLog> findByVehicle(long vehicleId){

        vehicleRepository.findById(vehicleId).orElseThrow(()-> new NotFoundException(("Vehicle not found.")));

        return maintenanceLogRepository.findByVehicleIdOrderByServiceDateDesc(vehicleId);
    }

    public MaintenanceLog addLog(long vehicleId, MaintenanceRequestDTO request) {

        Vehicle vehicle = vehicleRepository.findById(vehicleId).orElseThrow(()-> new NotFoundException(("Vehicle not found.")));

        MaintenanceLog log = new MaintenanceLog();
        log.setVehicle(vehicle);
        log.setServiceDate(request.getServiceDate());
        log.setDescription(request.getDescription());
        log.setTechnician(request.getTechnician());

        return maintenanceLogRepository.save(log);
    }
}
