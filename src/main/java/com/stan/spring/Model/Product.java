package com.stan.spring.Model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Product {
    private String id ; 
    private String name ; 
    private String description ; 
    private List <StockMovement> stocks ; 
    private BigDecimal unitPrice ;
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public List<StockMovement> getStocks() {
        return stocks;
    }
    public void setStocks(List<StockMovement> stocks) {
        this.stocks = stocks;
    }
    public BigDecimal getUnitPrice() {
        return unitPrice;
    }
    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }
    public Product(String id, String name, String description, BigDecimal unitPrice) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.unitPrice = unitPrice;
        this.stocks = new ArrayList<>(); 
    } 
    
}
