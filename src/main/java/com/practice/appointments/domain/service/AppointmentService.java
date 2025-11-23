package com.practice.appointments.domain.service;

import com.practice.appointments.domain.model.Appointment;
import com.practice.appointments.domain.port.in.CreateAppointmentUseCase;
import com.practice.appointments.domain.port.in.DeleteAppointmentUseCase;
import com.practice.appointments.domain.port.in.RetrieveAppointmentUseCase;
import com.practice.appointments.domain.port.in.UpdateAppointmentUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AppointmentService implements
        CreateAppointmentUseCase,
        DeleteAppointmentUseCase,
        RetrieveAppointmentUseCase,
        UpdateAppointmentUseCase {

    private final CreateAppointmentUseCase createAppointmentUseCase;
    private final DeleteAppointmentUseCase deleteAppointmentUseCase;
    private final RetrieveAppointmentUseCase retrieveAppointmentUseCase;
    private final UpdateAppointmentUseCase updateAppointmentUseCase;

    @Override
    public Appointment createAppointment(Appointment appointment) {
        return createAppointmentUseCase.createAppointment(appointment);
    }

    @Override
    public boolean deleteAppointment(Long id) {
        return deleteAppointmentUseCase.deleteAppointment(id);
    }

    @Override
    public List<Appointment> GetAllAppointments() {
        return retrieveAppointmentUseCase.GetAllAppointments();
    }

    @Override
    public Optional<Appointment> GetAppointment(Long id) {
        return retrieveAppointmentUseCase.GetAppointment(id);
    }

    @Override
    public Optional<Appointment> updateAppointment(Long id, Appointment appointmentUpdate) {
        return updateAppointmentUseCase.updateAppointment(id, appointmentUpdate);
    }
}
