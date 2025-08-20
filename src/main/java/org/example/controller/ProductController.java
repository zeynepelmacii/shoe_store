package org.example.controller;

import org.example.model.ProductModel;
import org.example.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/shoe_store/products")
public class ProductController {
    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    //Get All Products
    @GetMapping("/getAllProducts")
    public ResponseEntity<Map<String, Object>> getAll() {

        Map<String, Object> response = new HashMap<>();

        try {
            List<ProductModel> products = service.getAll();
            int length = products.size();
            if(length == 0){
                response.put("message", "No Products Found");
            }
            response.put("message", "Products Fetched Successfully");
            response.put("products", products);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("message", "Failed to Fetch All Products");
            response.put("error", e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    @GetMapping("/getProductByDwhId/{dwhId}")
    public ResponseEntity<Map<String, Object>> getOneProductByDwhId(@PathVariable String dwhId) {
        Map<String, Object> response = new HashMap<>();

        try {
            ProductModel product = service.getProductByDwhId(dwhId);
            if(product == null){
                response.put("message", "No Product Found");
            }
            response.put("message", "Product Fetched Successfully");
            response.put("products", product);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("message", "Failed to Fetch All Products");
            response.put("error", e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    //Create Product
    @PostMapping("/newProduct")
    public ResponseEntity<Map<String, Object>> create(@RequestBody ProductModel product) {
        Map<String, Object> response = new HashMap<>();

        try {
            ProductModel controlProduct = service.getProductById(product.getProductId());
            if(controlProduct != null){
                response.put("message", "Product ID already in use");
                return ResponseEntity.status(409).body(response);
            }

            ProductModel createdProduct = service.create(product);

            response.put("message", "Product Created Successfully");
            response.put("product", createdProduct);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("message", "Failed to Create Product");
            response.put("error", e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    //Update Product
    @PutMapping("updateProduct/{dwhId}")
    public ResponseEntity<Map<String, Object>> update(@PathVariable String dwhId, @RequestBody ProductModel product) {

        Map<String, Object> response = new HashMap<>();

         try {
             ProductModel updatedProduct = service.getProductByDwhId(dwhId);
             if(updatedProduct == null) {
                 response.put("message", "Product not found");
                 return ResponseEntity.status(404).body(response);
             }


             service.update(dwhId, product);

             response.put("message", "Product Updated Successfully");
             response.put("product", updatedProduct);

             return ResponseEntity.ok(response);

         } catch (Exception e) {
             response.put("message", "Failed to Update Product");
             response.put("error", e.getMessage());
             return ResponseEntity.status(500).body(response);
         }
    }

    //Delete Product
    @DeleteMapping("/deleteProduct/{dwhId}")
    public ResponseEntity<Map<String, Object>> delete(@PathVariable String dwhId) {

        Map<String, Object> response = new HashMap<>();

        try{
            ProductModel deletedProduct = service.getProductByDwhId(dwhId);

            if (deletedProduct == null) {
                response.put("message", "Product not found");
                return ResponseEntity.status(404).body(response);
            }
            service.delete(dwhId);

            response.put("message", "Product Deleted Successfully");
            response.put("product", deletedProduct);

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            response.put("message", "Failed to Delete Product");
            response.put("error", e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }





}
