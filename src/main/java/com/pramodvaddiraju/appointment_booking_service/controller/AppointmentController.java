package com.pramodvaddiraju.appointment_booking_service.controller;

import com.pramodvaddiraju.appointment_booking_service.entity.Appointment;
import com.pramodvaddiraju.appointment_booking_service.service.AppointmentService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {


    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @PostMapping
    ResponseEntity<Appointment> saveAppointment(@Valid @RequestBody Appointment appointment){
        Appointment savedAppointment = appointmentService.saveAppointment(appointment);
        return new ResponseEntity<>(savedAppointment, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    ResponseEntity<Appointment> getAppointmentById(@PathVariable int id){
        Appointment getById = appointmentService.getAppointmentById(id);
        return new ResponseEntity<>(getById, HttpStatus.OK);
    }

    @GetMapping
    ResponseEntity<Page<Appointment>> getAllAppointments(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "asc") String sortDir,
            @RequestParam(defaultValue = "id") String sortBy

    ){
        Sort sort = sortDir.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page, size, sort);
        Page appointments = appointmentService.getAllAppointments(pageable);
        return new ResponseEntity<>(appointments, HttpStatus.OK);

    }

    @DeleteMapping("/{id}")
    ResponseEntity<Void> deleteById(@PathVariable int id){
        appointmentService.deleteAppointmentById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }




}
