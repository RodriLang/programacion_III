package com.utn.first_api.service;

import com.utn.first_api.exception.EntityNotFoundException;
import com.utn.first_api.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

    private final List<Product> products = new ArrayList<>();
    private Long nextId = 1L;

    public List<Product> getAll() { return products; }

    public Product getById(Long id) {
        return products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new EntityNotFoundException("Product not found with ID: " + id));
    }

    public Product save(Product product) {
        product.setId(nextId++);
        products.add(product);
        return product;
    }

    public Product update(Long id, Product productDetails) {

        Product product = getById(id);

        product.setName(productDetails.getName());
        product.setPrice(productDetails.getPrice());
        return product;
    }

    public Product partialUpdate(Long id, Product productDetails) {
        Product product = getById(id);
        System.out.println(productDetails.getName());
        if (productDetails.getName() != null) product.setName(productDetails.getName());
        System.out.println(product.getName());
        if (productDetails.getPrice() != null) product.setPrice(productDetails.getPrice());
        return product;
    }

    public void delete(Long id) {
        Product product = getById(id);
        products.remove(product);
    }
}