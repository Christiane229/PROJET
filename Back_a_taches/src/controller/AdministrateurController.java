package controller;

import entié.Administrateur;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AdministrateurController {
    private Connection con;

    public AdministrateurController(Connection con) {
        this.con = con;
    }

    // AJOUTER
    public void ajouterAdministrateur(Administrateur a) throws SQLException {
        String sql = "INSERT INTO administrateur(nom_Administrateur,email_Administrateur,mdp_Administrateur) VALUES (?,?,?)";
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setString(1, a.getNomAdministrateur());
        pst.setString(2, a.getEmailAdministrateur());
        pst.setString(3, a.getMdpAdministrateur());
        pst.executeUpdate();
        pst.close();
    }

    // LISTER
    public List<Administrateur> listerAdministrateurs() throws SQLException {
        List<Administrateur> list = new ArrayList<>();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM administrateur");
        while (rs.next()) {
            Administrateur a = new Administrateur(
                rs.getInt("id_Administrateur"),
                rs.getString("nom_Administrateur"),
                rs.getString("email_Administrateur"),
                rs.getString("mdp_Administrateur")
            );
            list.add(a);
        }
        rs.close();
        st.close();
        return list;
    }

    // MODIFIER
    public void modifierAdministrateur(Administrateur a) throws SQLException {
        String sql = "UPDATE administrateur SET nom_Administrateur=?, email_Administrateur=?, mdp_Administrateur=? WHERE id_Administrateur=?";
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setString(1, a.getNomAdministrateur());
        pst.setString(2, a.getEmailAdministrateur());
        pst.setString(3, a.getMdpAdministrateur());
        pst.setInt(4, a.getIdAdministrateur());
        pst.executeUpdate();
        pst.close();
    }

    // SUPPRIMER
    public void supprimerAdministrateur(int id) throws SQLException {
        String sql = "DELETE FROM administrateur WHERE id_Administrateur=?";
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setInt(1, id);
        pst.executeUpdate();
        pst.close();
    }
}