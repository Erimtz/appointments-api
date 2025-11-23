package com.practice.appointments.application.userCases;

import com.practice.appointments.domain.model.Appointment;
import com.practice.appointments.domain.port.in.RetrieveAppointmentUseCase;
import com.practice.appointments.domain.port.out.AppointmentRepositoryPort;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
public class RetrieveAppointmentUseCaseImpl implements RetrieveAppointmentUseCase {

    private final AppointmentRepositoryPort appointmentRepositoryPort;

    @Override
    public List<Appointment> GetAllAppointments() {
        return appointmentRepositoryPort.findAll();
    }

    @Override
    public Optional<Appointment> GetAppointment(Long id) {
        return appointmentRepositoryPort.findById(id);
    }
}
