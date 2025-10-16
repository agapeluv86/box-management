package com.example.boxmanagement.dto;

import jakarta.validation.constraints.*;

public class BoxRequest {
    @NotBlank
    @Size(max = 20)
    private String txref;

    @PositiveOrZero
    @Max(500)
    private double weightLimit;

    @Min(0)
    @Max(100)
    private int batteryCapacity;

    // getters / setters
    public String getTxref() {
        return txref;
    }

    public void setTxref(String txref) {
        this.txref = txref;
    }

    public double getWeightLimit() {
        return weightLimit;
    }

    public void setWeightLimit(double weightLimit) {
        this.weightLimit = weightLimit;
    }

    public int getBatteryCapacity() {
        return batteryCapacity;
    }

    public void setBatteryCapacity(int batteryCapacity) {
        this.batteryCapacity = batteryCapacity;
    }
}
