package com.example.lab_7.service;

import com.example.lab_7.repository.CustomerRepository;
import com.example.lab_7.repository.InvoiceRepository;
import com.example.lab_7.repository.ProductRepository;
import com.example.lab_7.model.Customer;
import com.example.lab_7.model.Invoice;
import com.example.lab_7.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class InvoiceService {

    @Autowired
    private InvoiceRepository invoiceRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private ProductRepository productRepository;

    public Invoice createInvoice(Long customerId, List<Long> productIds) {
        // 1. Find the Customer
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        // 2. Find all Products
        List<Product> products = productRepository.findAllById(productIds);

        // 3. Compute Total Amount
        Double totalAmount = products.stream().mapToDouble(Product::getPrice).sum();

        // 4. Create the Invoice
        Invoice invoice = new Invoice();
        invoice.setCustomer(customer);
        invoice.setProducts(products); // This requires the fix you did in Invoice.java
        invoice.setTotalAmount(totalAmount);

        // 5. Save to Database
        return invoiceRepository.save(invoice);
    }
}