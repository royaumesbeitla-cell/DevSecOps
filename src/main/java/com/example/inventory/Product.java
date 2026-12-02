package com.example.inventory;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

// A product of the inventory. @Entity = one row in the PRODUCT table of the database.
@Entity
public class Product {

    @Id
    @GeneratedValue
    private Long id;

    private String name;
    private double price;
    private int quantity;

    public Long getId() { return id; }

    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }

    // Copy the values sent by the user into this product
    public void update(ProductRequest request) {
        this.name = request.name();
        this.price = request.price();
        this.quantity = request.quantity();
    }
}
