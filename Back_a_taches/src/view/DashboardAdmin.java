package view;

import javax.swing.*;
import java.awt.*;

public class DashboardAdmin extends JFrame {

    public DashboardAdmin() {

        setTitle("Tableau de bord - Administrateur");
        setSize(500,400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6,1,10,10));

        JLabel titre = new JLabel("Dashboard Administrateur", SwingConstants.CENTER);
        titre.setFont(new Font("Arial", Font.BOLD, 20));

        // Boutons
        JButton btnManager = new JButton("Gérer Managers");
        JButton btnCollab = new JButton("Gérer Collaborateurs");
        JButton btnTache = new JButton("Gérer Tâches");
        JButton btnStats = new JButton("Statistiques");
        JButton btnLogout = new JButton("Déconnexion");

        // Actions des boutons
        btnManager.addActionListener(e -> {
            ManagerForm mf = new ManagerForm();
            mf.setVisible(true);
        });

        btnCollab.addActionListener(e -> {
            CollaborateurForm cf = new CollaborateurForm();
            cf.setVisible(true);
        });

        btnTache.addActionListener(e -> {
            TacheForm tf = new TacheForm();
            tf.setVisible(true);
        });

        btnStats.addActionListener(e -> {
            StatsForm sf = new StatsForm();
            sf.setVisible(true);
        });

        btnLogout.addActionListener(e -> {
            dispose(); // ferme le dashboard
        });

        // Ajout au panel
        panel.add(titre);
        panel.add(btnManager);
        panel.add(btnCollab);
        panel.add(btnTache);
        panel.add(btnStats);
        panel.add(btnLogout);

        add(panel);

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DashboardAdmin().setVisible(true));
    }
}