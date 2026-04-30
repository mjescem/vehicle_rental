package com.example.samplesp.service.maintenancelog;

import com.example.samplesp.exception.NotFoundException;
import com.example.samplesp.repository.booking.BookingResponseDTO;
import com.example.samplesp.repository.maintenancelog.MaintenanceLog;
import com.example.samplesp.repository.maintenancelog.MaintenanceLogRepository;
import com.example.samplesp.repository.maintenancelog.MaintenanceRequestDTO;
import com.example.samplesp.repository.maintenancelog.MaintenanceResponseDTO;
import com.example.samplesp.repository.vehicle.Vehicle;
import com.example.samplesp.repository.vehicle.VehicleRepository;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;

@Service
public class MaintenanceLogService {
    private final MaintenanceLogRepository maintenanceLogRepository;
    private final VehicleRepository vehicleRepository;
    private final MessageSource messageSource;

    public MaintenanceLogService(MaintenanceLogRepository maintenanceLogRepository, VehicleRepository vehicleRepository, MessageSource messageSource){
        this.maintenanceLogRepository = maintenanceLogRepository;
        this.vehicleRepository = vehicleRepository;
        this.messageSource = messageSource;
    }

    public List<MaintenanceResponseDTO> findByVehicle(long vehicleId){

        vehicleRepository.findById(vehicleId).orElseThrow(()-> new NotFoundException(("Vehicle not found.")));

        return maintenanceLogRepository.findByVehicleIdOrderByServiceDateDesc(vehicleId).stream()
                .map(this::toResponse)
                .toList();
    }

    public MaintenanceResponseDTO addLog(long vehicleId, MaintenanceRequestDTO request) {

        Vehicle vehicle = vehicleRepository.findById(vehicleId).orElseThrow(()-> new NotFoundException(
                messageSource.getMessage("vehicle.not_found", new Object[]{vehicleId}, LocaleContextHolder.getLocale())
        ));

        MaintenanceLog log = new MaintenanceLog();
        log.setVehicle(vehicle);
        log.setServiceDate(request.serviceDate());
        log.setDescription(request.description());
        log.setTechnician(request.technician());

        return toResponse(maintenanceLogRepository.save(log));
    }

    private MaintenanceResponseDTO toResponse(MaintenanceLog m){
        return new MaintenanceResponseDTO(
                m.getId(),
                m.getVehicle().getId(),
                m.getServiceDate(),
                m.getDescription(),
                m.getTechnician()
        );
    }
}
