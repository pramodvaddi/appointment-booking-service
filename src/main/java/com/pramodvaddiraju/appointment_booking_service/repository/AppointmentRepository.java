package com.pramodvaddiraju.appointment_booking_service.repository;

import com.pramodvaddiraju.appointment_booking_service.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Integer> {


}
