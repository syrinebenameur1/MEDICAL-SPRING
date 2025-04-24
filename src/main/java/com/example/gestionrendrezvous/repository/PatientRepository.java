package com.example.gestionrendrezvous.repository;

import com.example.gestionrendrezvous.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long> {
}
