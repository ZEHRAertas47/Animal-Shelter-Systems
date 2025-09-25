package com.hayvanbarinagi.model;

import java.time.LocalDate;

/**
 * Hayvan model sınıfı
 */
public class Hayvan {
    private int id;
    private String ad;
    private String tur;
    private String cins;
    private int yas;
    private String cinsiyet;
    private String renk;
    private double kilo;
    private String saglikDurumu;
    private String ozelNotlar;
    private LocalDate gelisTarihi;
    private boolean sahiplenildi;
    private String mikroCipNo;
    private String asiDurumu;
    private String kisirlastirmaDurumu;

    // Constructors
    public Hayvan() {}

    public Hayvan(String ad, String tur, String cins, int yas, String cinsiyet, 
                  String renk, double kilo, String saglikDurumu) {
        this.ad = ad;
        this.tur = tur;
        this.cins = cins;
        this.yas = yas;
        this.cinsiyet = cinsiyet;
        this.renk = renk;
        this.kilo = kilo;
        this.saglikDurumu = saglikDurumu;
        this.gelisTarihi = LocalDate.now();
        this.sahiplenildi = false;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getAd() { return ad; }
    public void setAd(String ad) { this.ad = ad; }

    public String getTur() { return tur; }
    public void setTur(String tur) { this.tur = tur; }

    public String getCins() { return cins; }
    public void setCins(String cins) { this.cins = cins; }

    public int getYas() { return yas; }
    public void setYas(int yas) { this.yas = yas; }

    public String getCinsiyet() { return cinsiyet; }
    public void setCinsiyet(String cinsiyet) { this.cinsiyet = cinsiyet; }

    public String getRenk() { return renk; }
    public void setRenk(String renk) { this.renk = renk; }

    public double getKilo() { return kilo; }
    public void setKilo(double kilo) { this.kilo = kilo; }

    public String getSaglikDurumu() { return saglikDurumu; }
    public void setSaglikDurumu(String saglikDurumu) { this.saglikDurumu = saglikDurumu; }

    public String getOzelNotlar() { return ozelNotlar; }
    public void setOzelNotlar(String ozelNotlar) { this.ozelNotlar = ozelNotlar; }

    public LocalDate getGelisTarihi() { return gelisTarihi; }
    public void setGelisTarihi(LocalDate gelisTarihi) { this.gelisTarihi = gelisTarihi; }

    public boolean isSahiplenildi() { return sahiplenildi; }
    public void setSahiplenildi(boolean sahiplenildi) { this.sahiplenildi = sahiplenildi; }

    public String getMikroCipNo() { return mikroCipNo; }
    public void setMikroCipNo(String mikroCipNo) { this.mikroCipNo = mikroCipNo; }

    public String getAsiDurumu() { return asiDurumu; }
    public void setAsiDurumu(String asiDurumu) { this.asiDurumu = asiDurumu; }

    public String getKisirlastirmaDurumu() { return kisirlastirmaDurumu; }
    public void setKisirlastirmaDurumu(String kisirlastirmaDurumu) { 
        this.kisirlastirmaDurumu = kisirlastirmaDurumu; 
    }

    @Override
    public String toString() {
        return ad + " (" + tur + " - " + cins + ")";
    }
}