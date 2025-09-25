package com.hayvanbarinagi.model;

import java.time.LocalDate;

/**
 * Sahiplendirme model sınıfı
 */
public class Sahiplendirme {
    private int id;
    private int hayvanId;
    private String sahipAdi;
    private String sahipSoyadi;
    private String telefon;
    private String email;
    private String adres;
    private LocalDate sahiplendirmeTarihi;
    private String notlar;
    private boolean onaylandi;
    private String kimlikNo;
    private String meslek;
    private boolean evSahibi;
    private boolean digerHayvanlar;

    // Constructors
    public Sahiplendirme() {}

    public Sahiplendirme(int hayvanId, String sahipAdi, String sahipSoyadi, 
                        String telefon, String email, String adres) {
        this.hayvanId = hayvanId;
        this.sahipAdi = sahipAdi;
        this.sahipSoyadi = sahipSoyadi;
        this.telefon = telefon;
        this.email = email;
        this.adres = adres;
        this.sahiplendirmeTarihi = LocalDate.now();
        this.onaylandi = false;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getHayvanId() { return hayvanId; }
    public void setHayvanId(int hayvanId) { this.hayvanId = hayvanId; }

    public String getSahipAdi() { return sahipAdi; }
    public void setSahipAdi(String sahipAdi) { this.sahipAdi = sahipAdi; }

    public String getSahipSoyadi() { return sahipSoyadi; }
    public void setSahipSoyadi(String sahipSoyadi) { this.sahipSoyadi = sahipSoyadi; }

    public String getTelefon() { return telefon; }
    public void setTelefon(String telefon) { this.telefon = telefon; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getAdres() { return adres; }
    public void setAdres(String adres) { this.adres = adres; }

    public LocalDate getSahiplendirmeTarihi() { return sahiplendirmeTarihi; }
    public void setSahiplendirmeTarihi(LocalDate sahiplendirmeTarihi) { 
        this.sahiplendirmeTarihi = sahiplendirmeTarihi; 
    }

    public String getNotlar() { return notlar; }
    public void setNotlar(String notlar) { this.notlar = notlar; }

    public boolean isOnaylandi() { return onaylandi; }
    public void setOnaylandi(boolean onaylandi) { this.onaylandi = onaylandi; }

    public String getKimlikNo() { return kimlikNo; }
    public void setKimlikNo(String kimlikNo) { this.kimlikNo = kimlikNo; }

    public String getMeslek() { return meslek; }
    public void setMeslek(String meslek) { this.meslek = meslek; }

    public boolean isEvSahibi() { return evSahibi; }
    public void setEvSahibi(boolean evSahibi) { this.evSahibi = evSahibi; }

    public boolean isDigerHayvanlar() { return digerHayvanlar; }
    public void setDigerHayvanlar(boolean digerHayvanlar) { this.digerHayvanlar = digerHayvanlar; }

    public String getTamAd() {
        return sahipAdi + " " + sahipSoyadi;
    }
}