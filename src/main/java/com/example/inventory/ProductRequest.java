package com.example.inventory;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

// What the user is allowed to send when adding or changing a product.
// We never receive the Product entity directly, so a user cannot set fields like the id
// (SonarCloud rule java:S4684). The rules are checked on every request (bad input -> error 400).
public record ProductRequest(
        @NotBlank @Size(max = 100) String name,
        @Min(0) double price,
        @Min(0) int quantity) {
}
