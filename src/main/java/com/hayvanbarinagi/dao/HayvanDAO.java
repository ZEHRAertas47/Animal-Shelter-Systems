package com.hayvanbarinagi.dao;

import com.hayvanbarinagi.database.DatabaseManager;
import com.hayvanbarinagi.model.Hayvan;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Hayvan Data Access Object sınıfı
 */
public class HayvanDAO {
    private Connection connection;

    public HayvanDAO() {
        this.connection = DatabaseManager.getInstance().getConnection();
    }

    public void ekle(Hayvan hayvan) throws SQLException {
        String sql = """
            INSERT INTO hayvanlar (ad, tur, cins, yas, cinsiyet, renk, kilo, 
                                 saglik_durumu, ozel_notlar, gelis_tarihi, 
                                 mikro_cip_no, asi_durumu, kisirlastirma_durumu) 
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, hayvan.getAd());
            pstmt.setString(2, hayvan.getTur());
            pstmt.setString(3, hayvan.getCins());
            pstmt.setInt(4, hayvan.getYas());
            pstmt.setString(5, hayvan.getCinsiyet());
            pstmt.setString(6, hayvan.getRenk());
            pstmt.setDouble(7, hayvan.getKilo());
            pstmt.setString(8, hayvan.getSaglikDurumu());
            pstmt.setString(9, hayvan.getOzelNotlar());
            pstmt.setString(10, hayvan.getGelisTarihi().toString());
            pstmt.setString(11, hayvan.getMikroCipNo());
            pstmt.setString(12, hayvan.getAsiDurumu());
            pstmt.setString(13, hayvan.getKisirlastirmaDurumu());
            
            pstmt.executeUpdate();
            
            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    hayvan.setId(generatedKeys.getInt(1));
                }
            }
        }
    }

    public void guncelle(Hayvan hayvan) throws SQLException {
        String sql = """
            UPDATE hayvanlar SET ad=?, tur=?, cins=?, yas=?, cinsiyet=?, renk=?, 
                               kilo=?, saglik_durumu=?, ozel_notlar=?, sahiplenildi=?,
                               mikro_cip_no=?, asi_durumu=?, kisirlastirma_durumu=?
            WHERE id=?
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, hayvan.getAd());
            pstmt.setString(2, hayvan.getTur());
            pstmt.setString(3, hayvan.getCins());
            pstmt.setInt(4, hayvan.getYas());
            pstmt.setString(5, hayvan.getCinsiyet());
            pstmt.setString(6, hayvan.getRenk());
            pstmt.setDouble(7, hayvan.getKilo());
            pstmt.setString(8, hayvan.getSaglikDurumu());
            pstmt.setString(9, hayvan.getOzelNotlar());
            pstmt.setBoolean(10, hayvan.isSahiplenildi());
            pstmt.setString(11, hayvan.getMikroCipNo());
            pstmt.setString(12, hayvan.getAsiDurumu());
            pstmt.setString(13, hayvan.getKisirlastirmaDurumu());
            pstmt.setInt(14, hayvan.getId());
            
            pstmt.executeUpdate();
        }
    }

    public void sil(int id) throws SQLException {
        String sql = "DELETE FROM hayvanlar WHERE id=?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        }
    }

    public Hayvan getById(int id) throws SQLException {
        String sql = "SELECT * FROM hayvanlar WHERE id=?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return createHayvanFromResultSet(rs);
                }
            }
        }
        return null;
    }

    public List<Hayvan> tumunuGetir() throws SQLException {
        List<Hayvan> hayvanlar = new ArrayList<>();
        String sql = "SELECT * FROM hayvanlar ORDER BY gelis_tarihi DESC";
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                hayvanlar.add(createHayvanFromResultSet(rs));
            }
        }
        return hayvanlar;
    }

    public List<Hayvan> sahiplendirilebilirHayvanlar() throws SQLException {
        List<Hayvan> hayvanlar = new ArrayList<>();
        String sql = "SELECT * FROM hayvanlar WHERE sahiplenildi = 0 ORDER BY gelis_tarihi DESC";
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                hayvanlar.add(createHayvanFromResultSet(rs));
            }
        }
        return hayvanlar;
    }

    public List<Hayvan> ara(String anahtar) throws SQLException {
        List<Hayvan> hayvanlar = new ArrayList<>();
        String sql = """
            SELECT * FROM hayvanlar 
            WHERE ad LIKE ? OR tur LIKE ? OR cins LIKE ? OR renk LIKE ?
            ORDER BY gelis_tarihi DESC
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            String searchPattern = "%" + anahtar + "%";
            pstmt.setString(1, searchPattern);
            pstmt.setString(2, searchPattern);
            pstmt.setString(3, searchPattern);
            pstmt.setString(4, searchPattern);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    hayvanlar.add(createHayvanFromResultSet(rs));
                }
            }
        }
        return hayvanlar;
    }

    private Hayvan createHayvanFromResultSet(ResultSet rs) throws SQLException {
        Hayvan hayvan = new Hayvan();
        hayvan.setId(rs.getInt("id"));
        hayvan.setAd(rs.getString("ad"));
        hayvan.setTur(rs.getString("tur"));
        hayvan.setCins(rs.getString("cins"));
        hayvan.setYas(rs.getInt("yas"));
        hayvan.setCinsiyet(rs.getString("cinsiyet"));
        hayvan.setRenk(rs.getString("renk"));
        hayvan.setKilo(rs.getDouble("kilo"));
        hayvan.setSaglikDurumu(rs.getString("saglik_durumu"));
        hayvan.setOzelNotlar(rs.getString("ozel_notlar"));
        
        String gelisTarihiStr = rs.getString("gelis_tarihi");
        if (gelisTarihiStr != null) {
            hayvan.setGelisTarihi(LocalDate.parse(gelisTarihiStr));
        }
        
        hayvan.setSahiplenildi(rs.getBoolean("sahiplenildi"));
        hayvan.setMikroCipNo(rs.getString("mikro_cip_no"));
        hayvan.setAsiDurumu(rs.getString("asi_durumu"));
        hayvan.setKisirlastirmaDurumu(rs.getString("kisirlastirma_durumu"));
        
        return hayvan;
    }
}