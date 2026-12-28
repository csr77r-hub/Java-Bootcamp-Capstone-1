package com.example.Amazon.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class User {

    @NotEmpty(message = "Id must not be empty")
    private String id;

    @NotEmpty(message = "Username must not be empty")
    @Size(min = 5,message = "Username must be more than 5 letter")
    private String username;

    @NotEmpty(message = "Password must not be empty")
    @Size(min = 6,message = "Password must be more than 6 letter")
    @Pattern(regexp = "^(?=.*[A-Za-z])(?=.*[0-9]).*$",message = "Password must have characters and digits")
    private String password;

    @NotEmpty(message = "Email must not be empty")
    @Email(message = "Email must be valid")
    private String email;

    @NotEmpty(message = "Role must not be empty")
    @Pattern(regexp = "Admin|Customer",message = "Role must have only Admin or Customer")
    private String role;

    @NotNull(message = "Balance must not be empty")
    @Positive(message = "Balance must be positive number")
    private Double balance;


}
