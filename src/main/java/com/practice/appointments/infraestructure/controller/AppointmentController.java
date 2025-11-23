package com.practice.appointments.infraestructure.controller;

import com.practice.appointments.application.dto.AppointmentDTO;
import com.practice.appointments.domain.service.AppointmentService;
import com.practice.appointments.domain.model.Appointment;
import com.practice.appointments.infraestructure.mapper.AppointmentMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/appointments")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentService service;
    private final AppointmentMapper mapper;

    @GetMapping
    public ResponseEntity<List<AppointmentDTO>> getAllAppointments() {
        List<Appointment> appointments = service.GetAllAppointments();
        List<AppointmentDTO> dtos = mapper.toDtoList(appointments);
        return ResponseEntity.ok(dtos);
    }

    @PostMapping("/create")
    public ResponseEntity<AppointmentDTO> create(@Valid @RequestBody AppointmentDTO dto) {
        Appointment domain = mapper.toDomain(dto);
        Appointment created = service.createAppointment(domain);
        AppointmentDTO responseDto = mapper.toDto(created);
        return ResponseEntity.status(201).body(responseDto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AppointmentDTO> getById(@PathVariable Long id) {
        Optional<Appointment> appointment = service.GetAppointment(id);
        return appointment
                .map(mapper::toDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<AppointmentDTO> updateAppointment(@PathVariable Long id,
                                                            @RequestBody AppointmentDTO dto) {
        Appointment domain = mapper.toDomain(dto);
        Optional<Appointment> updated = service.updateAppointment(id, domain);

        return updated
                .map(mapper::toDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        boolean deleted = service.deleteAppointment(id);
        if (deleted){
            return  ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
