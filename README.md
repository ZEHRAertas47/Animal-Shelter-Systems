# 🐾 Hayvan Barınağı Yönetim Sistemi

Modern ve kullanıcı dostu bir hayvan barınağı yönetim sistemi. JavaFX ve SQLite veritabanı kullanılarak geliştirilmiştir.

## ✅ **PROJE DURUMU - TAMAMLANDI**

✅ **Konsol Uygulaması:** Tam çalışır durumda  
✅ **JavaFX Arayüzü:** Tam çalışır durumda  
✅ **Veritabanı:** SQLite entegrasyonu aktif  
✅ **Tüm Butonlar:** Çalışır durumda  

## 🚀 **Çalıştırma Yöntemleri**

### **Yöntem 1: JavaFX Arayüzü (Ana Uygulama)**
```bash
java --module-path "javafx-sdk-19/lib" --add-modules javafx.controls,javafx.fxml -cp "target/classes;lib/*" com.hayvanbarinagi.HayvanBarinagiApp
```

### **Yöntem 2: Konsol Uygulaması**
```bash
java -cp "target/classes;lib/*" com.hayvanbarinagi.ConsoleApp
```

## ✨ **Aktif Özellikler**

### 🏠 **Ana Sayfa**
- ✅ Gerçek zamanlı istatistikler ve dashboard
- ✅ Hayvan türü dağılımı grafiği (PieChart)
- ✅ Son aktiviteler listesi
- ✅ **Çalışan Hızlı İşlem Butonları:**
  - 🟦 **Yeni Hayvan Ekle** - Dialog ile hayvan ekleme
  - 🟩 **Sahiplendirme Başvuruları** - Başvuru sayfasına yönlendirme
  - 🟦 **Gönüllü Ekle** - Dialog ile gönüllü ekleme
  - 🟨 **Rapor Oluştur** - Detaylı sistem raporu

### 🐕 **Hayvan Yönetimi**
- ✅ **Çalışan Butonlar:**
  - 🟦 **Yeni Hayvan Ekle** - Tam form dialog
  - 🟦 **Detay Görüntüle** - Hayvan bilgileri
  - 🟨 **Düzenle** - Hayvan bilgisi güncelleme
  - 🟩 **Sahiplendir** - Sahiplendirme işlemi
  - 🟥 **Sil** - Onay dialog ile silme
  - 📊 **Dışa Aktar** - CSV formatında export
- ✅ Gelişmiş arama ve filtreleme
- ✅ Tablo görünümü ile listeleme

### ❤️ **Sahiplendirme Sistemi**
- ✅ **Çalışan Butonlar:**
  - 🟦 **Yeni Başvuru** - Tam form dialog
  - 🟩 **Onayla** - Başvuru onaylama
  - 🟥 **Reddet** - Başvuru reddetme
  - 🟦 **Detay** - Başvuru detayları
  - 🟨 **Düzenle** - Başvuru güncelleme
- ✅ Başvuru durumu takibi
- ✅ İstatistiksel raporlar

### 👥 **Personel Yönetimi**
- ✅ **Çalışan Butonlar:**
  - 🟦 **Yeni Çalışan Ekle** - Tam form dialog
  - 🟦 **Detay** - Çalışan bilgileri
  - 🟨 **Düzenle** - Bilgi güncelleme
  - 📋 **Görev Ata** - Görev atama
  - 🟥 **Sil** - Çalışan silme
- ✅ Departman bazlı organizasyon
- ✅ Vardiya planlama

### 🩺 **Veteriner Modülü**
- ✅ **Çalışan Butonlar:**
  - 🟦 **Yeni Veteriner Ekle** - Tam form dialog
  - 📅 **Randevu Planla** - Randevu sistemi
  - 📋 **Tedavi Kaydı** - Tedavi kayıtları
  - 💉 **Aşı Kaydı** - Aşı takip sistemi
  - 🟦 **Detay** - Veteriner bilgileri
- ✅ Uzmanlık alanı takibi
- ✅ Randevu yönetimi

### 🏢 **Barınak Yönetimi**
- ✅ **Çalışan Butonlar:**
  - 🟦 **Yeni Barınak Ekle** - Tam form dialog
  - 🚚 **Transfer İşlemi** - Hayvan transferi
  - 📊 **Kapasite Yönetimi** - Doluluk takibi
  - 🗺️ **Harita Görünümü** - Konum takibi
  - 🟦 **Detay** - Barınak bilgileri
- ✅ Çoklu barınak desteği
- ✅ Kapasite yönetimi

### ⚙️ **Yönetici Paneli**
- ✅ Sistem ayarları
- ✅ Raporlama araçları
- ✅ Veritabanı yedekleme
- ✅ Sistem logları
- ✅ Kullanıcı yönetimi

## 🛠️ **Kullanılan Teknolojiler**

### **Programlama Dili & Framework**
- ☕ **Java 17** - Ana programlama dili
- 🖥️ **JavaFX 19** - Desktop GUI framework
- 🎨 **CSS3** - Stil ve tasarım

### **Veritabanı**
- 🗄️ **SQLite 3.42.0** - Gömülü veritabanı
- 📊 **JDBC** - Veritabanı bağlantısı

### **Mimari & Tasarım Desenleri**
- 🏗️ **MVC (Model-View-Controller)** - Mimari pattern
- 🔄 **DAO (Data Access Object)** - Veri erişim katmanı
- 🎯 **Singleton Pattern** - DatabaseManager için
- 📦 **FXML** - UI tanımlama

### **Build & Dependency Management**
- 🔧 **Maven 3.9+** - Build tool ve dependency management
- 📦 **Apache Commons Lang3** - Utility kütüphanesi

## 📊 **Veritabanı Yapısı**

