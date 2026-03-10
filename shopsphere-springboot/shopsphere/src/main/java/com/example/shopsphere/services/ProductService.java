package com.example.shopsphere.services;

import com.example.shopsphere.exceptions.ProductNotFoundException;
import com.example.shopsphere.models.Product;
import com.example.shopsphere.models.ProductRequest;
import com.example.shopsphere.repositories.ProductRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product addProduct(ProductRequest request) {
        Product product = new Product();
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setImageUrl(request.getImageUrl());
        product.setStockQuantity(request.getStockQuantity());
        return productRepository.save(product);
    }

    public List<Product> addProducts(List<ProductRequest> requests) {
        List<Product> products = requests.stream().map(request -> {
            Product product = new Product();
            product.setName(request.getName());
            product.setDescription(request.getDescription());
            product.setPrice(request.getPrice());
            product.setImageUrl(request.getImageUrl());
            product.setStockQuantity(request.getStockQuantity());
            return product;
        }).toList();
        return productRepository.saveAll(products);
    }

    public void deleteProduct(Long id) {
        if (!productRepository.existsById(id)) {
            throw new ProductNotFoundException("Product with ID " + id + " not found.");
        }
        productRepository.deleteById(id);
    }
}
