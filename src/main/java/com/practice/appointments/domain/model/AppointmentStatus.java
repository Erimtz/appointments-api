package com.practice.appointments.domain.model;

public enum AppointmentStatus {
    SCHEDULED("Agendada"),
    CANCELLED("Cancelada"),
    COMPLETED("Completa");

    private final String description;

    AppointmentStatus(String description) {
        this.description = description;
    }
}
