package com.petar.itws.controller;

import com.petar.itws.entity.Brand;
import com.petar.itws.service.BrandService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/brands")
public class BrandController {
    private final BrandService brandService;
    public BrandController(BrandService brandService) { this.brandService = brandService; }

    @GetMapping public List<Brand> all() { return brandService.findAll(); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED) public Brand create(@Valid @RequestBody Brand brand) { return brandService.create(brand); }
    @GetMapping("/{id}") public Brand get(@PathVariable Long id) { return brandService.get(id); }
    @PutMapping("/{id}") public Brand update(@PathVariable Long id, @Valid @RequestBody Brand brand) { return brandService.update(id, brand); }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id) { brandService.delete(id); }
}
