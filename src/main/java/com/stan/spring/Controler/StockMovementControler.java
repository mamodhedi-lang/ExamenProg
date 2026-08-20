package com.stan.spring.Controler;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.stan.spring.Model.MovementType;
import com.stan.spring.Model.StockMovement;
import com.stan.spring.Model.DTO.StockMovementDTO;
import com.stan.spring.Service.*;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;


@RestController
public class StockMovementControler {
    private StockMovementService stockMovementService;

    @GetMapping("/stock-movements")
    public ResponseEntity<List<StockMovement>> getAllStockMovement() {
        List<StockMovement> result = stockMovementService.getAllStockMovement();
        if (result.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(result); 
    }

    @GetMapping("/stock-movements?type=in|out")
    public ResponseEntity<List<StockMovement>> getAllStockMovementByType(@RequestParam("type") MovementType movementType) {
        List<StockMovement> result = stockMovementService.getAllByTypeStockMovement(movementType);
        if (result.isEmpty()) {
            return ResponseEntity.noContent().build(); 
        }
        return ResponseEntity.ok(result); 
    }

    @GetMapping("/product/{id}/stock-movements")
    public ResponseEntity<List<StockMovement>> getAllById(@PathVariable("id") String id) {
        List<StockMovement> result = stockMovementService.getAllStockMovementOfStock(id);
        if (result.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(result); 
    }

    @PostMapping("/stock-movements")
    public ResponseEntity<StockMovementDTO> addNewStock(@RequestBody StockMovementDTO stockMovementDTO) {
        try {
            StockMovementDTO created = stockMovementService.save(stockMovementDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(created); 
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build(); 
        }
    }
}
