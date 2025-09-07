package com.petar.itws.service;

import com.petar.itws.entity.Brand;
import com.petar.itws.repository.BrandRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class BrandService {
    private final BrandRepository brandRepository;
    public BrandService(BrandRepository brandRepository) { this.brandRepository = brandRepository; }
    public List<Brand> findAll() { return brandRepository.findAll(); }
    public Brand create(Brand b) { return brandRepository.save(b); }
    public Brand get(Long id) { return brandRepository.findById(id).orElseThrow(); }
    public Brand update(Long id, Brand updated) {
        Brand b = get(id);
        b.setName(updated.getName());
        b.setCountry(updated.getCountry());
        return b;
    }
    public void delete(Long id) { brandRepository.deleteById(id); }
}
