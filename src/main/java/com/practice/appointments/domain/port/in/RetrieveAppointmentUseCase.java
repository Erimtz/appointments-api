package com.practice.appointments.domain.port.in;

import com.practice.appointments.domain.model.Appointment;

import java.util.List;
import java.util.Optional;

public interface RetrieveAppointmentUseCase {

    List<Appointment> GetAllAppointments();
    Optional<Appointment> GetAppointment(Long id);
}
