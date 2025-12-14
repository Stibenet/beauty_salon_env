package com.malkollm.backend.controller;

import com.malkollm.backend.model.Appointment;
import com.malkollm.backend.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    @PostMapping("/user/book")
    public ResponseEntity<?> bookAppointment(@RequestParam Long timeSlotId) {
        Appointment appointment = appointmentService.bookAppointment(timeSlotId);
        return ResponseEntity.ok(appointment);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin/appointments")
    public List<Appointment> getAllAppointments() {
        return appointmentService.getAllAppointments();
    }
}