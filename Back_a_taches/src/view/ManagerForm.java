package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import controller.Data_base_Connection;

public class ManagerForm extends JFrame {

    // Champs pour les informations du manager
    private JTextField tfId, tfNom, tfEmail;
    private JTable tableManagers;
    private DefaultTableModel model;

    // Connexion à la base de données
    private Connection conn;

    public ManagerForm() {
        super("Gestion des Managers");
        initDB();
        initUI();
        chargerManagers();
    }

    private void initDB() {
        conn = Data_base_Connection.getConnection();
        if (conn == null) {
            JOptionPane.showMessageDialog(this, "Erreur de connexion à la DB !");
        }
    }

    private void initUI() {
        // Panneau principal
        JPanel panel = new JPanel(new BorderLayout());
        getContentPane().add(panel);

        // Formulaire
        JPanel formPanel = new JPanel(new GridLayout(3, 2, 5, 5));
        formPanel.setBorder(BorderFactory.createTitledBorder("Manager"));

        formPanel.add(new JLabel("ID :"));
        tfId = new JTextField();
        tfId.setEditable(false);
        formPanel.add(tfId);

        formPanel.add(new JLabel("Nom :"));
        tfNom = new JTextField();
        formPanel.add(tfNom);

        formPanel.add(new JLabel("Email :"));
        tfEmail = new JTextField();
        formPanel.add(tfEmail);

        panel.add(formPanel, BorderLayout.NORTH);

        // Tableau
        model = new DefaultTableModel(new String[]{"ID", "Nom", "Email"}, 0);
        tableManagers = new JTable(model);
        panel.add(new JScrollPane(tableManagers), BorderLayout.CENTER);

        // Boutons
        JPanel btnPanel = new JPanel();
        JButton btnAjouter = new JButton("Ajouter");
        JButton btnModifier = new JButton("Modifier");
        JButton btnSupprimer = new JButton("Supprimer");

        btnPanel.add(btnAjouter);
        btnPanel.add(btnModifier);
        btnPanel.add(btnSupprimer);

        panel.add(btnPanel, BorderLayout.SOUTH);

        // Actions des boutons
        btnAjouter.addActionListener(e -> ajouterManager());
        btnModifier.addActionListener(e -> modifierManager());
        btnSupprimer.addActionListener(e -> supprimerManager());

        // Clic sur une ligne pour remplir le formulaire
        tableManagers.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int selected = tableManagers.getSelectedRow();
                if (selected >= 0) {
                    tfId.setText(model.getValueAt(selected, 0).toString());
                    tfNom.setText(model.getValueAt(selected, 1).toString());
                    tfEmail.setText(model.getValueAt(selected, 2).toString());
                }
            }
        });

        setSize(600, 350);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    private void chargerManagers() {
        model.setRowCount(0); // vide le tableau
        try {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM manager ORDER BY id_manager");
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id_manager"),
                    rs.getString("nom_manager"),
                    rs.getString("email_manager")
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erreur lors du chargement : " + e.getMessage());
        }
    }

    private void ajouterManager() {
        try {
            PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO manager(nom_manager, email_manager) VALUES (?, ?)"
            );
            ps.setString(1, tfNom.getText());
            ps.setString(2, tfEmail.getText());
            ps.executeUpdate();
            chargerManagers();
            clearForm();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erreur lors de l'ajout : " + e.getMessage());
        }
    }

    private void modifierManager() {
        if (tfId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Sélectionnez un manager à modifier.");
            return;
        }
        try {
            PreparedStatement ps = conn.prepareStatement(
                "UPDATE manager SET nom_manager=?, email_manager=? WHERE id_manager=?"
            );
            ps.setString(1, tfNom.getText());
            ps.setString(2, tfEmail.getText());
            ps.setInt(3, Integer.parseInt(tfId.getText()));
            ps.executeUpdate();
            chargerManagers();
            clearForm();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erreur lors de la modification : " + e.getMessage());
        }
    }

    private void supprimerManager() {
        if (tfId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Sélectionnez un manager à supprimer.");
            return;
        }
        try {
            PreparedStatement ps = conn.prepareStatement(
                "DELETE FROM manager WHERE id_manager=?"
            );
            ps.setInt(1, Integer.parseInt(tfId.getText()));
            ps.executeUpdate();
            chargerManagers();
            clearForm();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erreur lors de la suppression : " + e.getMessage());
        }
    }

    private void clearForm() {
        tfId.setText("");
        tfNom.setText("");
        tfEmail.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ManagerForm().setVisible(true));
    }
}