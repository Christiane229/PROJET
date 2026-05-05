package test;

import controller.Data_base_Connection;
import view.LoginForm;
import java.sql.Connection;

public class Main {
    public static void main(String[] args) {
        // Récupère la connexion centralisée
        Connection conn = Data_base_Connection.getConnection();

        if (conn != null) {
            System.out.println("Connexion à PostgreSQL réussie !");
            // Lance la fenêtre de login
            LoginForm.showLoginForm(conn);
        } else {
            System.out.println("Connexion échouée !");
        }
    }
}