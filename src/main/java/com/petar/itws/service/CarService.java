package com.petar.itws.service;

import com.petar.itws.entity.Brand;
import com.petar.itws.entity.Car;
import com.petar.itws.repository.BrandRepository;
import com.petar.itws.repository.CarRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class CarService {
    private final CarRepository carRepository;
    private final BrandRepository brandRepository;

    public CarService(CarRepository carRepository, BrandRepository brandRepository) {
        this.carRepository = carRepository;
        this.brandRepository = brandRepository;
    }

    public List<Car> findAll() { return carRepository.findAll(); }
    public List<Car> findByBrand(Long brandId) { return carRepository.findByBrandId(brandId); }
    public Car get(Long id) { return carRepository.findById(id).orElseThrow(); }

    public Car create(Car c) {
        Brand brand = brandRepository.findById(c.getBrand().getId()).orElseThrow();
        c.setBrand(brand);
        return carRepository.save(c);
    }

    public Car update(Long id, Car updated) {
        Car c = get(id);
        c.setModel(updated.getModel());
        c.setYear(updated.getYear());
        c.setMileage(updated.getMileage());
        c.setPrice(updated.getPrice());
        c.setDescription(updated.getDescription());
        c.setImageUrl(updated.getImageUrl());
        if (updated.getBrand() != null && updated.getBrand().getId() != null) {
            Brand brand = brandRepository.findById(updated.getBrand().getId()).orElseThrow();
            c.setBrand(brand);
        }
        return c;
    }

    public void delete(Long id) { carRepository.deleteById(id); }
}
