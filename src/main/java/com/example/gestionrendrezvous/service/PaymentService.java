package com.example.gestionrendrezvous.service;

import com.example.gestionrendrezvous.model.Invoice;
import com.example.gestionrendrezvous.repository.InvoiceRepository;
import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.Charge;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import javax.annotation.PostConstruct;
import java.util.HashMap;
import java.util.Map;

@Service
public class PaymentService {

    @Value("${stripe.secret.key}")
    private String secretKey;
    private final InvoiceRepository invoiceRepository;
    
    @Autowired
    public PaymentService(InvoiceRepository invoiceRepository) {
        this.invoiceRepository = invoiceRepository;
    }
    
    @PostConstruct
    public void init() {
        Stripe.apiKey = secretKey;
    }
    
    public Charge chargeCreditCard(String token, double amount) throws StripeException {
        Map<String, Object> chargeParams = new HashMap<>();
        chargeParams.put("amount", (int) (amount * 100));
        chargeParams.put("currency", "eur");
        chargeParams.put("source", token);
        return Charge.create(chargeParams);
    }
    
    public Invoice saveInvoice(Invoice invoice) {
        return invoiceRepository.save(invoice);
    }
}