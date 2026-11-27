package com.meeting.rooms.reservations.mapper;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.meeting.rooms.reservations.dto.ReservaDTO;
import com.meeting.rooms.reservations.dto.ResponsableDTO;
import com.meeting.rooms.reservations.entity.Reserva;
import com.meeting.rooms.reservations.entity.Responsable;
import com.meeting.rooms.reservations.entity.Sala;



public final class ResponsableMapper {

    private ResponsableMapper() {
    }

    public static ResponsableDTO toDto(Responsable responsable) {
        if (responsable == null) {
            return null;
        }

        List<ReservaDTO> reservasDto = new ArrayList<>();
        if (responsable.getReservas() != null) {
            responsable.getReservas().forEach(reserva -> reservasDto.add(ReservaMapper.toDto(reserva)));
        }

        return ResponsableDTO.builder()
                .id(responsable.getId())
                .nombre(responsable.getNombre())
                .apellidos(responsable.getApellidos())
                .edad(responsable.getEdad())
                .sexo(responsable.getSexo())
                .cargo(responsable.getCargo())
                .reservas(reservasDto)
                .build();
    }

    public static Responsable toEntity(ResponsableDTO dto, Map<Long, Sala> salas) {
        if (dto == null) {
            return null;
        }

        Responsable responsable = new Responsable();
        responsable.setId(dto.getId());
        responsable.setNombre(dto.getNombre());
        responsable.setApellidos(dto.getApellidos());
        responsable.setEdad(dto.getEdad());
        responsable.setSexo(dto.getSexo());
        responsable.setCargo(dto.getCargo());

        List<Reserva> reservas = new ArrayList<>();
        if (dto.getReservas() != null) {
            dto.getReservas().forEach(reservaDto -> {
                Reserva reserva = ReservaMapper.toEntity(reservaDto, salas.get(reservaDto.getSalaId()), responsable);
                reservas.add(reserva);
            });
        }
        responsable.setReservas(reservas);
        return responsable;
    }

    public static List<ResponsableDTO> toDtos(List<Responsable> responsables) {
        if (responsables == null) {
            return null;
        }

        List<ResponsableDTO> responsablesDTO = new ArrayList<>();
        for (Responsable responsable : responsables) {
            responsablesDTO.add(toDto(responsable));
        }
        return responsablesDTO  ;
    }
}
