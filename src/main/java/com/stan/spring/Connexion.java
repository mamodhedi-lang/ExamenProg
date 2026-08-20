package com.stan.spring;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Connexion {

    private static final String URL = "jdbc:postgresql://localhost:5432/examen";
    private static final String USER = "mamode";
    private static final String PASSWORD = "kevinhedi2006";

    public static Connection getConnection() throws RuntimeException {
        try { 
        return DriverManager.getConnection(URL, USER, PASSWORD);
        }catch(SQLException e ){ 
            throw new RuntimeException ("Error:" + e ); 
        }
    }
}
