package com.example.validationdemo;

import jakarta.validation.constraints.*;

public class RegisterRequest {

    @NotBlank(message = "name is required")
    @Size(min = 2, max = 50, message = "name length must be 2-50")
    private String name;

    @Email(message = "email must be valid")
    @NotBlank(message = "email is required")
    private String email;

    @Min(value = 18, message = "age must be >= 18")
    @Max(value = 120, message = "age must be <= 120")
    private Integer age;

    public RegisterRequest() { }

    public RegisterRequest(String name, String email, Integer age) {
        this.name = name;
        this.email = email;
        this.age = age;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
}
