package com.example.gestionrendrezvous.controller;

import com.example.gestionrendrezvous.model.Appointment;
import com.example.gestionrendrezvous.model.Doctor;
import com.example.gestionrendrezvous.model.MedicalRecord;
import com.example.gestionrendrezvous.model.Patient;
import com.example.gestionrendrezvous.model.Invoice;
import com.example.gestionrendrezvous.service.AppointmentService;
import com.example.gestionrendrezvous.service.DoctorService;
import com.example.gestionrendrezvous.service.MedicalRecordService;
import com.example.gestionrendrezvous.service.PaymentService;
import com.example.gestionrendrezvous.repository.PatientRepository;
import com.stripe.exception.StripeException;
import com.stripe.model.Charge;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.List;

@Controller
public class HomeController {

    @Autowired
    private AppointmentService appointmentService;
    @Autowired
    private DoctorService doctorService;
    @Autowired
    private MedicalRecordService medicalRecordService;
    @Autowired
    private PaymentService paymentService;
    @Autowired
    private PatientRepository patientRepository;

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("newAppointment", new Appointment());
        List<Appointment> appointments = appointmentService.getAllAppointments();
        model.addAttribute("appointments", appointments);

        model.addAttribute("newDoctor", new Doctor());
        List<Doctor> doctors = doctorService.getAllDoctors();
        model.addAttribute("doctors", doctors);

        List<Patient> patients = patientRepository.findAll();
        if (!patients.isEmpty()) {
            Patient patient = patients.get(0);
            MedicalRecord record = medicalRecordService.getMedicalRecordByPatient(patient.getId());
            if (record == null) {
                record = new MedicalRecord();
                record.setPatient(patient);
            }
            model.addAttribute("medicalRecord", record);
            model.addAttribute("patient", patient);
        } else {
            model.addAttribute("medicalRecord", new MedicalRecord());
            model.addAttribute("patient", new Patient());
        }

        model.addAttribute("invoice", new Invoice());
        model.addAttribute("totalAppointments", appointments.size());
        model.addAttribute("totalDoctors", doctors.size());
        return "index";
    }

    @PostMapping("/home/appointments/book")
    public String bookAppointment(@ModelAttribute Appointment appointment, RedirectAttributes redirectAttributes) {
        appointmentService.bookAppointment(appointment);
        redirectAttributes.addFlashAttribute("message", "Appointment booked from home successfully!");
        return "redirect:/";
    }
    
    @PostMapping("/home/records/update")
    public String updateMedicalRecord(@ModelAttribute MedicalRecord record, RedirectAttributes redirectAttributes) {
        medicalRecordService.updateMedicalRecord(record);
        redirectAttributes.addFlashAttribute("message", "Medical record updated from home!");
        return "redirect:/";
    }
    
    @PostMapping("/payment/charge")
    public String chargePayment(@RequestParam String token,
                                @RequestParam double amount,
                                @RequestParam String payerEmail,
                                RedirectAttributes redirectAttributes) {
        try {
            Charge charge = paymentService.chargeCreditCard(token, amount);
            Invoice invoice = new Invoice();
            invoice.setAmount(amount);
            invoice.setPaymentStatus("Paid");
            // Optionally, you might want to store payerEmail in the invoice if your model supports it.
            paymentService.saveInvoice(invoice);
            redirectAttributes.addFlashAttribute("message", "Payment successful for " + payerEmail + "! Charged: " + amount + " EUR.");
        } catch (StripeException e) {
            redirectAttributes.addFlashAttribute("message", "Payment failed for " + payerEmail + ": " + e.getMessage());
        }
        return "redirect:/";
    }

    @RequestMapping("/payment")
public class PaymentController {

    // Show the “beautiful” payment page
    @PostMapping("/form")
    public String showPaymentForm(
            @RequestParam Long appointmentId,
            @RequestParam Integer amount,
            Model model) {

        model.addAttribute("appointmentId", appointmentId);
        model.addAttribute("amount", amount);
        return "payment-form";          // Thymeleaf will resolve to payment-form.html
    }
}
    
}