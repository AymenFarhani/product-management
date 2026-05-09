package com.management.services;

import com.management.entities.Product;
import com.management.repositories.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public Product create(Product product) {
        return repository.save(product);
    }

    public Product update(Long id, Product product) {

        Product existing =
                repository.findById(id).orElseThrow();

        existing.setName(product.getName());
        existing.setPrice(product.getPrice());
        existing.setQuantity(product.getQuantity());

        return repository.save(existing);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    public Product getById(Long id) {
        return repository.findById(id).orElseThrow();
    }

    public List<Product> getAll() {
        return repository.findAll();
    }
}
