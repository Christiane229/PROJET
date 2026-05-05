package controller;

import entié.Manager;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ManagerController {
    private Connection con;

    public ManagerController(Connection con) {
        this.con = con;
    }

    public void ajouterManager(Manager m) throws SQLException {
        String sql = "INSERT INTO manager(nom_Manager,email_Manager,mdp_Manager) VALUES (?,?,?)";
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setString(1, m.getNomManager());
        pst.setString(2, m.getEmailManager());
        pst.setString(3, m.getMdpManager());
        pst.executeUpdate();
        pst.close();
    }

    public List<Manager> listerManagers() throws SQLException {
        List<Manager> list = new ArrayList<>();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM manager");
        while (rs.next()) {
            Manager m = new Manager(
                rs.getInt("id_Manager"),
                rs.getString("nom_Manager"),
                rs.getString("email_Manager"),
                rs.getString("mdp_Manager")
            );
            list.add(m);
        }
        rs.close();
        st.close();
        return list;
    }

    public void modifierManager(Manager m) throws SQLException {
        String sql = "UPDATE manager SET nom_Manager=?, email_Manager=?, mdp_Manager=? WHERE id_Manager=?";
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setString(1, m.getNomManager());
        pst.setString(2, m.getEmailManager());
        pst.setString(3, m.getMdpManager());
        pst.setInt(4, m.getIdManager());
        pst.executeUpdate();
        pst.close();
    }

    public void supprimerManager(int id) throws SQLException {
        String sql = "DELETE FROM manager WHERE id_Manager=?";
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setInt(1, id);
        pst.executeUpdate();
        pst.close();
    }
}