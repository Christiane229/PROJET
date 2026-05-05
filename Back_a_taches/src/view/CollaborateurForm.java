package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import controller.Data_base_Connection;

public class CollaborateurForm extends JFrame {

    private JTextField tfId, tfNom, tfPrenom, tfEmail;
    private JTable tableCollaborateurs;
    private DefaultTableModel model;
    private Connection conn;

    public CollaborateurForm() {
        super("Gestion des Collaborateurs");
        initDB();
        initUI();
        chargerCollaborateurs();
    }

    private void initDB() {
        conn = Data_base_Connection.getConnection();
        if (conn == null) {
            JOptionPane.showMessageDialog(this, "Erreur de connexion à la DB !");
        }
    }

    private void initUI() {
        JPanel panel = new JPanel(new BorderLayout());
        getContentPane().add(panel);

        JPanel formPanel = new JPanel(new GridLayout(4,2,5,5));
        formPanel.setBorder(BorderFactory.createTitledBorder("Collaborateur"));

        formPanel.add(new JLabel("ID :"));
        tfId = new JTextField(); tfId.setEditable(false); formPanel.add(tfId);

        formPanel.add(new JLabel("Nom :"));
        tfNom = new JTextField(); formPanel.add(tfNom);

        formPanel.add(new JLabel("Prénom :"));
        tfPrenom = new JTextField(); formPanel.add(tfPrenom);

        formPanel.add(new JLabel("Email :"));
        tfEmail = new JTextField(); formPanel.add(tfEmail);

        panel.add(formPanel, BorderLayout.NORTH);

        model = new DefaultTableModel(new String[]{"ID","Nom","Prénom","Email"},0);
        tableCollaborateurs = new JTable(model);
        panel.add(new JScrollPane(tableCollaborateurs), BorderLayout.CENTER);

        JPanel btnPanel = new JPanel();
        JButton btnAjouter = new JButton("Ajouter");
        JButton btnModifier = new JButton("Modifier");
        JButton btnSupprimer = new JButton("Supprimer");

        btnPanel.add(btnAjouter); btnPanel.add(btnModifier); btnPanel.add(btnSupprimer);
        panel.add(btnPanel, BorderLayout.SOUTH);

        btnAjouter.addActionListener(e -> ajouterCollaborateur());
        btnModifier.addActionListener(e -> modifierCollaborateur());
        btnSupprimer.addActionListener(e -> supprimerCollaborateur());

        tableCollaborateurs.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int selected = tableCollaborateurs.getSelectedRow();
                if(selected>=0){
                    tfId.setText(model.getValueAt(selected,0).toString());
                    tfNom.setText(model.getValueAt(selected,1).toString());
                    tfPrenom.setText(model.getValueAt(selected,2).toString());
                    tfEmail.setText(model.getValueAt(selected,3).toString());
                }
            }
        });

        setSize(600,400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    private void chargerCollaborateurs() {
        model.setRowCount(0);
        try {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM collaborateur ORDER BY id_collaborateur");
            while(rs.next()){
                model.addRow(new Object[]{
                    rs.getInt("id_collaborateur"),
                    rs.getString("nom_collaborateur"),
                    rs.getString("prenom_collaborateur"),
                    rs.getString("email_collaborateur")
                });
            }
        } catch(SQLException e) {
            JOptionPane.showMessageDialog(this,"Erreur : "+e.getMessage());
        }
    }

    private void ajouterCollaborateur() {
        try {
            PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO collaborateur(nom_collaborateur,prenom_collaborateur,email_collaborateur) VALUES (?,?,?)"
            );
            ps.setString(1, tfNom.getText());
            ps.setString(2, tfPrenom.getText());
            ps.setString(3, tfEmail.getText());
            ps.executeUpdate();
            chargerCollaborateurs();
            clearForm();
        } catch(SQLException e) {
            JOptionPane.showMessageDialog(this,"Erreur ajout : "+e.getMessage());
        }
    }

    private void modifierCollaborateur() {
        if(tfId.getText().isEmpty()){
            JOptionPane.showMessageDialog(this,"Sélectionnez un collaborateur !");
            return;
        }
        try {
            PreparedStatement ps = conn.prepareStatement(
                "UPDATE collaborateur SET nom_collaborateur=?, prenom_collaborateur=?, email_collaborateur=? WHERE id_collaborateur=?"
            );
            ps.setString(1, tfNom.getText());
            ps.setString(2, tfPrenom.getText());
            ps.setString(3, tfEmail.getText());
            ps.setInt(4,Integer.parseInt(tfId.getText()));
            ps.executeUpdate();
            chargerCollaborateurs();
            clearForm();
        } catch(SQLException e) {
            JOptionPane.showMessageDialog(this,"Erreur modification : "+e.getMessage());
        }
    }

    private void supprimerCollaborateur() {
        if(tfId.getText().isEmpty()){
            JOptionPane.showMessageDialog(this,"Sélectionnez un collaborateur !");
            return;
        }
        try {
            PreparedStatement ps = conn.prepareStatement(
                "DELETE FROM collaborateur WHERE id_collaborateur=?"
            );
            ps.setInt(1,Integer.parseInt(tfId.getText()));
            ps.executeUpdate();
            chargerCollaborateurs();
            clearForm();
        } catch(SQLException e) {
            JOptionPane.showMessageDialog(this,"Erreur suppression : "+e.getMessage());
        }
    }

    private void clearForm(){
        tfId.setText(""); tfNom.setText(""); tfPrenom.setText(""); tfEmail.setText("");
    }
}