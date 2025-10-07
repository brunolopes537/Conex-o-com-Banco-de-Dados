/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.novobanco;

import java.sql.*;
import java.sql.PreparedStatement;
import java.sql.Statement;

/**
 *
 * @author Aluno
 */
public class NovoBanco {    
    private static final String URL = "jdbc:mysql//localhost:3306/bd_NovoBanco";
    private static final String USER = "root";
    private static final String SENHA = "1234";
    

    public static Connection conectar() {        
        try{
            Connection conexao = DriverManager.getConnection(URL, USER, SENHA);
            return conexao;
        } catch (SQLException e){
            return null;
        }        
    } 

    public static void main(String[] args) {
        conectar();
    }
    
}
