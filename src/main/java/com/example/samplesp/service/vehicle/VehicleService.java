package com.example.samplesp.service.vehicle;

import com.example.samplesp.exception.GlobalException;
import com.example.samplesp.exception.NotFoundException;
import com.example.samplesp.repository.vehicle.Vehicle;
import com.example.samplesp.repository.vehicle.VehicleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleService {
    private final VehicleRepository repository;

    public VehicleService(VehicleRepository repository){
        this.repository = repository;
    }

    public List<Vehicle> findAll(){
        return repository.findAll();
    }

    public Vehicle findById(long id){
        return repository.findById(id).orElseThrow(() -> new NotFoundException("Vehicle id not found."));
    }

    public Vehicle save(Vehicle vehicle){
        return repository.save(vehicle);
    }

    public Vehicle update(long id, Vehicle vehicle){
        Vehicle updatedVehicle = repository.findById(id).orElseThrow(() -> new GlobalException("Vehicle does not exist."));
        updatedVehicle.setId(id);
        updatedVehicle.setType(vehicle.getType());
        updatedVehicle.setName(vehicle.getName());
        updatedVehicle.setCapacity(vehicle.getCapacity());
        updatedVehicle.setAvailable(vehicle.isAvailable());
        repository.save(updatedVehicle);
        return updatedVehicle;
    }

    public void delete(long id) {
        Vehicle vehicle = repository.findById(id).orElseThrow(() -> new GlobalException("Vehicle does not exist."));
        repository.delete(vehicle);
    }

    public List<Vehicle> findByTypeAndYear(String type, int year) {
        return repository.findByTypeAndManufactureYear(type, year);
    }
}
