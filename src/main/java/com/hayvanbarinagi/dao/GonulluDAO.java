package com.hayvanbarinagi.dao;

import com.hayvanbarinagi.database.DatabaseManager;
import com.hayvanbarinagi.model.Gonullu;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Gönüllü Data Access Object sınıfı
 */
public class GonulluDAO {
    private Connection connection;

    public GonulluDAO() {
        this.connection = DatabaseManager.getInstance().getConnection();
    }

    public void ekle(Gonullu gonullu) throws SQLException {
        String sql = """
            INSERT INTO gonulluler (ad, soyad, telefon, email, adres, kayit_tarihi, 
                                  uzmanlik_alani, aktif, notlar, kimlik_no, dogum_tarihi, 
                                  meslek, acil_durum_kisi, acil_durum_telefon) 
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, gonullu.getAd());
            pstmt.setString(2, gonullu.getSoyad());
            pstmt.setString(3, gonullu.getTelefon());
            pstmt.setString(4, gonullu.getEmail());
            pstmt.setString(5, gonullu.getAdres());
            pstmt.setString(6, gonullu.getKayitTarihi().toString());
            pstmt.setString(7, gonullu.getUzmanlikAlani());
            pstmt.setBoolean(8, gonullu.isAktif());
            pstmt.setString(9, gonullu.getNotlar());
            pstmt.setString(10, gonullu.getKimlikNo());
            pstmt.setString(11, gonullu.getDogumTarihi() != null ? gonullu.getDogumTarihi().toString() : null);
            pstmt.setString(12, gonullu.getMeslek());
            pstmt.setString(13, gonullu.getAcilDurumKisi());
            pstmt.setString(14, gonullu.getAcilDurumTelefon());
            
            pstmt.executeUpdate();
            
            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    gonullu.setId(generatedKeys.getInt(1));
                }
            }
        }
    }

    public void guncelle(Gonullu gonullu) throws SQLException {
        String sql = """
            UPDATE gonulluler SET ad=?, soyad=?, telefon=?, email=?, adres=?, 
                                uzmanlik_alani=?, aktif=?, notlar=?, kimlik_no=?, 
                                dogum_tarihi=?, meslek=?, acil_durum_kisi=?, acil_durum_telefon=?
            WHERE id=?
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, gonullu.getAd());
            pstmt.setString(2, gonullu.getSoyad());
            pstmt.setString(3, gonullu.getTelefon());
            pstmt.setString(4, gonullu.getEmail());
            pstmt.setString(5, gonullu.getAdres());
            pstmt.setString(6, gonullu.getUzmanlikAlani());
            pstmt.setBoolean(7, gonullu.isAktif());
            pstmt.setString(8, gonullu.getNotlar());
            pstmt.setString(9, gonullu.getKimlikNo());
            pstmt.setString(10, gonullu.getDogumTarihi() != null ? gonullu.getDogumTarihi().toString() : null);
            pstmt.setString(11, gonullu.getMeslek());
            pstmt.setString(12, gonullu.getAcilDurumKisi());
            pstmt.setString(13, gonullu.getAcilDurumTelefon());
            pstmt.setInt(14, gonullu.getId());
            
            pstmt.executeUpdate();
        }
    }

    public void sil(int id) throws SQLException {
        String sql = "DELETE FROM gonulluler WHERE id=?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        }
    }

    public Gonullu getById(int id) throws SQLException {
        String sql = "SELECT * FROM gonulluler WHERE id=?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return createGonulluFromResultSet(rs);
                }
            }
        }
        return null;
    }

    public List<Gonullu> tumunuGetir() throws SQLException {
        List<Gonullu> gonulluler = new ArrayList<>();
        String sql = "SELECT * FROM gonulluler ORDER BY kayit_tarihi DESC";
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                gonulluler.add(createGonulluFromResultSet(rs));
            }
        }
        return gonulluler;
    }

    public List<Gonullu> aktifGonulluleriGetir() throws SQLException {
        List<Gonullu> gonulluler = new ArrayList<>();
        String sql = "SELECT * FROM gonulluler WHERE aktif = 1 ORDER BY ad, soyad";
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                gonulluler.add(createGonulluFromResultSet(rs));
            }
        }
        return gonulluler;
    }

    public List<Gonullu> ara(String anahtar) throws SQLException {
        List<Gonullu> gonulluler = new ArrayList<>();
        String sql = """
            SELECT * FROM gonulluler 
            WHERE ad LIKE ? OR soyad LIKE ? OR telefon LIKE ? OR email LIKE ? OR uzmanlik_alani LIKE ?
            ORDER BY ad, soyad
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            String searchPattern = "%" + anahtar + "%";
            pstmt.setString(1, searchPattern);
            pstmt.setString(2, searchPattern);
            pstmt.setString(3, searchPattern);
            pstmt.setString(4, searchPattern);
            pstmt.setString(5, searchPattern);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    gonulluler.add(createGonulluFromResultSet(rs));
                }
            }
        }
        return gonulluler;
    }

    private Gonullu createGonulluFromResultSet(ResultSet rs) throws SQLException {
        Gonullu gonullu = new Gonullu();
        gonullu.setId(rs.getInt("id"));
        gonullu.setAd(rs.getString("ad"));
        gonullu.setSoyad(rs.getString("soyad"));
        gonullu.setTelefon(rs.getString("telefon"));
        gonullu.setEmail(rs.getString("email"));
        gonullu.setAdres(rs.getString("adres"));
        
        String kayitTarihiStr = rs.getString("kayit_tarihi");
        if (kayitTarihiStr != null) {
            gonullu.setKayitTarihi(LocalDate.parse(kayitTarihiStr));
        }
        
        gonullu.setUzmanlikAlani(rs.getString("uzmanlik_alani"));
        gonullu.setAktif(rs.getBoolean("aktif"));
        gonullu.setNotlar(rs.getString("notlar"));
        gonullu.setKimlikNo(rs.getString("kimlik_no"));
        
        String dogumTarihiStr = rs.getString("dogum_tarihi");
        if (dogumTarihiStr != null) {
            gonullu.setDogumTarihi(LocalDate.parse(dogumTarihiStr));
        }
        
        gonullu.setMeslek(rs.getString("meslek"));
        gonullu.setAcilDurumKisi(rs.getString("acil_durum_kisi"));
        gonullu.setAcilDurumTelefon(rs.getString("acil_durum_telefon"));
        
        return gonullu;
    }
}