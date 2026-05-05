/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
    package view;

import controller.Data_base_Connection;
import java.sql.Connection;

public class TestConnection {

    public static void main(String[] args) {

        Connection conn = Data_base_Connection.getConnection();

        if(conn != null){
            System.out.println("Connexion à PostgreSQL réussie !");
        } else {
            System.out.println("Connexion échouée !");
        }

    }
}

