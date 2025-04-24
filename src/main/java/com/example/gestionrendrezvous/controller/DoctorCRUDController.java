package com.example.gestionrendrezvous.controller;

import com.example.gestionrendrezvous.model.Doctor;
import com.example.gestionrendrezvous.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/doctors")
public class DoctorCRUDController {

    @Autowired
    private DoctorService doctorService;
    
    // List all doctors
    @GetMapping("/list")
    public String listDoctors(Model model) {
        model.addAttribute("doctors", doctorService.getAllDoctors());
        return "doctor-list";
    }
    
    // Show form to add a new doctor
    @GetMapping("/new")
    public String showDoctorForm(Model model) {
        model.addAttribute("doctor", new Doctor());
        return "doctor-form";
    }
    
    // Save a new or updated doctor
@PostMapping("/save")
public String saveDoctor(@ModelAttribute Doctor doctor, RedirectAttributes redirectAttributes) {
    doctorService.saveDoctor(doctor);
    redirectAttributes.addFlashAttribute("message", "Doctor saved successfully!");
    return "redirect:/doctors/list";
}
    
    // Edit an existing doctor
    @GetMapping("/edit/{id}")
    public String editDoctor(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Doctor doctor = doctorService.getDoctorById(id);
        if (doctor == null) {
            redirectAttributes.addFlashAttribute("error", "Doctor not found!");
            return "redirect:/doctors/list";
        }
        model.addAttribute("doctor", doctor);
        return "doctor-form";
    }
    
    
    // Delete a doctor
    @GetMapping("/delete/{id}")
    public String deleteDoctor(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        doctorService.deleteDoctor(id);
        redirectAttributes.addFlashAttribute("message", "Doctor deleted successfully!");
        return "redirect:/doctors/list";
    }
}
