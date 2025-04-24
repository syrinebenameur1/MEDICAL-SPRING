package com.example.gestionrendrezvous.service;

import com.example.gestionrendrezvous.model.Doctor;
import com.example.gestionrendrezvous.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;
    
    public void deleteDoctor(Long id) {
        doctorRepository.deleteById(id);
    }
    
    // Updated method to update availability
    public Doctor updateAvailability(Long doctorId, Boolean isAvailable) {
        Doctor doctor = doctorRepository.findById(doctorId).orElse(null);
        if (doctor != null) {
            doctor.setIsAvailable(isAvailable);
            doctor = doctorRepository.save(doctor);
        }
        return doctor;
    }
    
    // New helper method to save a doctor (for CRUD)
    public Doctor saveDoctor(Doctor doctor) {
        return doctorRepository.save(doctor);
    }
    
    // Helper method to get a doctor by ID
    public Doctor getDoctorById(Long doctorId) {
        return doctorRepository.findById(doctorId).orElse(null);
    }
    
    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }
}
