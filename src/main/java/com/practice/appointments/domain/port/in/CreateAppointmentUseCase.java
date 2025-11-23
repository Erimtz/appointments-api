package com.practice.appointments.domain.port.in;

import com.practice.appointments.domain.model.Appointment;

public interface CreateAppointmentUseCase {

    Appointment createAppointment(Appointment appointment);
}
