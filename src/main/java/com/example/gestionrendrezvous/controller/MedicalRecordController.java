package com.example.gestionrendrezvous.controller;

import com.example.gestionrendrezvous.model.MedicalRecord;
import com.example.gestionrendrezvous.service.MedicalRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/records")
public class MedicalRecordController {

    @Autowired
    private MedicalRecordService medicalRecordService;
    
    @GetMapping("/{patientId}")
    public String viewMedicalRecord(@PathVariable Long patientId, Model model) {
        MedicalRecord record = medicalRecordService.getMedicalRecordByPatient(patientId);
        model.addAttribute("record", record);
        return "patient-record";
    }
    
    @PostMapping("/update")
    public String updateMedicalRecord(@ModelAttribute MedicalRecord record, RedirectAttributes redirectAttributes) {
        medicalRecordService.updateMedicalRecord(record);
        redirectAttributes.addFlashAttribute("message", "Medical record updated!");
        return "redirect:/records/" + record.getPatient().getId();
    }
}