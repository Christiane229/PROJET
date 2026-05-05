/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package controller;
import java.sql.Connection;
import java.sql.DriverManager;

public class Data_base_Connection {

    private static final String URL = "jdbc:postgresql://localhost:5432/Back_a_taches";
    private static final String USER = "postgres";
    private static final String PASSWORD = "root";

    public static Connection getConnection() {

        Connection conn = null;

        try {
            Class.forName("org.postgresql.Driver");
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Connexion réussie !");
        } 
        catch (Exception e) {
            System.out.println("Erreur de connexion");
            e.printStackTrace();
        }

        return conn;
    }
}