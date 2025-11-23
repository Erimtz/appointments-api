package com.practice.appointments.infraestructure.mapper;

import com.practice.appointments.application.dto.AppointmentDTO;
import com.practice.appointments.domain.model.Appointment;
import com.practice.appointments.infraestructure.persistence.entity.AppointmentEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AppointmentMapper {

    AppointmentEntity toEntity(Appointment appointment);

    Appointment toDomain(AppointmentEntity entity);

    Appointment toDomain(AppointmentDTO dto);

    AppointmentDTO toDto(Appointment appointment);

    List<AppointmentDTO> toDtoList(List<Appointment> appointments);
}
