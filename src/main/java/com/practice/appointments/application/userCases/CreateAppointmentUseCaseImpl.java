package com.practice.appointments.application.userCases;

import com.practice.appointments.domain.model.Appointment;
import com.practice.appointments.domain.port.in.CreateAppointmentUseCase;
import com.practice.appointments.domain.port.out.AppointmentRepositoryPort;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class CreateAppointmentUseCaseImpl implements CreateAppointmentUseCase {

    private final AppointmentRepositoryPort appointmentRepositoryPort;

    @Override
    public Appointment createAppointment(Appointment appointment) {
        return appointmentRepositoryPort.save(appointment);
    }
}
