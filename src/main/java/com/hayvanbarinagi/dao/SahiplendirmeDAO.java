package com.hayvanbarinagi.dao;

import com.hayvanbarinagi.database.DatabaseManager;
import com.hayvanbarinagi.model.Sahiplendirme;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Sahiplendirme Data Access Object sınıfı
 */
public class SahiplendirmeDAO {
    private Connection connection;

    public SahiplendirmeDAO() {
        this.connection = DatabaseManager.getInstance().getConnection();
    }

    public void ekle(Sahiplendirme sahiplendirme) throws SQLException {
        String sql = """
            INSERT INTO sahiplendirmeler (hayvan_id, sahip_adi, sahip_soyadi, telefon, 
                                        email, adres, sahiplendirme_tarihi, notlar, 
                                        kimlik_no, meslek, ev_sahibi, diger_hayvanlar) 
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setInt(1, sahiplendirme.getHayvanId());
            pstmt.setString(2, sahiplendirme.getSahipAdi());
            pstmt.setString(3, sahiplendirme.getSahipSoyadi());
            pstmt.setString(4, sahiplendirme.getTelefon());
            pstmt.setString(5, sahiplendirme.getEmail());
            pstmt.setString(6, sahiplendirme.getAdres());
            pstmt.setString(7, sahiplendirme.getSahiplendirmeTarihi().toString());
            pstmt.setString(8, sahiplendirme.getNotlar());
            pstmt.setString(9, sahiplendirme.getKimlikNo());
            pstmt.setString(10, sahiplendirme.getMeslek());
            pstmt.setBoolean(11, sahiplendirme.isEvSahibi());
            pstmt.setBoolean(12, sahiplendirme.isDigerHayvanlar());
            
            pstmt.executeUpdate();
            
            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    sahiplendirme.setId(generatedKeys.getInt(1));
                }
            }
        }
    }

    public void guncelle(Sahiplendirme sahiplendirme) throws SQLException {
        String sql = """
            UPDATE sahiplendirmeler SET sahip_adi=?, sahip_soyadi=?, telefon=?, 
                                      email=?, adres=?, notlar=?, onaylandi=?,
                                      kimlik_no=?, meslek=?, ev_sahibi=?, diger_hayvanlar=?
            WHERE id=?
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, sahiplendirme.getSahipAdi());
            pstmt.setString(2, sahiplendirme.getSahipSoyadi());
            pstmt.setString(3, sahiplendirme.getTelefon());
            pstmt.setString(4, sahiplendirme.getEmail());
            pstmt.setString(5, sahiplendirme.getAdres());
            pstmt.setString(6, sahiplendirme.getNotlar());
            pstmt.setBoolean(7, sahiplendirme.isOnaylandi());
            pstmt.setString(8, sahiplendirme.getKimlikNo());
            pstmt.setString(9, sahiplendirme.getMeslek());
            pstmt.setBoolean(10, sahiplendirme.isEvSahibi());
            pstmt.setBoolean(11, sahiplendirme.isDigerHayvanlar());
            pstmt.setInt(12, sahiplendirme.getId());
            
            pstmt.executeUpdate();
        }
    }

    public void onayla(int id) throws SQLException {
        connection.setAutoCommit(false);
        try {
            // Sahiplendirmeyi onayla
            String updateSahiplendirme = "UPDATE sahiplendirmeler SET onaylandi=1 WHERE id=?";
            try (PreparedStatement pstmt = connection.prepareStatement(updateSahiplendirme)) {
                pstmt.setInt(1, id);
                pstmt.executeUpdate();
            }
            
            // Hayvanı sahiplenildi olarak işaretle
            String updateHayvan = """
                UPDATE hayvanlar SET sahiplenildi=1 
                WHERE id=(SELECT hayvan_id FROM sahiplendirmeler WHERE id=?)
            """;
            try (PreparedStatement pstmt = connection.prepareStatement(updateHayvan)) {
                pstmt.setInt(1, id);
                pstmt.executeUpdate();
            }
            
            connection.commit();
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            connection.setAutoCommit(true);
        }
    }

    public void sil(int id) throws SQLException {
        String sql = "DELETE FROM sahiplendirmeler WHERE id=?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        }
    }

    public List<Sahiplendirme> tumunuGetir() throws SQLException {
        List<Sahiplendirme> sahiplendirmeler = new ArrayList<>();
        String sql = """
            SELECT s.*, h.ad as hayvan_adi FROM sahiplendirmeler s
            LEFT JOIN hayvanlar h ON s.hayvan_id = h.id
            ORDER BY s.sahiplendirme_tarihi DESC
        """;
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                sahiplendirmeler.add(createSahiplendirmeFromResultSet(rs));
            }
        }
        return sahiplendirmeler;
    }

    public List<Sahiplendirme> bekleyenSahiplendirmeler() throws SQLException {
        List<Sahiplendirme> sahiplendirmeler = new ArrayList<>();
        String sql = """
            SELECT s.*, h.ad as hayvan_adi FROM sahiplendirmeler s
            LEFT JOIN hayvanlar h ON s.hayvan_id = h.id
            WHERE s.onaylandi = 0
            ORDER BY s.sahiplendirme_tarihi ASC
        """;
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                sahiplendirmeler.add(createSahiplendirmeFromResultSet(rs));
            }
        }
        return sahiplendirmeler;
    }

    public Sahiplendirme getById(int id) throws SQLException {
        String sql = """
            SELECT s.*, h.ad as hayvan_adi FROM sahiplendirmeler s
            LEFT JOIN hayvanlar h ON s.hayvan_id = h.id
            WHERE s.id=?
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return createSahiplendirmeFromResultSet(rs);
                }
            }
        }
        return null;
    }

    private Sahiplendirme createSahiplendirmeFromResultSet(ResultSet rs) throws SQLException {
        Sahiplendirme sahiplendirme = new Sahiplendirme();
        sahiplendirme.setId(rs.getInt("id"));
        sahiplendirme.setHayvanId(rs.getInt("hayvan_id"));
        sahiplendirme.setSahipAdi(rs.getString("sahip_adi"));
        sahiplendirme.setSahipSoyadi(rs.getString("sahip_soyadi"));
        sahiplendirme.setTelefon(rs.getString("telefon"));
        sahiplendirme.setEmail(rs.getString("email"));
        sahiplendirme.setAdres(rs.getString("adres"));
        
        String tarihStr = rs.getString("sahiplendirme_tarihi");
        if (tarihStr != null) {
            sahiplendirme.setSahiplendirmeTarihi(LocalDate.parse(tarihStr));
        }
        
        sahiplendirme.setNotlar(rs.getString("notlar"));
        sahiplendirme.setOnaylandi(rs.getBoolean("onaylandi"));
        sahiplendirme.setKimlikNo(rs.getString("kimlik_no"));
        sahiplendirme.setMeslek(rs.getString("meslek"));
        sahiplendirme.setEvSahibi(rs.getBoolean("ev_sahibi"));
        sahiplendirme.setDigerHayvanlar(rs.getBoolean("diger_hayvanlar"));
        
        return sahiplendirme;
    }
}