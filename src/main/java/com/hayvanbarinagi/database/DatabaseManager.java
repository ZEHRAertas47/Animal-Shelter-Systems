package com.hayvanbarinagi.database;

import java.sql.*;
import java.time.LocalDate;

/**
 * Veritabanı yönetim sınıfı - Singleton pattern
 */
public class DatabaseManager {
    private static DatabaseManager instance;
    private Connection connection;
    private static final String DB_URL = "jdbc:sqlite:hayvan_barinagi.db";

    private DatabaseManager() {}

    public static DatabaseManager getInstance() {
        if (instance == null) {
            instance = new DatabaseManager();
        }
        return instance;
    }

    public void initializeDatabase() throws SQLException {
        connection = DriverManager.getConnection(DB_URL);
        createTables();
        insertSampleData();
    }

    private void createTables() throws SQLException {
        // Hayvanlar tablosu
        String createHayvanlarTable = """
            CREATE TABLE IF NOT EXISTS hayvanlar (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                ad TEXT NOT NULL,
                tur TEXT NOT NULL,
                cins TEXT,
                yas INTEGER,
                cinsiyet TEXT,
                renk TEXT,
                kilo REAL,
                saglik_durumu TEXT,
                ozel_notlar TEXT,
                gelis_tarihi DATE,
                sahiplenildi BOOLEAN DEFAULT 0,
                mikro_cip_no TEXT,
                asi_durumu TEXT,
                kisirlastirma_durumu TEXT
            )
        """;

        // Sahiplendirmeler tablosu
        String createSahiplendirmelerTable = """
            CREATE TABLE IF NOT EXISTS sahiplendirmeler (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                hayvan_id INTEGER,
                sahip_adi TEXT NOT NULL,
                sahip_soyadi TEXT NOT NULL,
                telefon TEXT,
                email TEXT,
                adres TEXT,
                sahiplendirme_tarihi DATE,
                notlar TEXT,
                onaylandi BOOLEAN DEFAULT 0,
                kimlik_no TEXT,
                meslek TEXT,
                ev_sahibi BOOLEAN DEFAULT 0,
                diger_hayvanlar BOOLEAN DEFAULT 0,
                FOREIGN KEY (hayvan_id) REFERENCES hayvanlar (id)
            )
        """;

        // Gönüllüler tablosu
        String createGonullilerTable = """
            CREATE TABLE IF NOT EXISTS gonulluler (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                ad TEXT NOT NULL,
                soyad TEXT NOT NULL,
                telefon TEXT,
                email TEXT,
                adres TEXT,
                kayit_tarihi DATE,
                uzmanlik_alani TEXT,
                aktif BOOLEAN DEFAULT 1,
                notlar TEXT,
                kimlik_no TEXT,
                dogum_tarihi DATE,
                meslek TEXT,
                acil_durum_kisi TEXT,
                acil_durum_telefon TEXT
            )
        """;

        try (Statement stmt = connection.createStatement()) {
            stmt.execute(createHayvanlarTable);
            stmt.execute(createSahiplendirmelerTable);
            stmt.execute(createGonullilerTable);
        }
    }

    private void insertSampleData() throws SQLException {
        // Örnek hayvanlar ekle (sadece tablo boşsa)
        String checkHayvanlar = "SELECT COUNT(*) FROM hayvanlar";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(checkHayvanlar)) {
            
            if (rs.getInt(1) == 0) {
                String insertHayvan = """
                    INSERT INTO hayvanlar (ad, tur, cins, yas, cinsiyet, renk, kilo, 
                                         saglik_durumu, gelis_tarihi, asi_durumu, kisirlastirma_durumu) 
                    VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;
                
                try (PreparedStatement pstmt = connection.prepareStatement(insertHayvan)) {
                    // Köpek örnekleri
                    pstmt.setString(1, "Karabaş"); pstmt.setString(2, "Köpek"); pstmt.setString(3, "Kangal"); 
                    pstmt.setInt(4, 3); pstmt.setString(5, "Erkek"); pstmt.setString(6, "Siyah-Kahverengi"); 
                    pstmt.setDouble(7, 45.5); pstmt.setString(8, "Sağlıklı"); 
                    pstmt.setString(9, LocalDate.now().minusDays(30).toString());
                    pstmt.setString(10, "Tam"); pstmt.setString(11, "Yapıldı");
                    pstmt.executeUpdate();
                    
                    pstmt.setString(1, "Pamuk"); pstmt.setString(2, "Köpek"); pstmt.setString(3, "Golden Retriever"); 
                    pstmt.setInt(4, 2); pstmt.setString(5, "Dişi"); pstmt.setString(6, "Sarı"); 
                    pstmt.setDouble(7, 28.0); pstmt.setString(8, "Sağlıklı"); 
                    pstmt.setString(9, LocalDate.now().minusDays(15).toString());
                    pstmt.setString(10, "Tam"); pstmt.setString(11, "Yapılmadı");
                    pstmt.executeUpdate();
                    
                    // Kedi örnekleri
                    pstmt.setString(1, "Minnoş"); pstmt.setString(2, "Kedi"); pstmt.setString(3, "Tekir"); 
                    pstmt.setInt(4, 1); pstmt.setString(5, "Dişi"); pstmt.setString(6, "Gri-Beyaz"); 
                    pstmt.setDouble(7, 3.2); pstmt.setString(8, "Sağlıklı"); 
                    pstmt.setString(9, LocalDate.now().minusDays(45).toString());
                    pstmt.setString(10, "Tam"); pstmt.setString(11, "Yapıldı");
                    pstmt.executeUpdate();
                }
            }
        }
    }

    public Connection getConnection() {
        return connection;
    }

    public void closeConnection() throws SQLException {
        if (connection != null && !connection.isClosed()) {
            connection.close();
        }
    }
}