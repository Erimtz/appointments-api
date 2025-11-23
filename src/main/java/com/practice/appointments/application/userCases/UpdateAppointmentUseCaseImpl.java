package com.practice.appointments.application.userCases;

import com.practice.appointments.domain.model.Appointment;
import com.practice.appointments.domain.port.in.UpdateAppointmentUseCase;
import com.practice.appointments.domain.port.out.AppointmentRepositoryPort;
import lombok.RequiredArgsConstructor;

import java.util.Optional;

@RequiredArgsConstructor
public class UpdateAppointmentUseCaseImpl implements UpdateAppointmentUseCase {

    private final AppointmentRepositoryPort appointmentRepositoryPort;

    @Override
    public Optional<Appointment> updateAppointment(Long id, Appointment appointmentUpdate) {
        return appointmentRepositoryPort.update(id, appointmentUpdate);
    }
}
