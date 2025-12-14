package com.malkollm.backend.service;

import com.malkollm.backend.model.Appointment;
import com.malkollm.backend.model.TimeSlot;
import com.malkollm.backend.model.User;
import com.malkollm.backend.repository.AppointmentRepository;
import com.malkollm.backend.repository.TimeSlotRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private TimeSlotRepository timeSlotRepository;

    @Autowired
    private CustomUserDetailsService userDetailsService;

    @Transactional
    public Appointment bookAppointment(Long timeSlotId) {
        TimeSlot timeSlot = timeSlotRepository.findById(timeSlotId)
                .orElseThrow(() -> new RuntimeException("TimeSlot not found"));

        if (timeSlot.isBooked()) {
            throw new RuntimeException("TimeSlot is already booked");
        }

        String userEmail = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = (User) userDetailsService.loadUserByUsername(userEmail);

        timeSlot.setBooked(true);
        timeSlot.setBookedBy(user);
        timeSlotRepository.save(timeSlot);

        Appointment appointment = new Appointment();
        appointment.setUser(user);
        appointment.setTimeSlot(timeSlot);
        return appointmentRepository.save(appointment);
    }

    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }
}
