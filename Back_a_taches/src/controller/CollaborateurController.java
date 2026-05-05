package controller;

import entié.Collaborateur;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CollaborateurController {
    private Connection con;

    public CollaborateurController(Connection con) {
        this.con = con;
    }

    // AJOUTER
    public void ajouterCollaborateur(Collaborateur c) throws SQLException {
        String sql = "INSERT INTO collaborateur(nom_Collaborateur,email_Collaborateur,mdp_Collaborateur,id_Manager) VALUES (?,?,?,?)";
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setString(1, c.getNomCollaborateur());
        pst.setString(2, c.getEmailCollaborateur());
        pst.setString(3, c.getMdpCollaborateur());
        pst.setInt(4, c.getIdManager());
        pst.executeUpdate();
        pst.close();
    }

    // LISTER
    public List<Collaborateur> listerCollaborateurs() throws SQLException {
        List<Collaborateur> list = new ArrayList<>();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM collaborateur");
        while (rs.next()) {
            Collaborateur c = new Collaborateur(
                rs.getInt("id_Collaborateur"),
                rs.getString("nom_Collaborateur"),
                rs.getString("email_Collaborateur"),
                rs.getString("mdp_Collaborateur"),
                rs.getInt("id_Manager")
            );
            list.add(c);
        }
        rs.close();
        st.close();
        return list;
    }

    // MODIFIER
    public void modifierCollaborateur(Collaborateur c) throws SQLException {
        String sql = "UPDATE collaborateur SET nom_Collaborateur=?, email_Collaborateur=?, mdp_Collaborateur=?, id_Manager=? WHERE id_Collaborateur=?";
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setString(1, c.getNomCollaborateur());
        pst.setString(2, c.getEmailCollaborateur());
        pst.setString(3, c.getMdpCollaborateur());
        pst.setInt(4, c.getIdManager());
        pst.setInt(5, c.getIdCollaborateur());
        pst.executeUpdate();
        pst.close();
    }

    // SUPPRIMER
    public void supprimerCollaborateur(int id) throws SQLException {
        String sql = "DELETE FROM collaborateur WHERE id_Collaborateur=?";
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setInt(1, id);
        pst.executeUpdate();
        pst.close();
    }
}