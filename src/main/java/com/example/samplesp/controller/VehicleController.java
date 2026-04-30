package com.example.samplesp.controller;

import com.example.samplesp.repository.vehicle.Vehicle;
import com.example.samplesp.repository.vehicle.VehicleRequestDTO;
import com.example.samplesp.repository.vehicle.VehicleResponseDTO;
import com.example.samplesp.service.vehicle.VehicleService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    private final VehicleService service;

    public VehicleController(VehicleService service){
        this.service = service;
    }

    @GetMapping(produces = "application/json")
    public List<VehicleResponseDTO> findAll(){
        return service.findAll();
    }

    @GetMapping(value = "/{id:\\d+}", produces = "application/json")
    public VehicleResponseDTO findById(@PathVariable long id){
        return service.findById(id);
    }

    @PostMapping(consumes = "application/json", produces = "application/json")
    @ResponseStatus(HttpStatus.CREATED)
    public VehicleResponseDTO save(@RequestBody VehicleRequestDTO vehicle){
        return service.save(vehicle);
    }

    @PutMapping(value = "/{id:\\d+}", consumes = "application/json", produces = "application/json")
    public VehicleResponseDTO update(@PathVariable long id,
                                  @RequestBody VehicleRequestDTO vehicle) {
        return service.update(id, vehicle);
    }

    @DeleteMapping("/{id:\\d+}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable long id) {
        service.delete(id);
    }

    @GetMapping(value = "/{type}/year/{year:\\d{4}}", produces = "application/json")
    public List<VehicleResponseDTO> getByTypeAndYear(
            @PathVariable String type,
            @PathVariable int year) {
        return service.findByTypeAndYear(type, year);
    }
}
