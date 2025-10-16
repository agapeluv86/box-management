package com.example.boxmanagement.dto;

public class ItemResponse {

    private Long id;
    private String name;
    private double weight;
    private String code;
    private Long boxId;
    private String boxTxref;

    // --- Getters & Setters ---
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public Long getBoxId() {
        return boxId;
    }

    public void setBoxId(Long boxId) {
        this.boxId = boxId;
    }

    public String getBoxTxref() {
        return boxTxref;
    }

    public void setBoxTxref(String boxTxref) {
        this.boxTxref = boxTxref;
    }
}
