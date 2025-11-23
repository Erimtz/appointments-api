package com.practice.appointments.infraestructure.persistence.repository;

import com.practice.appointments.domain.model.Appointment;
import com.practice.appointments.domain.port.out.AppointmentRepositoryPort;
import com.practice.appointments.infraestructure.mapper.AppointmentMapper;
import com.practice.appointments.infraestructure.persistence.entity.AppointmentEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class JpaAppointmentRepositoryAdapter implements AppointmentRepositoryPort {

    private final JpaAppointmentRepository jpaAppointmentRepository;
    private final AppointmentMapper appointmentMapper;

    @Override
    public Appointment save(Appointment appointment) {
        AppointmentEntity appointment1 = appointmentMapper.toEntity(appointment);
        return appointmentMapper.toDomain(jpaAppointmentRepository.save(appointment1));
    }

    @Override
    public List<Appointment> findAll() {
        return jpaAppointmentRepository.findAll().stream()
                .map(appointmentMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Appointment> findById(Long id) {
        return jpaAppointmentRepository.findById(id)
                .map(appointmentMapper::toDomain);
    }

    @Override
    public Optional<Appointment> update(Long id, Appointment appointmentUpdate) {
        if (jpaAppointmentRepository.existsById(appointmentUpdate.getId())) {
            AppointmentEntity appointmentUpdated = appointmentMapper.toEntity(appointmentUpdate);
            return Optional.of(appointmentMapper.toDomain(jpaAppointmentRepository.save(appointmentUpdated)));
        }
        return Optional.empty();
    }

    @Override
    public boolean delete(Long id) {
        if (jpaAppointmentRepository.existsById(id)) {
            jpaAppointmentRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
