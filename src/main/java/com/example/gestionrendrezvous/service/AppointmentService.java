package com.example.gestionrendrezvous.service;

import com.example.gestionrendrezvous.model.Appointment;
import com.example.gestionrendrezvous.model.Patient;
import com.example.gestionrendrezvous.repository.AppointmentRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepository;
    
    @Autowired
    private NotificationService notificationService;
    
    @Autowired
    private PatientService patientService; // Added to persist patients

    public Appointment bookAppointment(Appointment appointment) {
        // If the patient is new (unsaved), persist it first.
        if (appointment.getPatient() != null && appointment.getPatient().getId() == null) {
            Patient savedPatient = patientService.savePatient(appointment.getPatient());
            appointment.setPatient(savedPatient);
        }
        appointment.setStatus("Scheduled");
        Appointment savedAppointment = appointmentRepository.save(appointment);
        
        // Send email notification if email is provided.
        if (savedAppointment.getPatient() != null && savedAppointment.getPatient().getEmail() != null) {
            String emailText = "Your appointment on " 
                + savedAppointment.getAppointmentDate() 
                + " at " + savedAppointment.getAppointmentTime() 
                + " is confirmed.";
            notificationService.sendAppointmentReminder(
                savedAppointment.getPatient().getEmail(), 
                "Appointment Confirmation", 
                emailText
            );
        }
        return savedAppointment;
    }
    
    public List<Appointment> getAppointmentsByDoctor(Long doctorId) {
        return appointmentRepository.findByDoctorId(doctorId);
    }
    
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }
}
