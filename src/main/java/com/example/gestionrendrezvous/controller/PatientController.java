package com.example.gestionrendrezvous.controller;

import com.example.gestionrendrezvous.model.Patient;
import com.example.gestionrendrezvous.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/patients")
public class PatientController {

    @Autowired
    private PatientService patientService;

    @GetMapping
    public String listPatients(Model model) {
        model.addAttribute("patients", patientService.getAllPatients());
        return "patient-list";
    }

    @GetMapping("/new")
    public String showPatientForm(Model model) {
        model.addAttribute("patient", new Patient());
        return "patient-form";
    }

// PatientController.java
@PostMapping("/save")
public String savePatient(@ModelAttribute Patient patient,
                          RedirectAttributes ra) {
    patientService.savePatient(patient);
    ra.addFlashAttribute("message",
        (patient.getId() != null ? "Patient updated!" : "Patient created!"));
    return "redirect:/patients";
}

@GetMapping("/edit/{id}")
public String editPatient(@PathVariable Long id,
                          Model model,
                          RedirectAttributes ra) {
    Patient p = patientService.getPatientById(id);
    if (p == null) {
        ra.addFlashAttribute("error","Patient not found");
        return "redirect:/patients";
    }
    model.addAttribute("patient", p);
    return "patient-form";
}

@GetMapping("/delete/{id}")
public String deletePatient(@PathVariable Long id,
                            RedirectAttributes ra) {
    patientService.deletePatient(id);
    ra.addFlashAttribute("message","Patient deleted");
    return "redirect:/patients";
}

}