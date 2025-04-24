package com.example.gestionrendrezvous.controller;

import com.example.gestionrendrezvous.service.AppointmentService;
import com.example.gestionrendrezvous.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/doctors")
public class DoctorController {

    @Autowired
    private AppointmentService appointmentService;
    
    @Autowired
    private DoctorService doctorService;
    
    @GetMapping("/doctor/{doctorId}/appointments")
    public String viewDoctorAppointments(@PathVariable Long doctorId, Model model) {
        model.addAttribute("appointments", appointmentService.getAppointmentsByDoctor(doctorId));
        model.addAttribute("doctor", doctorService.getDoctorById(doctorId));
        return "doctor-schedule";
    }

    
    
    
    @PostMapping("/doctor/{doctorId}/availability")
    public String updateAvailability(@PathVariable Long doctorId, @RequestParam Boolean isAvailable, RedirectAttributes redirectAttributes) {
        doctorService.updateAvailability(doctorId, isAvailable);
        redirectAttributes.addFlashAttribute("message", "Availability updated!");
        return "redirect:/doctors/doctor/" + doctorId + "/appointments";
    }
}