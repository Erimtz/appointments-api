package com.practice.appointments.infraestructure.persistence.repository;

import com.practice.appointments.infraestructure.persistence.entity.AppointmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaAppointmentRepository extends JpaRepository<AppointmentEntity, Long> {
}
