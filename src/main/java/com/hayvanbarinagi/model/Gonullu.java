package com.hayvanbarinagi.model;

import java.time.LocalDate;

/**
 * Gönüllü model sınıfı
 */
public class Gonullu {
    private int id;
    private String ad;
    private String soyad;
    private String telefon;
    private String email;
    private String adres;
    private LocalDate kayitTarihi;
    private String uzmanlikAlani;
    private boolean aktif;
    private String notlar;
    private String kimlikNo;
    private LocalDate dogumTarihi;
    private String meslek;
    private String acilDurumKisi;
    private String acilDurumTelefon;

    // Constructors
    public Gonullu() {}

    public Gonullu(String ad, String soyad, String telefon, String email, String adres) {
        this.ad = ad;
        this.soyad = soyad;
        this.telefon = telefon;
        this.email = email;
        this.adres = adres;
        this.kayitTarihi = LocalDate.now();
        this.aktif = true;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getAd() { return ad; }
    public void setAd(String ad) { this.ad = ad; }

    public String getSoyad() { return soyad; }
    public void setSoyad(String soyad) { this.soyad = soyad; }

    public String getTelefon() { return telefon; }
    public void setTelefon(String telefon) { this.telefon = telefon; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getAdres() { return adres; }
    public void setAdres(String adres) { this.adres = adres; }

    public LocalDate getKayitTarihi() { return kayitTarihi; }
    public void setKayitTarihi(LocalDate kayitTarihi) { this.kayitTarihi = kayitTarihi; }

    public String getUzmanlikAlani() { return uzmanlikAlani; }
    public void setUzmanlikAlani(String uzmanlikAlani) { this.uzmanlikAlani = uzmanlikAlani; }

    public boolean isAktif() { return aktif; }
    public void setAktif(boolean aktif) { this.aktif = aktif; }

    public String getNotlar() { return notlar; }
    public void setNotlar(String notlar) { this.notlar = notlar; }

    public String getKimlikNo() { return kimlikNo; }
    public void setKimlikNo(String kimlikNo) { this.kimlikNo = kimlikNo; }

    public LocalDate getDogumTarihi() { return dogumTarihi; }
    public void setDogumTarihi(LocalDate dogumTarihi) { this.dogumTarihi = dogumTarihi; }

    public String getMeslek() { return meslek; }
    public void setMeslek(String meslek) { this.meslek = meslek; }

    public String getAcilDurumKisi() { return acilDurumKisi; }
    public void setAcilDurumKisi(String acilDurumKisi) { this.acilDurumKisi = acilDurumKisi; }

    public String getAcilDurumTelefon() { return acilDurumTelefon; }
    public void setAcilDurumTelefon(String acilDurumTelefon) { this.acilDurumTelefon = acilDurumTelefon; }

    public String getTamAd() {
        return ad + " " + soyad;
    }

    @Override
    public String toString() {
        return getTamAd() + " (" + uzmanlikAlani + ")";
    }
}