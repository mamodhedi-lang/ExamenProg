package com.stan.spring.Controler;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.stan.spring.Model.MovementType;
import com.stan.spring.Model.StockMovement;
import com.stan.spring.Service.*;

@RestController
public class StockMovementControler {
    private StockMovementService stockMovementService ; 
    @GetMapping("/stock-movements")
    public List<StockMovement> getAllStockMovement() {
        return stockMovementService.getAllStockMovement();
    }
    @GetMapping("/stock-movements?type=in|out")
    public List<StockMovement> getAllStockMovementByType(@RequestParam ("type") MovementType movementType) {
        return stockMovementService.getAllByTypeStockMovement(movementType);
    }
    @GetMapping("/product/{id}/stock-movements")
    public List<StockMovement> getMethodName(@PathVariable ("id") String id ) {
        return stockMovementService.getAllStockMovementOfStock(id);
    }
    
    
    
    
}
