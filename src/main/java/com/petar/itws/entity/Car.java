package com.petar.itws.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "cars")
public class Car {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank @Size(max = 120)
    private String model;

    @NotNull @Min(1900) @Max(2100)
    private Integer year;

    @NotNull @Positive
    private Integer mileage;

    @NotNull @Positive
    private Double price;

    @Size(max = 500)
    private String description;

    @Size(max = 255)
    private String imageUrl; // store /images/xxx.jpg

    @ManyToOne(optional = false)
    @JoinColumn(name = "brand_id")
    private Brand brand;

    public Car() {}

    public Long getId() { return id; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public Integer getYear() { return year; }
    public void setYear(Integer year) { this.year = year; }
    public Integer getMileage() { return mileage; }
    public void setMileage(Integer mileage) { this.mileage = mileage; }
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public Brand getBrand() { return brand; }
    public void setBrand(Brand brand) { this.brand = brand; }
}
