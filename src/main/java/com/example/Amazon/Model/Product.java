package com.example.Amazon.Model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Product {

    @NotEmpty(message = "ID must not be empty")
    private String id;

    @NotEmpty(message = "Name must not be empty")
    @Size(min = 3,message = "Name must be more than 3 letter")
    private String name;

    @NotNull(message = "Price must not be empty")
    @Positive(message = "Price must be positive number")
    private Double price;

    @NotEmpty(message = "CategoryId must not be empty")
    private String categoryId;

    private boolean discountApplied=false;

}
