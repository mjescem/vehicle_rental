package com.example.samplesp.controller;

import com.example.samplesp.repository.vehicle.Vehicle;
import com.example.samplesp.repository.vehicle.VehicleResponseDTO;
import com.example.samplesp.service.vehicle.VehicleService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    private final VehicleService service;

    public VehicleController(VehicleService service){
        this.service = service;
    }

    @GetMapping
    public List<VehicleResponseDTO> findAll(){
        return service.findAll();
    }

    @GetMapping(value = "/{id:\\d+}")
    public VehicleResponseDTO findById(@PathVariable long id){
        return service.findById(id);
    }

    @PostMapping
    public VehicleResponseDTO save(@RequestBody Vehicle vehicle){
        return service.save(vehicle);
    }

    @PutMapping(value = "/{id:\\d+}")
    public Vehicle update(@PathVariable long id,
                                  @RequestBody Vehicle vehicle) {
        return service.update(id, vehicle);
    }

    @DeleteMapping("/{id:\\d+}")
    public void delete(@PathVariable long id) {
        service.delete(id);
    }

    @GetMapping(value = "/{type}/year/{year:\\d{4}}")
    public List<VehicleResponseDTO> getByTypeAndYear(
            @PathVariable String type,
            @PathVariable int year) {
        return service.findByTypeAndYear(type, year);
    }
}
