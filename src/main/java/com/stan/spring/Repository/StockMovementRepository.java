package com.stan.spring.Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


import com.stan.spring.Connexion;
import com.stan.spring.Model.MovementType;
import com.stan.spring.Model.StockMovement;
import java.sql.Statement;


public class StockMovementRepository {
    
    public List <StockMovement> findAll(){ 
        List <StockMovement> result = new ArrayList<>();
        
        try (Connection conn = Connexion.getConnection();
         Statement stmt = conn.createStatement();
         ) {
        ResultSet rs = stmt.executeQuery("SELECT * FROM stockMovement");

        while (rs.next()) {
            StockMovement u = new StockMovement(rs.getString("id"),
                                                rs.getTimestamp("created_at").toInstant()
                                                ,MovementType.valueOf(rs.getString("movement_type")),
                                                rs.getInt("quantity"))
                                                ;
            
            result.add(u);
        }
        return result ;
        }catch(SQLException e){ 
                throw new RuntimeException("Error"+e); 
             }
    }
    public List<StockMovement> findById(String id){
        List <StockMovement> result = new ArrayList<>();
        String sql = "SELECT * FROM stockMovement WHERE id_Product = ?";
        try (Connection conn = Connexion.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql);
         ) {
         stmt.setString(1, id);
        
        ResultSet rs = stmt.executeQuery(sql);

        while (rs.next()) {
            StockMovement u = new StockMovement(rs.getString("id"),
                                                rs.getTimestamp("created_at").toInstant()
                                                ,MovementType.valueOf(rs.getString("movement_type")),
                                                rs.getInt("quantity"))
                                                ;
            
            result.add(u);
        }
        return result ;
        }catch(SQLException e){ 
                throw new RuntimeException("Error"+e); 
             }
    }
}

