package com.example.lab_7.service;

import com.example.lab_7.model.Customer;
import com.example.lab_7.model.Invoice; // Import Invoice
import com.example.lab_7.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    public Customer createCustomer(Customer customer) {
        // IMPORTANT: Loop through the invoices and set the customer reference.
        // Without this, the foreign key in the invoice table will be null.
        if (customer.getInvoices() != null) {
            for (Invoice invoice : customer.getInvoices()) {
                invoice.setCustomer(customer);
            }
        }
        return customerRepository.save(customer);
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }
}