package com.example.gestionrendrezvous.repository;

import com.example.gestionrendrezvous.model.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}
