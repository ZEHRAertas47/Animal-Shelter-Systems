package com.hayvanbarinagi;

import com.hayvanbarinagi.database.DatabaseManager;
import com.hayvanbarinagi.dao.HayvanDAO;
import com.hayvanbarinagi.dao.SahiplendirmeDAO;
import com.hayvanbarinagi.model.Hayvan;
import com.hayvanbarinagi.model.Sahiplendirme;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

/**
 * Konsol tabanlı Hayvan Barınağı Yönetim Sistemi
 */
public class ConsoleApp {
    
    private static HayvanDAO hayvanDAO;
    private static SahiplendirmeDAO sahiplendirmeDAO;
    private static Scanner scanner;

    public static void main(String[] args) {
        try {
            // Sistem başlatma
            System.out.println("===========================================");
            System.out.println("   HAYVAN BARINAGI YONETIM SISTEMI");
            System.out.println("===========================================");
            System.out.println();
            
            // Veritabanını başlat
            DatabaseManager.getInstance().initializeDatabase();
            hayvanDAO = new HayvanDAO();
            sahiplendirmeDAO = new SahiplendirmeDAO();
            scanner = new Scanner(System.in);
            
            System.out.println("✓ Veritabani baglantisi kuruldu");
            System.out.println("✓ Sistem basariyla baslatildi");
            System.out.println();
            
            // Ana menü döngüsü
            while (true) {
                showMainMenu();
                int choice = getIntInput("Seciminizi yapin: ");
                
                switch (choice) {
                    case 1:
                        showAnimals();
                        break;
                    case 2:
                        addNewAnimal();
                        break;
                    case 3:
                        showAdoptions();
                        break;
                    case 4:
                        addNewAdoption();
                        break;
                    case 5:
                        showStatistics();
                        break;
                    case 0:
                        System.out.println("Sistem kapatiliyor...");
                        DatabaseManager.getInstance().closeConnection();
                        System.out.println("Gorusmek uzere!");
                        return;
                    default:
                        System.out.println("Gecersiz secim! Lutfen tekrar deneyin.");
                }
                
                System.out.println("\nDevam etmek icin Enter'a basin...");
                scanner.nextLine();
            }
            
        } catch (Exception e) {
            System.err.println("Sistem hatasi: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private static void showMainMenu() {
        System.out.println("\n=== ANA MENU ===");
        System.out.println("1. Hayvanları Listele");
        System.out.println("2. Yeni Hayvan Ekle");
        System.out.println("3. Sahiplendirmeleri Listele");
        System.out.println("4. Yeni Sahiplendirme Başvurusu");
        System.out.println("5. İstatistikleri Göster");
        System.out.println("0. Çıkış");
        System.out.println();
    }
    
    private static void showAnimals() {
        try {
            System.out.println("\n=== HAYVAN LISTESI ===");
            List<Hayvan> hayvanlar = hayvanDAO.tumunuGetir();
            
            if (hayvanlar.isEmpty()) {
                System.out.println("Henuz kayitli hayvan bulunmuyor.");
                return;
            }
            
            System.out.printf("%-5s %-15s %-10s %-15s %-5s %-10s %-15s%n", 
                            "ID", "AD", "TUR", "CINS", "YAS", "CINSIYET", "DURUM");
            System.out.println("--------------------------------------------------------------------------------");
            
            for (Hayvan hayvan : hayvanlar) {
                String durum = hayvan.isSahiplenildi() ? "Sahiplenildi" : "Mevcut";
                System.out.printf("%-5d %-15s %-10s %-15s %-5d %-10s %-15s%n",
                                hayvan.getId(),
                                hayvan.getAd(),
                                hayvan.getTur(),
                                hayvan.getCins(),
                                hayvan.getYas(),
                                hayvan.getCinsiyet(),
                                durum);
            }
            
            System.out.println("\nToplam: " + hayvanlar.size() + " hayvan");
            
        } catch (SQLException e) {
            System.err.println("Hayvanlar listelenirken hata: " + e.getMessage());
        }
    }
    
    private static void addNewAnimal() {
        try {
            System.out.println("\n=== YENI HAYVAN EKLE ===");
            
            System.out.print("Hayvan adi: ");
            String ad = scanner.nextLine();
            
            System.out.print("Turu (Kopek/Kedi/Diger): ");
            String tur = scanner.nextLine();
            
            System.out.print("Cinsi: ");
            String cins = scanner.nextLine();
            
            int yas = getIntInput("Yasi: ");
            
            System.out.print("Cinsiyeti (Erkek/Disi): ");
            String cinsiyet = scanner.nextLine();
            
            System.out.print("Rengi: ");
            String renk = scanner.nextLine();
            
            double kilo = getDoubleInput("Kilosu: ");
            
            System.out.print("Saglik durumu: ");
            String saglikDurumu = scanner.nextLine();
            
            // Yeni hayvan oluştur
            Hayvan yeniHayvan = new Hayvan(ad, tur, cins, yas, cinsiyet, renk, kilo, saglikDurumu);
            yeniHayvan.setGelisTarihi(LocalDate.now());
            
            hayvanDAO.ekle(yeniHayvan);
            
            System.out.println("✓ " + ad + " adli hayvan basariyla eklendi!");
            
        } catch (SQLException e) {
            System.err.println("Hayvan eklenirken hata: " + e.getMessage());
        }
    }
    
    private static void showAdoptions() {
        try {
            System.out.println("\n=== SAHIPLENDIRME LISTESI ===");
            List<Sahiplendirme> sahiplendirmeler = sahiplendirmeDAO.tumunuGetir();
            
            if (sahiplendirmeler.isEmpty()) {
                System.out.println("Henuz sahiplendirme basvurusu bulunmuyor.");
                return;
            }
            
            System.out.printf("%-5s %-20s %-15s %-15s %-12s%n", 
                            "ID", "SAHIP ADI", "TELEFON", "TARIH", "DURUM");
            System.out.println("------------------------------------------------------------------------");
            
            for (Sahiplendirme sahiplendirme : sahiplendirmeler) {
                String durum = sahiplendirme.isOnaylandi() ? "Onaylandi" : "Bekliyor";
                System.out.printf("%-5d %-20s %-15s %-15s %-12s%n",
                                sahiplendirme.getId(),
                                sahiplendirme.getTamAd(),
                                sahiplendirme.getTelefon(),
                                sahiplendirme.getSahiplendirmeTarihi(),
                                durum);
            }
            
            System.out.println("\nToplam: " + sahiplendirmeler.size() + " basvuru");
            
        } catch (SQLException e) {
            System.err.println("Sahiplendirmeler listelenirken hata: " + e.getMessage());
        }
    }
    
    private static void addNewAdoption() {
        try {
            System.out.println("\n=== YENI SAHIPLENDIRME BASVURUSU ===");
            
            // Önce mevcut hayvanları göster
            List<Hayvan> mevcutHayvanlar = hayvanDAO.sahiplendirilebilirHayvanlar();
            if (mevcutHayvanlar.isEmpty()) {
                System.out.println("Sahiplendirilebilir hayvan bulunmuyor.");
                return;
            }
            
            System.out.println("Mevcut hayvanlar:");
            for (Hayvan hayvan : mevcutHayvanlar) {
                System.out.println(hayvan.getId() + ". " + hayvan.getAd() + " (" + hayvan.getTur() + ")");
            }
            
            int hayvanId = getIntInput("Sahiplendirmek istediginiz hayvanin ID'si: ");
            
            System.out.print("Sahip adi: ");
            String sahipAdi = scanner.nextLine();
            
            System.out.print("Sahip soyadi: ");
            String sahipSoyadi = scanner.nextLine();
            
            System.out.print("Telefon: ");
            String telefon = scanner.nextLine();
            
            System.out.print("E-posta: ");
            String email = scanner.nextLine();
            
            System.out.print("Adres: ");
            String adres = scanner.nextLine();
            
            // Yeni sahiplendirme oluştur
            Sahiplendirme yeniSahiplendirme = new Sahiplendirme(hayvanId, sahipAdi, sahipSoyadi, telefon, email, adres);
            sahiplendirmeDAO.ekle(yeniSahiplendirme);
            
            System.out.println("✓ Sahiplendirme basvurusu basariyla eklendi!");
            System.out.println("Basvuru incelendikten sonra onaylanacaktir.");
            
        } catch (SQLException e) {
            System.err.println("Sahiplendirme basvurusu eklenirken hata: " + e.getMessage());
        }
    }
    
    private static void showStatistics() {
        try {
            System.out.println("\n=== SISTEM ISTATISTIKLERI ===");
            
            List<Hayvan> tumHayvanlar = hayvanDAO.tumunuGetir();
            List<Hayvan> mevcutHayvanlar = hayvanDAO.sahiplendirilebilirHayvanlar();
            List<Sahiplendirme> tumSahiplendirmeler = sahiplendirmeDAO.tumunuGetir();
            List<Sahiplendirme> bekleyenSahiplendirmeler = sahiplendirmeDAO.bekleyenSahiplendirmeler();
            
            System.out.println("📊 HAYVAN ISTATISTIKLERI");
            System.out.println("  • Toplam hayvan sayisi: " + tumHayvanlar.size());
            System.out.println("  • Sahiplendirilebilir: " + mevcutHayvanlar.size());
            System.out.println("  • Sahiplendirilmis: " + (tumHayvanlar.size() - mevcutHayvanlar.size()));
            
            System.out.println("\n📋 SAHIPLENDIRME ISTATISTIKLERI");
            System.out.println("  • Toplam basvuru: " + tumSahiplendirmeler.size());
            System.out.println("  • Bekleyen basvuru: " + bekleyenSahiplendirmeler.size());
            System.out.println("  • Onaylanan basvuru: " + (tumSahiplendirmeler.size() - bekleyenSahiplendirmeler.size()));
            
            // Hayvan türü dağılımı
            System.out.println("\n🐾 HAYVAN TURU DAGILIMI");
            tumHayvanlar.stream()
                .collect(java.util.stream.Collectors.groupingBy(
                    Hayvan::getTur, 
                    java.util.stream.Collectors.counting()))
                .forEach((tur, sayi) -> System.out.println("  • " + tur + ": " + sayi));
            
        } catch (SQLException e) {
            System.err.println("Istatistikler hesaplanirken hata: " + e.getMessage());
        }
    }
    
    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Gecerli bir sayi girin!");
            }
        }
    }
    
    private static double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine();
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Gecerli bir sayi girin!");
            }
        }
    }
}