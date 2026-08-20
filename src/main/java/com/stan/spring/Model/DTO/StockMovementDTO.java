package com.stan.spring.Model.DTO;

import java.time.Instant;

import com.stan.spring.Model.MovementType;

public class StockMovementDTO {
    private String id ; 
    private Instant createdAt ; 
    private MovementType movementType ; 
    private int quantity ;
    private String idProduct ;
    
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public Instant getCreatedAt() {
        return createdAt;
    }
    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }
    public MovementType getMovementType() {
        return movementType;
    }
    public void setMovementType(MovementType movementType) {
        this.movementType = movementType;
    }
    public int getQuantity() {
        return quantity;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    
    public String getIdProduct() {
        return idProduct;
    }
    public void setIdProduct(String idProduct) {
        this.idProduct = idProduct;
    }
    public StockMovementDTO(String id, Instant createdAt, MovementType movementType, int quantity, String idProduct) {
        this.id = id;
        this.createdAt = createdAt;
        this.movementType = movementType;
        this.quantity = quantity;
        this.idProduct = idProduct;
    } 
    
}
