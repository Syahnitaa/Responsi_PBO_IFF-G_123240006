package DAO;

import Config.DatabaseConnection;
import Model.Sopir;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SopirDAO {
    
    public List<Sopir> getAllSopir() {
        List<Sopir> list = new ArrayList<>();
        String sql = "SELECT * FROM sopir";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Sopir s = new Sopir();
                s.setId(rs.getInt("id"));
                s.setNama(rs.getString("nama"));
                s.setNoSim(rs.getString("no_sim"));
                s.setNoHp(rs.getString("no_hp"));
                list.add(s);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
    
    public void addSopir(Sopir s) {
        String sql = "INSERT INTO sopir (nama, no_sim, no_hp) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, s.getNama());
            stmt.setString(2, s.getNoSim());
            stmt.setString(3, s.getNoHp());
            stmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
    
    public void updateSopir(Sopir s) {
        String sql = "UPDATE sopir SET nama=?, no_sim=?, no_hp=? WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, s.getNama());
            stmt.setString(2, s.getNoSim());
            stmt.setString(3, s.getNoHp());
            stmt.setInt(4, s.getId());
            stmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
    
    public void deleteSopir(int id) {
        String sql = "DELETE FROM sopir WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
    
    public List<Sopir> searchSopir(String keyword) {
        List<Sopir> list = new ArrayList<>();
        String sql = "SELECT * FROM sopir WHERE nama LIKE ? OR no_sim LIKE ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            String like = "%" + keyword + "%";
            stmt.setString(1, like);
            stmt.setString(2, like);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Sopir s = new Sopir();
                s.setId(rs.getInt("id"));
                s.setNama(rs.getString("nama"));
                s.setNoSim(rs.getString("no_sim"));
                s.setNoHp(rs.getString("no_hp"));
                list.add(s);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
}