### **Tablolar**
```sql
-- Hayvanlar tablosu
CREATE TABLE hayvanlar (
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
);

-- Sahiplendirmeler tablosu
CREATE TABLE sahiplendirmeler (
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
);

-- Gönüllüler tablosu
CREATE TABLE gonulluler (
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
);
```

## 🎨 **Arayüz Özellikleri**

### **Modern Tasarım**
- 🎨 **Material Design** ilkeli
- 📱 **Responsive** layout
- 🌈 **Gradient** renkler ve **shadow** efektleri
- ✨ **Hover** animasyonları
- 🎯 **Emoji** destekli menüler

### **Kullanıcı Deneyimi**
- 🧭 **Sezgisel navigasyon** - Sol sidebar menü
- 🔍 **Hızlı arama** ve filtreleme
- ⌨️ **Klavye kısayolları**
- 💡 **Tooltip** yardımları
- 📊 **Gerçek zamanlı** istatistikler

## 📈 **Raporlama Sistemi**

### **Mevcut Raporlar**
- 📊 **Hayvan durumu raporu** - Detaylı istatistikler
- ❤️ **Sahiplendirme istatistikleri** - Başvuru durumları
- 👥 **Personel raporu** - Çalışan bilgileri
- 💰 **Mali durum raporu** - Gider takibi
- 📈 **Trend analizleri** - Zaman bazlı veriler

### **Grafik Türleri**
- 🥧 **Pie Chart** - Hayvan türü dağılımı
- 📈 **Line Chart** - Sahiplendirme trendi
- 📊 **Bar Chart** - Veteriner istatistikleri
- 📉 **Trend grafikleri** - Aylık veriler

## 🔧 **Kurulum ve Çalıştırma**

### **Gereksinimler**
- ☕ **Java 17+** (OpenJDK veya Oracle JDK)
- 🖥️ **JavaFX SDK 19** (Otomatik indirilir)
- 🗄️ **SQLite** (JAR ile birlikte gelir)

### **Hızlı Başlangıç**
1. **Projeyi indirin**
2. **Terminal/CMD açın**
3. **Proje klasörüne gidin**
4. **Aşağıdaki komutlardan birini çalıştırın:**

```bash
# JavaFX Arayüzü (Önerilen)
java --module-path "javafx-sdk-19/lib" --add-modules javafx.controls,javafx.fxml -cp "target/classes;lib/*" com.hayvanbarinagi.HayvanBarinagiApp

# Konsol Uygulaması
java -cp "target/classes;lib/*" com.hayvanbarinagi.ConsoleApp
```

## 📁 **Proje Yapısı**
```
hayvan-barinagi-yonetim/
├── src/main/java/com/hayvanbarinagi/
│   ├── HayvanBarinagiApp.java          # Ana JavaFX uygulaması
│   ├── ConsoleApp.java                 # Konsol uygulaması
│   ├── model/                          # Veri modelleri
│   │   ├── Hayvan.java
│   │   ├── Sahiplendirme.java
│   │   └── Gonullu.java
│   ├── dao/                            # Veri erişim katmanı
│   │   ├── HayvanDAO.java
│   │   ├── SahiplendirmeDAO.java
│   │   └── GonulluDAO.java
│   ├── database/                       # Veritabanı yönetimi
│   │   └── DatabaseManager.java
│   └── ui/                             # Kullanıcı arayüzü
│       ├── MainController.java
│       ├── HomeController.java
│       ├── AnimalsController.java
│       ├── AnimalLoversController.java
│       ├── EmployeesController.java
│       ├── VetsController.java
│       ├── ManagerController.java
│       └── SheltersController.java
├── src/main/resources/
│   ├── fxml/                           # FXML arayüz dosyaları
│   │   ├── main.fxml
│   │   ├── home.fxml
│   │   ├── animals.fxml
│   │   ├── animal-lovers.fxml
│   │   ├── employees.fxml
│   │   ├── vets.fxml
│   │   ├── manager.fxml
│   │   └── shelters.fxml
│   └── css/
│       └── style.css                   # Stil dosyası
├── lib/
│   └── sqlite-jdbc-3.42.0.0.jar      # SQLite JDBC driver
├── javafx-sdk-19/                     # JavaFX SDK
├── target/classes/                     # Derlenmiş sınıflar
├── hayvan_barinagi.db                 # SQLite veritabanı
├── pom.xml                            # Maven yapılandırması
└── README.md                          # Bu dosya
```

## 🎯 **Öne Çıkan Özellikler**

### **✅ Tam Çalışır Durumda**
- 🖱️ **Tüm butonlar aktif** ve çalışır durumda
- 💾 **Veritabanı işlemleri** (CRUD) tam çalışır
- 🎨 **Modern arayüz** ile kullanıcı dostu deneyim
- 📊 **Gerçek zamanlı** veri güncellemeleri
- 🔍 **Arama ve filtreleme** özellikleri

### **🚀 Performans**
- ⚡ **Hızlı başlatma** süresi
- 💾 **Düşük bellek** kullanımı
- 🗄️ **Verimli veritabanı** sorguları
- 🎯 **Responsive** kullanıcı arayüzü

### **🔒 Güvenlik**
- 🛡️ **SQL Injection** koruması (PreparedStatement)
- ✅ **Veri doğrulama** kontrolleri
- 🔐 **Güvenli veritabanı** işlemleri

---

## 🎉 **SONUÇ**

Bu proje **tamamen çalışır durumda** bir hayvan barınağı yönetim sistemidir. Hem **konsol** hem de **JavaFX arayüzü** ile kullanılabilir. Tüm butonlar aktif, veritabanı entegrasyonu tam, modern arayüz ile kullanıcı dostu bir deneyim sunar.

**🐾 Hayvanları seviyoruz, onları koruyoruz! 🐾**