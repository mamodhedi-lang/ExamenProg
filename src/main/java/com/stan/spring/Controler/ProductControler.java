package com.stan.spring.Controler;

import org.springframework.web.bind.annotation.RestController;

import com.stan.spring.Model.StockMovement;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
public class ProductControler {
    @GetMapping("/stock-movements")
    public List<StockMovement> getMethodName() {
        
    }
    
    
}
