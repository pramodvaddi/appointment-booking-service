package com.pramodvaddiraju.appointment_booking_service.service;

import com.pramodvaddiraju.appointment_booking_service.entity.Appointment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface AppointmentService {

    Appointment saveAppointment(Appointment appointment);
    Page<Appointment> getAllAppointments(Pageable pageable);
    Appointment getAppointmentById(int id);
    void deleteAppointmentById(int id);

}
