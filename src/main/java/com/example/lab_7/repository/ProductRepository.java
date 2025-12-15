package com.example.lab_7.repository; // Tama na 'to

import com.example.lab_7.model.Product; // IMPORTANTE: Need mo i-import yung Product kasi nasa ibang folder siya
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Wala nang "public class ProductRepository" na wrapper. Diretso interface na.
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
}