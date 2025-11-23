package com.practice.appointments.domain.port.in;

import com.practice.appointments.domain.model.Appointment;

import java.util.Optional;

public interface UpdateAppointmentUseCase {

    Optional<Appointment> updateAppointment(Long id, Appointment appointmentUpdate);
}
