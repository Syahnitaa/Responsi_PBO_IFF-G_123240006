package DAO;

import Config.DatabaseConnection;
import Model.Kendaraan;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class KendaraanDAO {
    
    public List<Kendaraan> getAllKendaraan() {
        List<Kendaraan> list = new ArrayList<>();
        String sql = "SELECT * FROM kendaraan";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Kendaraan k = new Kendaraan();
                k.setId(rs.getInt("id"));
                k.setPlatNomor(rs.getString("plat_nomor"));
                k.setJenis(rs.getString("jenis"));
                k.setMerk(rs.getString("merk"));
                list.add(k);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
    
    public void addKendaraan(Kendaraan k) {
        String sql = "INSERT INTO kendaraan (plat_nomor, jenis, merk) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, k.getPlatNomor());
            stmt.setString(2, k.getJenis());
            stmt.setString(3, k.getMerk());
            stmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
    
    public void updateKendaraan(Kendaraan k) {
        String sql = "UPDATE kendaraan SET plat_nomor=?, jenis=?, merk=? WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, k.getPlatNomor());
            stmt.setString(2, k.getJenis());
            stmt.setString(3, k.getMerk());
            stmt.setInt(4, k.getId());
            stmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
    
    public void deleteKendaraan(int id) {
        String sql = "DELETE FROM kendaraan WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
    
    public List<Kendaraan> searchKendaraan(String keyword) {
        List<Kendaraan> list = new ArrayList<>();
        String sql = "SELECT * FROM kendaraan WHERE plat_nomor LIKE ? OR merk LIKE ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            String like = "%" + keyword + "%";
            stmt.setString(1, like);
            stmt.setString(2, like);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Kendaraan k = new Kendaraan();
                k.setId(rs.getInt("id"));
                k.setPlatNomor(rs.getString("plat_nomor"));
                k.setJenis(rs.getString("jenis"));
                k.setMerk(rs.getString("merk"));
                list.add(k);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
}