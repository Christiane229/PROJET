package controller;

import entié.Tache;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TacheController {

    private Connection con;

    public TacheController(Connection con) {
        this.con = con;
    }

    // AJOUTER UNE TÂCHE
    public void ajouterTache(Tache t) throws SQLException {
        String sql = "INSERT INTO tache(nom_Tache, description, id_Collaborateur, id_Manager) VALUES (?, ?, ?, ?)";
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setString(1, t.getNomTache());
        pst.setString(2, t.getDescription());
        pst.setInt(3, t.getIdCollaborateur());
        pst.setInt(4, t.getIdManager());
        pst.executeUpdate();
        pst.close();
    }

    // LISTER TOUTES LES TÂCHES
    public List<Tache> listerTaches() throws SQLException {
        List<Tache> list = new ArrayList<>();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM tache");
        while (rs.next()) {
            list.add(new Tache(
                rs.getInt("id_Tache"),
                rs.getString("nom_Tache"),
                rs.getString("description"),
                rs.getInt("id_Collaborateur"),
                rs.getInt("id_Manager")
            ));
        }
        rs.close();
        st.close();
        return list;
    }

    // LISTER LES TÂCHES D’UN COLLABORATEUR SPÉCIFIQUE
    public List<Tache> listerTachesParCollaborateur(int idCollaborateur) throws SQLException {
        List<Tache> list = new ArrayList<>();
        String sql = "SELECT * FROM tache WHERE id_Collaborateur = ?";
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setInt(1, idCollaborateur);
        ResultSet rs = pst.executeQuery();
        while(rs.next()){
            list.add(new Tache(
                rs.getInt("id_Tache"),
                rs.getString("nom_Tache"),
                rs.getString("description"),
                rs.getInt("id_Collaborateur"),
                rs.getInt("id_Manager")
            ));
        }
        rs.close();
        pst.close();
        return list;
    }

    // MODIFIER UNE TÂCHE
    public void modifierTache(Tache t) throws SQLException {
        String sql = "UPDATE tache SET nom_Tache=?, description=?, id_Collaborateur=?, id_Manager=? WHERE id_Tache=?";
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setString(1, t.getNomTache());
        pst.setString(2, t.getDescription());
        pst.setInt(3, t.getIdCollaborateur());
        pst.setInt(4, t.getIdManager());
        pst.setInt(5, t.getIdTache());
        pst.executeUpdate();
        pst.close();
    }

    // SUPPRIMER UNE TÂCHE
    public void supprimerTache(int id) throws SQLException {
        String sql = "DELETE FROM tache WHERE id_Tache=?";
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setInt(1, id);
        pst.executeUpdate();
        pst.close();
    }
}