package com.example.lab_7.repository;

// Update the import to point to the 'model' package
import com.example.lab_7.model.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InvoiceRepository extends JpaRepository<Invoice, Long> {
}