package org.example.model;

import jakarta.persistence.*;

import java.util.Random;

@Entity
@Table(name = "product")
public class ProductModel {
    @Id
    @Column(name = "DWH_ID")
    private String dwhId;

    @Column(name = "product_id", unique = true)
    private String productId;

    @Column(name = "PRODUCT_GROUP")
    private String productGroup;

    @Column(name = "PRODUCT_NAME")
    private String productName;

    @Column(name = "COLOR")
    private String color;

    @Column(name = "PRICE")
    private Double price;

    @Column(name = "MATERIAL")
    private String material;

    @Column(name = "DISCOUNT")
    private Double discount;

    @Column(name = "IS_ACTIVE")
    private Integer isActive;

    public ProductModel() {
        this.dwhId = generateRandomDwhId();
    }


    private String generateRandomDwhId() {
        Random random = new Random();
        int number = 10000 + random.nextInt(90000); // 10000-99999 arası
        return String.valueOf(number);
    }

    public String getDwhId() {
        return dwhId;
    }

    public void setDwhId(String dwhId) {
        this.dwhId = dwhId;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getProductGroup() {
        return productGroup;
    }

    public void setProductGroup(String productGroup) {
        this.productGroup = productGroup;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public Double getDiscount() {
        return discount;
    }

    public void setDiscount(Double discount) {
        this.discount = discount;
    }

    public Integer getIsActive() {
        return isActive;
    }

    public void setIsActive(Integer isActive) {
        this.isActive = isActive;
    }
}
