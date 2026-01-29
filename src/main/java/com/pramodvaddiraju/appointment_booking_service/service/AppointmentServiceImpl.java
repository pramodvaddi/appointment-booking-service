package com.pramodvaddiraju.appointment_booking_service.service;

import com.pramodvaddiraju.appointment_booking_service.entity.Appointment;
import com.pramodvaddiraju.appointment_booking_service.exceptionhandling.ResourceNotFoundException;
import com.pramodvaddiraju.appointment_booking_service.repository.AppointmentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class AppointmentServiceImpl implements AppointmentService{

    private AppointmentRepository appointmentRepository;

    public AppointmentServiceImpl(AppointmentRepository appointmentRepository){
        this.appointmentRepository = appointmentRepository;
    }


    @Override
    public Appointment saveAppointment(Appointment appointment) {
        return appointmentRepository.save(appointment);
    }

    @Override
    public Page<Appointment> getAllAppointments(Pageable pageable) {
        return appointmentRepository.findAll(pageable);
    }

    @Override
    public Appointment getAppointmentById(int id) {
        return appointmentRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Appointment not found with id: "+id));

    }

    @Override
    public void deleteAppointmentById(int id) {
        appointmentRepository.deleteById(id);

    }
}
