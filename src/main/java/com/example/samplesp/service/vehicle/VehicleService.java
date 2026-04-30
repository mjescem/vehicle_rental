package com.example.samplesp.service.vehicle;

import com.example.samplesp.exception.NotFoundException;
import com.example.samplesp.repository.vehicle.Vehicle;
import com.example.samplesp.repository.vehicle.VehicleRepository;
import com.example.samplesp.repository.vehicle.VehicleRequestDTO;
import com.example.samplesp.repository.vehicle.VehicleResponseDTO;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;

@Service
public class VehicleService {
    private final VehicleRepository repository;
    private final MessageSource messageSource;

    public VehicleService(VehicleRepository repository, MessageSource messageSource){

        this.repository = repository;
        this.messageSource = messageSource;
    }

    public List<VehicleResponseDTO> findAll(){
        return repository.findAll().stream()
                .map(v -> toResponse(v, null))
                .toList();
    }

    public VehicleResponseDTO findById(long id){
        return toResponse(repository.findById(id).orElseThrow(() -> new NotFoundException(
                messageSource.getMessage("vehicle.not_found", new Object[]{id}, LocaleContextHolder.getLocale())
        )),null);
    }

    public VehicleResponseDTO save(VehicleRequestDTO request){
        Vehicle vehicle = new Vehicle();
        vehicle.setName(request.name());
        vehicle.setType(request.type());
        vehicle.setCapacity(request.capacity());
        vehicle.setManufactureYear(request.manufactureYear());
        vehicle.setAvailable(request.available());

        Vehicle savedVehicle = repository.save(vehicle);

        String msg = messageSource.getMessage("vehicle.created",
                new Object[]{savedVehicle.getName()}, LocaleContextHolder.getLocale());
        return toResponse(savedVehicle, msg);

    }

    public VehicleResponseDTO update(long id, VehicleRequestDTO vehicle){
        Vehicle updatedVehicle = repository.findById(id).orElseThrow(() -> new NotFoundException(
                messageSource.getMessage("vehicle.not_found", new Object[]{id}, LocaleContextHolder.getLocale())
        ));
        updatedVehicle.setId(id);
        updatedVehicle.setType(vehicle.type());
        updatedVehicle.setName(vehicle.name());
        updatedVehicle.setCapacity(vehicle.capacity());
        updatedVehicle.setAvailable(vehicle.available());
        repository.save(updatedVehicle);
        return toResponse(updatedVehicle, null);
    }

    public void delete(long id) {
        Vehicle vehicle = repository.findById(id).orElseThrow(() -> new NotFoundException(
                messageSource.getMessage("vehicle.not_found", new Object[]{id}, LocaleContextHolder.getLocale())
        ));
        repository.delete(vehicle);
    }

    public List<VehicleResponseDTO> findByTypeAndYear(String type, int year) {
        return repository.findByTypeAndManufactureYear(type, year) .stream()
                .map(v -> toResponse(v, null))
                .toList();
    }

    private VehicleResponseDTO toResponse(Vehicle v, String message) {
        return new VehicleResponseDTO(
                v.getId(),
                v.getName(),
                v.getType(),
                v.getCapacity(),
                v.getManufactureYear(),
                v.isAvailable(),
                message
        );
    }
}
