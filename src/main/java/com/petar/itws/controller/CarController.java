package com.petar.itws.controller;

import com.petar.itws.entity.Car;
import com.petar.itws.service.CarService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/cars")
public class CarController {
    private final CarService carService;
    public CarController(CarService carService) { this.carService = carService; }

    @GetMapping
    public List<Car> all(@RequestParam(value = "brandId", required = false) Long brandId) {
        if (brandId != null) return carService.findByBrand(brandId);
        return carService.findAll();
    }
    @PostMapping @ResponseStatus(HttpStatus.CREATED) public Car create(@Valid @RequestBody Car car) { return carService.create(car); }
    @GetMapping("/{id}") public Car get(@PathVariable Long id) { return carService.get(id); }
    @PutMapping("/{id}") public Car update(@PathVariable Long id, @Valid @RequestBody Car car) { return carService.update(id, car); }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id) { carService.delete(id); }
}
