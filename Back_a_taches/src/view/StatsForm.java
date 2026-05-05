package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import controller.Data_base_Connection;

public class StatsForm extends JFrame {

    private Connection conn;

    private JTable tableManagers;
    private JTable tableCollaborateurs;
    private JTable tableTaches;

    private DefaultTableModel modelManagers;
    private DefaultTableModel modelCollaborateurs;
    private DefaultTableModel modelTaches;

    public StatsForm() {
        super("Statistiques");
        initDB();
        initUI();
        chargerStats();
    }

    private void initDB() {
        conn = Data_base_Connection.getConnection();
        if (conn == null) {
            JOptionPane.showMessageDialog(this, "Erreur de connexion à la DB !");
        }
    }

    private void initUI() {
        JTabbedPane tabbedPane = new JTabbedPane();

        // Managers
        modelManagers = new DefaultTableModel(new String[]{"ID","Nom","Prénom","Email"},0);
        tableManagers = new JTable(modelManagers);
        tabbedPane.addTab("Managers", new JScrollPane(tableManagers));

        // Collaborateurs
        modelCollaborateurs = new DefaultTableModel(new String[]{"ID","Nom","Prénom","Email"},0);
        tableCollaborateurs = new JTable(modelCollaborateurs);
        tabbedPane.addTab("Collaborateurs", new JScrollPane(tableCollaborateurs));

        // Tâches
        modelTaches = new DefaultTableModel(new String[]{"ID","Nom","Description","ID Collab","ID Manager"},0);
        tableTaches = new JTable(modelTaches);
        tabbedPane.addTab("Tâches", new JScrollPane(tableTaches));

        add(tabbedPane);

        setSize(800,500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    private void chargerStats() {
        chargerManagers();
        chargerCollaborateurs();
        chargerTaches();
    }

    private void chargerManagers() {
        modelManagers.setRowCount(0);
        try {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM manager ORDER BY id_manager");
            while(rs.next()) {
                modelManagers.addRow(new Object[]{
                    rs.getInt("id_manager"),
                    rs.getString("nom_manager"),
                    rs.getString("prenom_manager"),
                    rs.getString("email_manager")
                });
            }
        } catch(SQLException e) {
            JOptionPane.showMessageDialog(this,"Erreur managers : "+e.getMessage());
        }
    }

    private void chargerCollaborateurs() {
        modelCollaborateurs.setRowCount(0);
        try {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM collaborateur ORDER BY id_collaborateur");
            while(rs.next()) {
                modelCollaborateurs.addRow(new Object[]{
                    rs.getInt("id_collaborateur"),
                    rs.getString("nom_collaborateur"),
                    rs.getString("prenom_collaborateur"),
                    rs.getString("email_collaborateur")
                });
            }
        } catch(SQLException e) {
            JOptionPane.showMessageDialog(this,"Erreur collaborateurs : "+e.getMessage());
        }
    }

    private void chargerTaches() {
        modelTaches.setRowCount(0);
        try {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM tache ORDER BY id_tache");
            while(rs.next()) {
                modelTaches.addRow(new Object[]{
                    rs.getInt("id_tache"),
                    rs.getString("nom_tache"),
                    rs.getString("description"),
                    rs.getInt("id_collaborateur"),
                    rs.getInt("id_manager")
                });
            }
        } catch(SQLException e) {
            JOptionPane.showMessageDialog(this,"Erreur tâches : "+e.getMessage());
        }
    }
}