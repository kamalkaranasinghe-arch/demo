package com.example.demo.service;
import com.example.demo.model.product;
import com.example.demo.repository.ProductRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {
    private final ProductRepository repo;

    // Spring will inject the repository here
    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    // Return all products
    public List<product> listAll() { return repo.findAll(); }

    // Create or update a product
    public product save(product product) { return repo.save(product); }

    // Get one product (or null if not found)
    public product get(Long id) { return repo.findById(id).orElse(null); }

    // Delete by id
    public void delete(Long id) { repo.deleteById(id); }
}








