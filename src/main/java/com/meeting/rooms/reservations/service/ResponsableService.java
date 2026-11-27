package com.meeting.rooms.reservations.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.meeting.rooms.reservations.dto.ReservaDTO;
import com.meeting.rooms.reservations.dto.ResponsableDTO;
import com.meeting.rooms.reservations.entity.Responsable;
import com.meeting.rooms.reservations.entity.Sala;
import com.meeting.rooms.reservations.mapper.ResponsableMapper;
import com.meeting.rooms.reservations.repository.ResponsableRepository;
import com.meeting.rooms.reservations.repository.SalaRepository;

@Service        
public class ResponsableService {

    @Autowired
    private ResponsableRepository responsableRepository;
    @Autowired 
    private SalaRepository salaRepository;

    public List<ResponsableDTO> listarResponsables() {
         List<Responsable> responsables = responsableRepository.findAll();
        return ResponsableMapper.toDtos(responsables);
    }
        

    public ResponsableDTO crearResponsable(ResponsableDTO responsableDTO) {
       List<ReservaDTO> reservaDTOs = responsableDTO.getReservas();
        Map<Long, Sala> salas = new HashMap<>();

        for(ReservaDTO reserva : reservaDTOs) {
            Long id = reserva.getSalaId();
            salas.put(id, salaRepository.findById(reserva.getId()).get());
        }
        Responsable responsable = ResponsableMapper.toEntity(responsableDTO, salas);
        Responsable responsableInserted = responsableRepository.save(responsable);
        return ResponsableMapper.toDto(responsableInserted); 
    }

}