package com.petar.itws.repository;

import com.petar.itws.entity.Car;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CarRepository extends JpaRepository<Car, Long> {
    List<Car> findByBrandId(Long brandId);
}
