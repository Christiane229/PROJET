package view;

import controller.AdministrateurController;
import controller.ManagerController;
import controller.CollaborateurController;
import entié.Administrateur;
import entié.Manager;
import entié.Collaborateur;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class LoginForm extends JFrame {

    private JTextField emailField;
    private JPasswordField passwordField;
    private JComboBox<String> roleCombo;
    private JButton loginButton, createButton;
    private JPanel panel;
    private Connection con;

    private AdministrateurController adminCtrl;
    private ManagerController managerCtrl;
    private CollaborateurController collabCtrl;

    public LoginForm(Connection con) {
        this.con = con;
        adminCtrl = new AdministrateurController(con);
        managerCtrl = new ManagerController(con);
        collabCtrl = new CollaborateurController(con);
        initUI();
    }

    private void initUI() {
        setTitle("Back à Tâches - Connexion");
        setSize(500, 320);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        panel = new JPanel(new GridLayout(6, 2, 15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.setBackground(new Color(220, 240, 255));

        JLabel titleLabel = new JLabel("Connexion à Back à Tâches", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(titleLabel);
        panel.add(new JLabel());

        JLabel emailLabel = new JLabel("Email:");
        panel.add(emailLabel);
        emailField = new JTextField();
        panel.add(emailField);

        JLabel passwordLabel = new JLabel("Mot de passe:");
        panel.add(passwordLabel);
        passwordField = new JPasswordField();
        panel.add(passwordField);

        JLabel roleLabel = new JLabel("Rôle:");
        panel.add(roleLabel);
        roleCombo = new JComboBox<>(new String[]{"Administrateur", "Manager", "Collaborateur"});
        panel.add(roleCombo);

        panel.add(new JLabel());
        loginButton = new JButton("Se connecter");
        loginButton.setBackground(new Color(70, 130, 180));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);
        panel.add(loginButton);

        panel.add(new JLabel());
        createButton = new JButton("Créer un compte");
        createButton.setBackground(new Color(60, 180, 75));
        createButton.setForeground(Color.WHITE);
        createButton.setFocusPainted(false);
        panel.add(createButton);

        add(panel);

        loginButton.addActionListener(e -> handleLogin());
        createButton.addActionListener(e -> handleCreate());
    }

    private void handleLogin() {
        String email = emailField.getText().trim();
        String password = new String(passwordField.getPassword());
        String role = (String) roleCombo.getSelectedItem();

        if(email.isEmpty() || password.isEmpty()){
            JOptionPane.showMessageDialog(this, "Veuillez remplir Email et Mot de passe !");
            return;
        }

        try {
            switch(role){
                case "Administrateur":
                    List<Administrateur> admins = adminCtrl.listerAdministrateurs();
                    boolean foundAdmin = admins.stream()
                            .anyMatch(a -> a.getEmailAdministrateur().equals(email) && a.getMdpAdministrateur().equals(password));
                    if(foundAdmin){
                        new DashboardAdmin();
                        dispose();
                    } else {
                        JOptionPane.showMessageDialog(this,"Administrateur non trouvé ou mot de passe incorrect !");
                    }
                    break;

                case "Manager":
                    List<Manager> managers = managerCtrl.listerManagers();
                    Manager m = managers.stream().filter(x -> x.getEmailManager().equals(email)).findFirst().orElse(null);
                    if(m != null){
                        if(m.getMdpManager().equals(password)){
                            new DashboardManager(m.getIdManager(), m.getNomManager());
                            dispose();
                        } else {
                            JOptionPane.showMessageDialog(this,"Mot de passe incorrect !");
                        }
                    } else {
                        JOptionPane.showMessageDialog(this,"Manager non trouvé ! Contactez l'administrateur.");
                    }
                    break;

                case "Collaborateur":
                    List<Collaborateur> collabs = collabCtrl.listerCollaborateurs();
                    Collaborateur c = collabs.stream().filter(x -> x.getEmailCollaborateur().equals(email)).findFirst().orElse(null);
                    if(c != null){
                        if(c.getMdpCollaborateur().equals(password)){
                            new DashboardCollaborateur(c.getIdCollaborateur(), c.getNomCollaborateur(), false);
                            dispose();
                        } else {
                            JOptionPane.showMessageDialog(this,"Mot de passe incorrect !");
                        }
                    } else {
                        JOptionPane.showMessageDialog(this,"Collaborateur non trouvé. Vous pouvez créer un compte.");
                    }
                    break;
            }
        } catch(SQLException ex){
            ex.printStackTrace();
        }
    }

    private void handleCreate(){
        String email = emailField.getText().trim();
        String password = new String(passwordField.getPassword());
        String role = (String) roleCombo.getSelectedItem();

        if(email.isEmpty() || password.isEmpty()){
            JOptionPane.showMessageDialog(this,"Veuillez remplir Email et Mot de passe !");
            return;
        }

        try {
            if(!role.equals("Collaborateur")){
                JOptionPane.showMessageDialog(this,"Seuls les collaborateurs peuvent créer un compte ici !");
                return;
            }

            List<Collaborateur> collabs = collabCtrl.listerCollaborateurs();
            boolean exists = collabs.stream().anyMatch(x -> x.getEmailCollaborateur().equals(email));
            if(exists){
                JOptionPane.showMessageDialog(this,"Ce collaborateur existe déjà !");
                return;
            }

            // Vérifier qu'il y a au moins un manager
            List<Manager> managers = managerCtrl.listerManagers();
            if(managers.isEmpty()){
                JOptionPane.showMessageDialog(this,"Aucun manager existant, impossible de créer un collaborateur !");
                return;
            }

            String name = JOptionPane.showInputDialog(this,"Entrez le nom complet du collaborateur :");
            Collaborateur newCollab = new Collaborateur(0, name, email, password, managers.get(0).getIdManager());
            collabCtrl.ajouterCollaborateur(newCollab);

            JOptionPane.showMessageDialog(this,"Compte collaborateur créé avec succès !");

            // Ouvre le dashboard spécial nouveau collaborateur
            new DashboardCollaborateur(newCollab.getIdCollaborateur(), newCollab.getNomCollaborateur(), true);
            dispose();

        } catch(SQLException ex){
            ex.printStackTrace();
        }
    }

    public static void showLoginForm(Connection con){
        SwingUtilities.invokeLater(() -> new LoginForm(con).setVisible(true));
    }
}