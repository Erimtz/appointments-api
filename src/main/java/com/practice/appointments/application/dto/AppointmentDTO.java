package com.practice.appointments.application.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.practice.appointments.domain.model.AppointmentStatus;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AppointmentDTO {

    private Long id;

    @NotBlank(message = "El nombre del paciente es obligatorio")
    private String patientName;

    @NotBlank(message = "El nombre del doctor es obligatorio")
    private String doctorName;

    @NotNull(message = "La fecha de la cita es obligatoria")
    @Future(message = "La fecha debe ser futura")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime appointmentDate;

    @NotNull(message = "El estado es obligatorio")
    private AppointmentStatus appointmentStatus;
}
