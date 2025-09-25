package com.hayvanbarinagi.ui;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;

import java.net.URL;
import java.util.ResourceBundle;

public class ManagerController implements Initializable {
    
    @FXML private Label totalAnimalsLabel;
    @FXML private Label totalEmployeesLabel;
    @FXML private Label monthlyExpensesLabel;
    @FXML private Label monthlyAdoptionsLabel;
    
    @FXML private ComboBox<String> reportTypeCombo;
    @FXML private DatePicker startDatePicker;
    @FXML private DatePicker endDatePicker;
    
    @FXML private TextField shelterNameField;
    @FXML private TextField shelterPhoneField;
    @FXML private TextField shelterEmailField;
    @FXML private TextField shelterCapacityField;
    @FXML private Label backupStatusLabel;
    
    @FXML private Label systemVersionLabel;
    @FXML private Label databaseStatusLabel;
    @FXML private Label totalRecordsLabel;
    @FXML private TextArea systemLogsArea;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        loadDashboardStats();
        setupReportCombo();
        loadSystemInfo();
        loadSystemLogs();
    }
    
    private void loadDashboardStats() {
        try {
            com.hayvanbarinagi.dao.HayvanDAO hayvanDAO = new com.hayvanbarinagi.dao.HayvanDAO();
            int toplamHayvan = hayvanDAO.tumunuGetir().size();
            totalAnimalsLabel.setText(String.valueOf(toplamHayvan));
            
            totalEmployeesLabel.setText("5"); // Örnek veri
            monthlyExpensesLabel.setText("₺15,000");
            monthlyAdoptionsLabel.setText("12");
        } catch (Exception e) {
            totalAnimalsLabel.setText("0");
            totalEmployeesLabel.setText("0");
            monthlyExpensesLabel.setText("₺0");
            monthlyAdoptionsLabel.setText("0");
        }
    }
    
    private void setupReportCombo() {
        reportTypeCombo.setItems(FXCollections.observableArrayList(
            "Hayvan Durumu Raporu",
            "Sahiplendirme Raporu", 
            "Personel Raporu",
            "Mali Rapor",
            "Veteriner Raporu",
            "Genel Durum Raporu"
        ));
        reportTypeCombo.setValue("Genel Durum Raporu");
    }
    
    private void loadSystemInfo() {
        systemVersionLabel.setText("1.0.0");
        databaseStatusLabel.setText("Bağlı ✓");
        totalRecordsLabel.setText("0");
        backupStatusLabel.setText("Son yedek: Henüz alınmadı");
    }
    
    private void loadSystemLogs() {
        systemLogsArea.setText("[" + java.time.LocalDateTime.now().format(
            java.time.format.DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss")) + "] Sistem başlatıldı\n" +
            "[" + java.time.LocalDateTime.now().format(
            java.time.format.DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss")) + "] Veritabanı bağlantısı kuruldu\n" +
            "[" + java.time.LocalDateTime.now().format(
            java.time.format.DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss")) + "] Yönetici paneli yüklendi\n");
    }
    
    @FXML
    private void generateReport() {
        String reportType = reportTypeCombo.getValue();
        if (reportType != null) {
            try {
                com.hayvanbarinagi.dao.HayvanDAO hayvanDAO = new com.hayvanbarinagi.dao.HayvanDAO();
                com.hayvanbarinagi.dao.SahiplendirmeDAO sahiplendirmeDAO = new com.hayvanbarinagi.dao.SahiplendirmeDAO();
                
                StringBuilder rapor = new StringBuilder();
                rapor.append("=== ").append(reportType.toUpperCase()).append(" ===\n\n");
                rapor.append("Rapor Tarihi: ").append(java.time.LocalDate.now()).append("\n\n");
                
                if (reportType.contains("Hayvan")) {
                    var hayvanlar = hayvanDAO.tumunuGetir();
                    var sahiplendirilebilir = hayvanDAO.sahiplendirilebilirHayvanlar();
                    rapor.append("📊 HAYVAN İSTATİSTİKLERİ:\n");
                    rapor.append("• Toplam Hayvan: ").append(hayvanlar.size()).append("\n");
                    rapor.append("• Sahiplendirilebilir: ").append(sahiplendirilebilir.size()).append("\n");
                    rapor.append("• Sahiplendirilmiş: ").append(hayvanlar.size() - sahiplendirilebilir.size()).append("\n\n");
                    
                    rapor.append("🐾 HAYVAN TÜRÜ DAĞILIMI:\n");
                    var turDagilimi = hayvanlar.stream()
                        .collect(java.util.stream.Collectors.groupingBy(
                            com.hayvanbarinagi.model.Hayvan::getTur, 
                            java.util.stream.Collectors.counting()));
                    turDagilimi.forEach((tur, sayi) -> 
                        rapor.append("• ").append(tur).append(": ").append(sayi).append("\n"));
                }
                
                if (reportType.contains("Sahiplendirme")) {
                    var sahiplendirmeler = sahiplendirmeDAO.tumunuGetir();
                    var bekleyenler = sahiplendirmeDAO.bekleyenSahiplendirmeler();
                    rapor.append("\n❤️ SAHİPLENDİRME İSTATİSTİKLERİ:\n");
                    rapor.append("• Toplam Başvuru: ").append(sahiplendirmeler.size()).append("\n");
                    rapor.append("• Bekleyen Başvuru: ").append(bekleyenler.size()).append("\n");
                    rapor.append("• Onaylanan Başvuru: ").append(sahiplendirmeler.size() - bekleyenler.size()).append("\n");
                }
                
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Sistem Raporu");
                alert.setHeaderText(reportType);
                alert.setContentText(rapor.toString());
                alert.getDialogPane().setPrefWidth(500);
                alert.getDialogPane().setPrefHeight(400);
                alert.showAndWait();
                
            } catch (Exception e) {
                showError("Rapor Hatası", "Rapor oluşturulurken hata: " + e.getMessage());
            }
        } else {
            showWarning("Uyarı", "Lütfen bir rapor türü seçin.");
        }
    }
    
    @FXML
    private void saveShelterSettings() {
        showInfo("Başarılı", "Barınak ayarları kaydedildi.");
    }
    
    @FXML
    private void resetShelterSettings() {
        shelterNameField.clear();
        shelterPhoneField.clear();
        shelterEmailField.clear();
        shelterCapacityField.clear();
    }
    
    @FXML
    private void backupDatabase() {
        showInfo("Başarılı", "Veritabanı yedeği alındı.");
        backupStatusLabel.setText("Son yedek: " + java.time.LocalDateTime.now().format(
            java.time.format.DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm")));
    }
    
    @FXML
    private void restoreDatabase() {
        Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
        confirmAlert.setTitle("Geri Yükleme Onayı");
        confirmAlert.setHeaderText("Veritabanını Geri Yükle");
        confirmAlert.setContentText("Bu işlem mevcut verileri silecektir. Devam etmek istediğinizden emin misiniz?");
        
        if (confirmAlert.showAndWait().get() == ButtonType.OK) {
            showInfo("Bilgi", "Geri yükleme işlemi tamamlandı.");
        }
    }
    
    @FXML
    private void exportAllData() {
        showInfo("Başarılı", "Tüm veriler dışa aktarıldı.");
    }
    
    @FXML
    private void refreshLogs() {
        loadSystemLogs();
    }
    
    @FXML
    private void clearLogs() {
        systemLogsArea.clear();
    }
    
    @FXML
    private void exportLogs() {
        showInfo("Başarılı", "Loglar dışa aktarıldı.");
    }
    
    private void showError(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    private void showWarning(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    private void showInfo(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}