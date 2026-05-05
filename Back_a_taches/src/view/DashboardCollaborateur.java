package view;

import controller.TacheController;
import entié.Tache;
import controller.Data_base_Connection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class DashboardCollaborateur extends JFrame {

    private int idCollaborateur;
    private String nomCollaborateur;
    private JTable tableTaches;
    private DefaultTableModel model;
    private TacheController tacheCtrl;
    private JButton btnAjouter, btnVoirDescription;

    public DashboardCollaborateur(int idCollaborateur, String nomCollaborateur, boolean isNew) {
        this.idCollaborateur = idCollaborateur;
        this.nomCollaborateur = nomCollaborateur;

        Connection conn = Data_base_Connection.getConnection();
        tacheCtrl = new TacheController(conn);

        setTitle("Dashboard Collaborateur - " + nomCollaborateur);
        setSize(900, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // TITRE
        JLabel lblTitre = new JLabel("Bienvenue " + nomCollaborateur, SwingConstants.CENTER);
        lblTitre.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitre.setForeground(new Color(50, 50, 120));
        lblTitre.setBorder(BorderFactory.createEmptyBorder(10,0,10,0));
        add(lblTitre, BorderLayout.NORTH);

        // TABLEAU TÂCHES
        model = new DefaultTableModel(new String[]{"ID", "Nom Tâche"}, 0) {
            public boolean isCellEditable(int row, int col) { return false; }
        };
        tableTaches = new JTable(model);
        tableTaches.setRowHeight(25);
        tableTaches.setSelectionBackground(new Color(135, 206, 250));
        tableTaches.setFont(new Font("Arial", Font.PLAIN, 14));
        add(new JScrollPane(tableTaches), BorderLayout.CENTER);

        // PANEL BOUTONS
        JPanel panelBtns = new JPanel();
        panelBtns.setBackground(new Color(220, 245, 220));
        btnAjouter = new JButton("Ajouter Tâche");
        btnAjouter.setBackground(new Color(60, 180, 75));
        btnAjouter.setForeground(Color.WHITE);
        btnAjouter.setFocusPainted(false);

        btnVoirDescription = new JButton("Voir Description");
        btnVoirDescription.setBackground(new Color(70, 130, 180));
        btnVoirDescription.setForeground(Color.WHITE);
        btnVoirDescription.setFocusPainted(false);

        panelBtns.add(btnAjouter);
        panelBtns.add(btnVoirDescription);
        add(panelBtns, BorderLayout.SOUTH);

        // ACTIONS BOUTONS
        btnAjouter.addActionListener(e -> ajouterTache());
        btnVoirDescription.addActionListener(e -> voirDescription());

        chargerTaches();

        if (isNew) {
            JOptionPane.showMessageDialog(this,
                    "Bienvenue dans votre espace collaborateur !\nVous pouvez ajouter vos premières tâches.");
        }

        getContentPane().setBackground(new Color(200, 255, 200));
        setVisible(true);
    }

    private void chargerTaches() {
        model.setRowCount(0);
        try {
            List<Tache> taches = tacheCtrl.listerTachesParCollaborateur(idCollaborateur);
            for (Tache t : taches) {
                model.addRow(new Object[]{t.getIdTache(), t.getNomTache()});
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erreur lors du chargement des tâches : " + e.getMessage());
        }
    }

    private void ajouterTache() {
        String nom = JOptionPane.showInputDialog(this, "Nom de la tâche :");
        if (nom == null || nom.trim().isEmpty()) return;
        String desc = JOptionPane.showInputDialog(this, "Description de la tâche :");
        if (desc == null) desc = "";

        Tache t = new Tache(0, nom, desc, idCollaborateur, 0);
        try {
            tacheCtrl.ajouterTache(t);
            chargerTaches();
            JOptionPane.showMessageDialog(this, "Tâche ajoutée !");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erreur lors de l'ajout : " + ex.getMessage());
        }
    }

    private void voirDescription() {
        int row = tableTaches.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Sélectionnez une tâche !");
            return;
        }
        int idTache = (int) model.getValueAt(row, 0);
        try {
            List<Tache> taches = tacheCtrl.listerTachesParCollaborateur(idCollaborateur);
            for (Tache t : taches) {
                if (t.getIdTache() == idTache) {
                    JOptionPane.showMessageDialog(this,
                            "Nom : " + t.getNomTache() + "\nDescription : " + t.getDescription());
                    break;
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erreur : " + ex.getMessage());
        }
    }
}