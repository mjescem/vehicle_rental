package com.example.samplesp.controller;

import com.example.samplesp.repository.pilot.Pilot;
import com.example.samplesp.repository.pilot.PilotRequestDTO;
import com.example.samplesp.repository.pilot.PilotResponseDTO;
import com.example.samplesp.service.pilot.PilotService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pilots")
public class PilotController {

    private final PilotService service;

    public PilotController(PilotService service){
        this.service = service;
    }

    @GetMapping(produces = "application/json")
    public List<PilotResponseDTO> findAll(){
        return service.findAll();
    }

    @GetMapping(value = "/{id:\\d+}", produces = "application/json")
    public PilotResponseDTO findById(@PathVariable long id){
        return service.findById(id);
    }

    @PostMapping(consumes = "application/json", produces = "application/json")
    @ResponseStatus(HttpStatus.CREATED)
    public PilotResponseDTO save(@RequestBody PilotRequestDTO pilot){
        return service.save(pilot);
    }
}
