package com.example.automotive.model;

import jakarta.persistence.*;

@Entity
@Table(name = "vehicles", indexes = {
        @Index(name = "idx_make", columnList = "make"),
        @Index(name = "idx_year_model", columnList = "yearModel")
})
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer yearModel;
    private String color;
    private String shape;
    private String make;
    private String modelName;
    private String transmissionType;
    private String fuelType;
    private Long count;

    public Vehicle() {}

    public Vehicle(Integer yearModel, String color, String shape, String make,
                   String modelName, String transmissionType, String fuelType, Long count) {
        this.yearModel = yearModel;
        this.color = color;
        this.shape = shape;
        this.make = make;
        this.modelName = modelName;
        this.transmissionType = transmissionType;
        this.fuelType = fuelType;
        this.count = count;
    }


    // ✅ Add getters
    public Integer getYearModel() { return yearModel; }
    public String getMake() { return make; }
    public Long getCount() { return count; }

    public Long getId() {
        return id;
    }

    public String getColor() {
        return color;
    }

    public String getShape() {
        return shape;
    }

    public String getModelName() {
        return modelName;
    }

    public String getTransmissionType() {
        return transmissionType;
    }

    public String getFuelType() {
        return fuelType;
    }
}
