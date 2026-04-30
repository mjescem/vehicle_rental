package com.example.samplesp.service.pilot;

import com.example.samplesp.exception.NotFoundException;
import com.example.samplesp.repository.pilot.Pilot;
import com.example.samplesp.repository.pilot.PilotRepository;
import com.example.samplesp.repository.pilot.PilotRequestDTO;
import com.example.samplesp.repository.pilot.PilotResponseDTO;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;

@Service
public class PilotService {
    private final PilotRepository repository;
    private final MessageSource messageSource;

    public PilotService(PilotRepository repository, MessageSource messageSource){

        this.repository = repository;
        this.messageSource = messageSource;
    }

    public List<PilotResponseDTO> findAll(){
        return repository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    public PilotResponseDTO findById(long id){
        return toResponse(repository.findById(id).orElseThrow(() -> new NotFoundException(
                messageSource.getMessage("pilot.not_found", new Object[]{id}, LocaleContextHolder.getLocale())
        )));
    }

    public PilotResponseDTO save(PilotRequestDTO request){
        Pilot pilot = new Pilot();
        pilot.setName(request.name());
        pilot.setLicenseNumber(request.licenseNumber());
        return toResponse(repository.save(pilot));
    }

    private PilotResponseDTO toResponse(Pilot p) {
        return new PilotResponseDTO(
                p.getId(),
                p.getName(),
                p.getLicenseNumber()
        );
    }
}
