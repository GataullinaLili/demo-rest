package edu.rutmiit.demo.demorest.model;

import java.math.BigDecimal;

public class Manufacturer {
    private Long id;
    private String name;
    private String country;
    private BigDecimal price;

    public Manufacturer() {}

    public Manufacturer(Long id, String name, String country, BigDecimal price) {
        this.id = id;
        this.name = name;
        this.country = country;
        this.price = price;
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
}