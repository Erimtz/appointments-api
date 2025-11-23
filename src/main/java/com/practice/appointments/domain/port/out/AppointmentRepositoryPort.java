package com.practice.appointments.domain.port.out;

import com.practice.appointments.domain.model.Appointment;

import java.util.List;
import java.util.Optional;

public interface AppointmentRepositoryPort {
    Appointment save(Appointment appointment);
    List<Appointment> findAll();
    Optional<Appointment> findById(Long id);
    Optional<Appointment> update(Long id, Appointment appointmentUpdate);
    boolean delete(Long id);
}
