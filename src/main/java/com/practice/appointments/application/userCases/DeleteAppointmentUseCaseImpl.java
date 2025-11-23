package com.practice.appointments.application.userCases;

import com.practice.appointments.domain.port.in.DeleteAppointmentUseCase;
import com.practice.appointments.domain.port.out.AppointmentRepositoryPort;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class DeleteAppointmentUseCaseImpl implements DeleteAppointmentUseCase {

    private final AppointmentRepositoryPort appointmentRepositoryPort;

    @Override
    public boolean deleteAppointment(Long id) {
        return appointmentRepositoryPort.delete(id);
    }
}
