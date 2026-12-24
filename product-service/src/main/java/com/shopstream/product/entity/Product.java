package com.shopstream.product.entity;

import java.math.BigDecimal;
import java.time.Instant;

import jakarta.persistence.*;

@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(name = "sku", nullable = false, unique = true, length = 64)
    private String sku;

    
    @Column(name = "name", nullable = false, length = 150)
    private String name;


    @Column(name = "description", columnDefinition = "TEXT")
    private String description;


    @Column(name = "price", nullable = false, precision = 12, scale = 2)
    private BigDecimal price;


    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;
    

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;


    public Product()
    {

    }


    public Product(String sku, String name, String description, BigDecimal price)
    {
        this.sku = sku;
        this.name = name;
        this.description = description;
        this.price = price;

    }


    @PrePersist
    void onCreate()
    {
        Instant now = Instant.now();
        this.createdAt = now;
        this.updatedAt = now;
    }

    @PreUpdate
    void onUpdate()
    {
        this.updatedAt = Instant.now();
    }


    public void updateDetails(String name, String description, BigDecimal price)
    {
        this.name = name;
        this.description = description;
        this.price = price;

    }



    /**
     * @return Long return the id
     */
    public Long getId() {
        return id;
    }

    /**
     * @param id the id to set
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * @return String return the sku
     */
    public String getSku() {
        return sku;
    }

    /**
     * @param sku the sku to set
     */
    public void setSku(String sku) {
        this.sku = sku;
    }

    /**
     * @return String return the name
     */
    public String getName() {
        return name;
    }

    /**
     * @param name the name to set
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * @return String return the description
     */
    public String getDescription() {
        return description;
    }

    /**
     * @param description the description to set
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * @return BigDecimal return the price
     */
    public BigDecimal getPrice() {
        return price;
    }

    /**
     * @param price the price to set
     */
    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    /**
     * @return Instant return the createdAt
     */
    public Instant getCreatedAt() {
        return createdAt;
    }

    /**
     * @param createdAt the createdAt to set
     */
    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    /**
     * @return Instant return the updatedAt
     */
    public Instant getUpdatedAt() {
        return updatedAt;
    }

    /**
     * @param updatedAt the updatedAt to set
     */
    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }

}
