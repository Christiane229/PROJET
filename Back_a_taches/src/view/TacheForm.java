package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import controller.Data_base_Connection;

public class TacheForm extends JFrame {

    private JTextField tfId, tfNom, tfDescription, tfIdCollab, tfIdManager;
    private JTable tableTaches;
    private DefaultTableModel model;
    private Connection conn;

    public TacheForm() {
        super("Gestion des Tâches");
        initDB();
        initUI();
        chargerTaches();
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

        JPanel formPanel = new JPanel(new GridLayout(5,2,5,5));
        formPanel.setBorder(BorderFactory.createTitledBorder("Tâche"));

        formPanel.add(new JLabel("ID :"));
        tfId = new JTextField(); tfId.setEditable(false); formPanel.add(tfId);

        formPanel.add(new JLabel("Nom Tâche :"));
        tfNom = new JTextField(); formPanel.add(tfNom);

        formPanel.add(new JLabel("Description :"));
        tfDescription = new JTextField(); formPanel.add(tfDescription);

        formPanel.add(new JLabel("ID Collaborateur :"));
        tfIdCollab = new JTextField(); formPanel.add(tfIdCollab);

        formPanel.add(new JLabel("ID Manager :"));
        tfIdManager = new JTextField(); formPanel.add(tfIdManager);

        panel.add(formPanel, BorderLayout.NORTH);

        model = new DefaultTableModel(new String[]{"ID","Nom","Description","ID Collab","ID Manager"},0);
        tableTaches = new JTable(model);
        panel.add(new JScrollPane(tableTaches), BorderLayout.CENTER);

        JPanel btnPanel = new JPanel();
        JButton btnAjouter = new JButton("Ajouter");
        JButton btnModifier = new JButton("Modifier");
        JButton btnSupprimer = new JButton("Supprimer");

        btnPanel.add(btnAjouter); btnPanel.add(btnModifier); btnPanel.add(btnSupprimer);
        panel.add(btnPanel, BorderLayout.SOUTH);

        btnAjouter.addActionListener(e -> ajouterTache());
        btnModifier.addActionListener(e -> modifierTache());
        btnSupprimer.addActionListener(e -> supprimerTache());

        tableTaches.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int selected = tableTaches.getSelectedRow();
                if(selected>=0){
                    tfId.setText(model.getValueAt(selected,0).toString());
                    tfNom.setText(model.getValueAt(selected,1).toString());
                    tfDescription.setText(model.getValueAt(selected,2).toString());
                    tfIdCollab.setText(model.getValueAt(selected,3).toString());
                    tfIdManager.setText(model.getValueAt(selected,4).toString());
                }
            }
        });

        setSize(700,400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    private void chargerTaches() {
        model.setRowCount(0);
        try {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM tache ORDER BY id_tache");
            while(rs.next()){
                model.addRow(new Object[]{
                    rs.getInt("id_tache"),
                    rs.getString("nom_tache"),
                    rs.getString("description"),
                    rs.getInt("id_collaborateur"),
                    rs.getInt("id_manager")
                });
            }
        } catch(SQLException e) {
            JOptionPane.showMessageDialog(this,"Erreur : "+e.getMessage());
        }
    }

    private void ajouterTache() {
        try {
            PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO tache(nom_tache,description,id_collaborateur,id_manager) VALUES (?,?,?,?)"
            );
            ps.setString(1, tfNom.getText());
            ps.setString(2, tfDescription.getText());
            ps.setInt(3,Integer.parseInt(tfIdCollab.getText()));
            ps.setInt(4,Integer.parseInt(tfIdManager.getText()));
            ps.executeUpdate();
            chargerTaches();
            clearForm();
        } catch(SQLException e) {
            JOptionPane.showMessageDialog(this,"Erreur ajout : "+e.getMessage());
        }
    }

    private void modifierTache() {
        if(tfId.getText().isEmpty()){
            JOptionPane.showMessageDialog(this,"Sélectionnez une tâche !");
            return;
        }
        try {
            PreparedStatement ps = conn.prepareStatement(
                "UPDATE tache SET nom_tache=?, description=?, id_collaborateur=?, id_manager=? WHERE id_tache=?"
            );
            ps.setString(1, tfNom.getText());
            ps.setString(2, tfDescription.getText());
            ps.setInt(3,Integer.parseInt(tfIdCollab.getText()));
            ps.setInt(4,Integer.parseInt(tfIdManager.getText()));
            ps.setInt(5,Integer.parseInt(tfId.getText()));
            ps.executeUpdate();
            chargerTaches();
            clearForm();
        } catch(SQLException e) {
            JOptionPane.showMessageDialog(this,"Erreur modification : "+e.getMessage());
        }
    }

    private void supprimerTache() {
        if(tfId.getText().isEmpty()){
            JOptionPane.showMessageDialog(this,"Sélectionnez une tâche !");
            return;
        }
        try {
            PreparedStatement ps = conn.prepareStatement(
                "DELETE FROM tache WHERE id_tache=?"
            );
            ps.setInt(1,Integer.parseInt(tfId.getText()));
            ps.executeUpdate();
            chargerTaches();
            clearForm();
        } catch(SQLException e) {
            JOptionPane.showMessageDialog(this,"Erreur suppression : "+e.getMessage());
        }
    }

    private void clearForm(){
        tfId.setText(""); tfNom.setText(""); tfDescription.setText("");
        tfIdCollab.setText(""); tfIdManager.setText("");
    }
}