package com.stan.spring.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.stan.spring.Model.MovementType;
import com.stan.spring.Model.StockMovement;
import com.stan.spring.Model.DTO.StockMovementDTO;
import com.stan.spring.Repository.*;

@Service
public class StockMovementService {
    private StockMovementRepository stockMovementRepository ; 

    public List <StockMovement> getAllStockMovement(){ 
        return stockMovementRepository.findAll();
    }
    public List<StockMovement> getAllByTypeStockMovement(MovementType movementType){ 
    List<StockMovement> result = stockMovementRepository.findAll();
    
    return result.stream()
                 .filter(p -> p.getMovementType() == movementType)
                 .collect(Collectors.toList());
    }
    public List<StockMovement> getAllStockMovementOfStock( String id ){ 
        return stockMovementRepository.findById(id);
    }
    public StockMovementDTO save(StockMovementDTO stockMovementDTO){ 
        return stockMovementRepository.insert(stockMovementDTO);
    }

}
