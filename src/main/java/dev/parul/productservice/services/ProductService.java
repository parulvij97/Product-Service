package dev.parul.productservice.services;

import dev.parul.productservice.models.Product;

import java.util.List;

public interface ProductService {

    public Product getSingleProduct(Long id);
    public Product createProduct (String title, String description, String Category,double price, String image);
    public List<Product> getAllProducts();
}

