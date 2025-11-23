package com.practice.appointments.infraestructure.config;

import com.practice.appointments.domain.service.AppointmentService;
import com.practice.appointments.application.userCases.CreateAppointmentUseCaseImpl;
import com.practice.appointments.application.userCases.DeleteAppointmentUseCaseImpl;
import com.practice.appointments.application.userCases.RetrieveAppointmentUseCaseImpl;
import com.practice.appointments.application.userCases.UpdateAppointmentUseCaseImpl;
import com.practice.appointments.domain.port.out.AppointmentRepositoryPort;
import com.practice.appointments.infraestructure.persistence.repository.JpaAppointmentRepositoryAdapter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationConfig {

    @Bean
    public AppointmentService appointmentService(AppointmentRepositoryPort appointmentRepositoryPort) {
        return new AppointmentService(
                new CreateAppointmentUseCaseImpl(appointmentRepositoryPort),
                new DeleteAppointmentUseCaseImpl(appointmentRepositoryPort),
                new RetrieveAppointmentUseCaseImpl(appointmentRepositoryPort),
                new UpdateAppointmentUseCaseImpl(appointmentRepositoryPort)
        );
    }

    @Bean
    public AppointmentRepositoryPort appointmentRepositoryPort(JpaAppointmentRepositoryAdapter jpaAppointmentRepositoryAdapter) {
        return jpaAppointmentRepositoryAdapter;
    }
}
