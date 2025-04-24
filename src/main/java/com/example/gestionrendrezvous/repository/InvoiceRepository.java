package com.example.gestionrendrezvous.repository;

import com.example.gestionrendrezvous.model.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InvoiceRepository extends JpaRepository<Invoice, Long> {
}
