package org.example.service;

import org.example.model.ProductModel;
import org.example.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }


    public List<ProductModel> getAll() {
        return repository.findAll();
    }

    public ProductModel getProductByDwhId(String dwhId) {
        return repository.findByDwhId(dwhId);
    }

    public ProductModel getProductById(String productId) {
        return repository.findByProductId(productId);
    }

    public ProductModel create(ProductModel product) {
       return repository.save(product);
    }

    public ProductModel update(String dwhId, ProductModel product) {
        ProductModel existingProduct = repository.findByDwhId((dwhId));
        if (existingProduct == null) throw new RuntimeException("Product not found with DWH_ID: " + dwhId);

        existingProduct.setProductGroup(product.getProductGroup());
        existingProduct.setProductName(product.getProductName());
        existingProduct.setColor(product.getColor());
        existingProduct.setPrice(product.getPrice());
        existingProduct.setMaterial(product.getMaterial());
        existingProduct.setDiscount(product.getDiscount());
        existingProduct.setIsActive(product.getIsActive());


        return repository.save(existingProduct);
    }

    public void delete(String dwhId) {
        ProductModel existingProduct = repository.findByDwhId((dwhId));
        if (existingProduct == null) throw new RuntimeException("Product not found with DWH_ID: " + dwhId);

        repository.deleteById(dwhId);
    }

}
