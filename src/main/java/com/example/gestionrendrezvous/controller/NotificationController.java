package com.example.gestionrendrezvous.controller;

import com.example.gestionrendrezvous.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/notifications")
public class NotificationController {

    @Autowired
    private NotificationService notificationService;
    
    @GetMapping
    public String showNotificationPage() {
        return "notification";
    }
    
    @PostMapping("/send")
    public String sendNotification(@RequestParam String type,
                                   @RequestParam String recipient,
                                   @RequestParam(required = false) String subject,
                                   @RequestParam String message,
                                   Model model) {
        if("email".equalsIgnoreCase(type)) {
            notificationService.sendAppointmentReminder(recipient, subject != null ? subject : "Notification", message);
            model.addAttribute("message", "Email envoyé avec succès à " + recipient);
        } else if("sms".equalsIgnoreCase(type)) {
            notificationService.sendSMS(recipient, message);
            model.addAttribute("message", "SMS envoyé avec succès à " + recipient);
        } else {
            model.addAttribute("message", "Type de notification inconnu.");
        }
        return "notification";
    }
}
