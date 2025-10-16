package com.example.boxmanagement.dto;

import jakarta.validation.constraints.*;

public class ItemRequest {

    @NotBlank
    @Pattern(regexp = "^[A-Za-z0-9_-]+$")
    private String name;

    @PositiveOrZero
    private double weight;

    @NotBlank
    @Pattern(regexp = "^[A-Z0-9_]+$")
    private String code;

    // getters / setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }
}
