package com.example.Amazon.Model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Merchant {

    @NotEmpty(message = "Id must not be empty")
    private String id;

    @NotEmpty(message = "Name must not be empty")
    @Size(min = 3,message = "Name must be more than 3 letter")
    private String name;

}
