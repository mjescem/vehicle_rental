package com.example.samplesp.controller;

import com.example.samplesp.repository.pilot.Pilot;
import com.example.samplesp.repository.pilot.PilotResponseDTO;
import com.example.samplesp.service.pilot.PilotService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pilots")
public class PilotController {

    private final PilotService service;

    public PilotController(PilotService service){
        this.service = service;
    }

    @GetMapping
    public List<PilotResponseDTO> findAll(){
        return service.findAll();
    }

    @GetMapping(value = "/{id:\\d+}")
    public Pilot findById(@PathVariable long id){
        return service.findById(id);
    }

    @PostMapping
    public Pilot save(@RequestBody Pilot pilot){
        return service.save(pilot);
    }
}
