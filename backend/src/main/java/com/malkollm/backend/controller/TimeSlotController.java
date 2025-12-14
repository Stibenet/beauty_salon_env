package com.malkollm.backend.controller;

import com.malkollm.backend.model.TimeSlot;
import com.malkollm.backend.service.TimeSlotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api")
public class TimeSlotController {

    @Autowired
    private TimeSlotService timeSlotService;

    @GetMapping("/public/timeslots")
    public List<TimeSlot> getAllTimeSlots() {
        return timeSlotService.getAllTimeSlots();
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/admin/timeslots")
    public ResponseEntity<?> createTimeSlot(@Valid @RequestBody TimeSlot timeSlot) {
        TimeSlot saved = timeSlotService.createTimeSlot(timeSlot);
        return ResponseEntity.ok(saved);
    }
}
