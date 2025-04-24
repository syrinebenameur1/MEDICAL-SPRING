package com.example.gestionrendrezvous.controller;

import com.example.gestionrendrezvous.model.Appointment;
import com.example.gestionrendrezvous.model.Patient;
import com.example.gestionrendrezvous.service.AppointmentService;
import com.example.gestionrendrezvous.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;
    
    @Autowired
    private DoctorService doctorService;
    
    @GetMapping("/book")
    public String showBookingForm(Model model) {
        Appointment appointment = new Appointment();
        appointment.setPatient(new Patient()); // Prevent binding errors
        model.addAttribute("appointment", appointment);
        model.addAttribute("doctors", doctorService.getAllDoctors());
        return "appointment";
    }
    
    
    @PostMapping("/book")
    public String bookAppointment(@ModelAttribute Appointment appointment, RedirectAttributes redirectAttributes) {
        appointmentService.bookAppointment(appointment);
        redirectAttributes.addFlashAttribute("message", "Rendez-vous enregistré avec succès ! Un rappel vous a été envoyé.");
        return "redirect:/appointments/book";
    }
}
