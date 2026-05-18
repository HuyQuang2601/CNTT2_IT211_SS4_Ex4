package com.ex4.model;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

public class Product {
    private static final AtomicLong idCounter = new AtomicLong(1);
    private static final List<Product> products = new ArrayList<>();

    private Long id;
    private String name;
    private Double price;
    private String description;

    public Product() {
    }

    public Product(Long id, String name, Double price, String description) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.description = description;
    }

    public static List<Product> getAllProducts() {
        return new ArrayList<>(products);
    }

    public static Product getProductById(Long id) {
        return products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public static Product addProduct(Product product) {
        product.setId(idCounter.getAndIncrement());
        products.add(product);
        return product;
    }

    public static Product updateProduct(Long id, Product product) {
        Product existing = getProductById(id);
        if (existing != null) {
            existing.setName(product.getName());
            existing.setPrice(product.getPrice());
            existing.setDescription(product.getDescription());
        }
        return existing;
    }

    public static boolean deleteProduct(Long id) {
        return products.removeIf(p -> p.getId().equals(id));
    }

    public static boolean existsById(Long id) {
        return products.stream().anyMatch(p -> p.getId().equals(id));
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
