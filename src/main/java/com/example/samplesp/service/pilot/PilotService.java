package com.example.samplesp.service.pilot;

import com.example.samplesp.exception.NotFoundException;
import com.example.samplesp.repository.pilot.Pilot;
import com.example.samplesp.repository.pilot.PilotRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PilotService {
    private final PilotRepository repository;

    public PilotService(PilotRepository repository){
        this.repository = repository;
    }

    public List<Pilot> findAll(){
        return repository.findAll();
    }

    public Pilot findById(long id){
        return repository.findById(id).orElseThrow(() -> new NotFoundException("Pilot id not found."));
    }

    public Pilot save(Pilot pilot){
        return repository.save(pilot);
    }
}
