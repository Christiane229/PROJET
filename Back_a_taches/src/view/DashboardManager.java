
package view;

import view.LoginForm;
import controller.Data_base_Connection;
import controller.CollaborateurController;
import entié.Collaborateur;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DashboardManager extends JFrame {

    private JTable tableCollaborateurs;
    private DefaultTableModel model;
    private Connection conn;
    private int idManager;
    private String nomManager;

    private CollaborateurController collabCtrl;

    public DashboardManager(int idManager, String nomManager) {

        this.idManager = idManager;
        this.nomManager = nomManager;

        // Connexion centralisée
        conn = Data_base_Connection.getConnection();
        collabCtrl = new CollaborateurController(conn);

        setTitle("Gestion des Collaborateurs - Manager");
        setSize(1000, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // ===== BARRE LATÉRALE =====
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new GridLayout(6,1,10,10));
        sidebar.setBackground(new Color(30,30,30));
        sidebar.setPreferredSize(new Dimension(220,0));

        JLabel logo = new JLabel("TASK MANAGER",SwingConstants.CENTER);
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Arial",Font.BOLD,18));

        JButton btnDashboard = new JButton("Dashboard");
        JButton btnMesCollaborateurs = new JButton("Mes Collaborateurs");
        JButton btnRefresh = new JButton("Actualiser");
        JButton btnLogout = new JButton("Déconnexion");

        sidebar.add(logo);
        sidebar.add(btnDashboard);
        sidebar.add(btnMesCollaborateurs);
        sidebar.add(btnRefresh);
        sidebar.add(btnLogout);

        add(sidebar, BorderLayout.WEST);

        // ===== HAUT =====
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        JLabel welcome = new JLabel("Bienvenue : " + nomManager);
        welcome.setFont(new Font("Arial",Font.BOLD,16));

        topPanel.add(welcome,BorderLayout.WEST);
        add(topPanel,BorderLayout.NORTH);

        // ===== TABLEAU DES COLLABORATEURS =====
        model = new DefaultTableModel(
                new String[]{"ID","Nom","Email"},0
        );

        tableCollaborateurs = new JTable(model);
        JScrollPane scroll = new JScrollPane(tableCollaborateurs);

        add(scroll, BorderLayout.CENTER);

        // ===== ACTIONS =====
        btnMesCollaborateurs.addActionListener(e -> chargerCollaborateurs());
        btnRefresh.addActionListener(e -> chargerCollaborateurs());

        btnLogout.addActionListener(e -> {
            dispose();
            LoginForm.showLoginForm(conn); // retourne au login
        });

        // Charger collaborateurs au démarrage
        chargerCollaborateurs();

        setVisible(true);
    }

    // ===== MÉTHODE POUR CHARGER LES COLLABORATEURS DU MANAGER =====
    private void chargerCollaborateurs() {

        model.setRowCount(0); // vide le tableau

        try {

            String sql = """
                SELECT id_collaborateur, nom_collaborateur, email_collaborateur
                FROM collaborateur
                WHERE id_manager = ?
            """;

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, idManager);

            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                model.addRow(new Object[]{
                        rs.getInt("id_collaborateur"),
                        rs.getString("nom_collaborateur"),
                        rs.getString("email_collaborateur")
                });
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erreur lors du chargement des collaborateurs : " + e.getMessage());
            e.printStackTrace();
        }
    }
}