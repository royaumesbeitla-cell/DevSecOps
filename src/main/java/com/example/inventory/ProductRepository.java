package com.example.inventory;

import org.springframework.data.jpa.repository.JpaRepository;

// Spring writes the code of this interface for us:
// findAll(), findById(), save(), deleteById()... are ready to use.
public interface ProductRepository extends JpaRepository<Product, Long> {
}
