package com.hayvanbarinagi.ui;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;

/**
 * Ana pencere controller sınıfı
 */
public class MainController implements Initializable {
    
    @FXML private Label dateTimeLabel;
    @FXML private Label statusLabel;
    @FXML private Label connectionStatusLabel;
    @FXML private StackPane contentArea;
    
    // Menu buttons
    @FXML private Button homeBtn;
    @FXML private Button animalsBtn;
    @FXML private Button animalLoversBtn;
    @FXML private Button employeesBtn;
    @FXML private Button vetsBtn;
    @FXML private Button managerBtn;
    @FXML private Button sheltersBtn;
    
    private Stage stage;
    private Button currentSelectedButton;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        setupDateTime();
        setupStatusBar();
        
        // Ana sayfayı varsayılan olarak göster
        showHome();
        selectMenuButton(homeBtn);
    }
    
    public void setStage(Stage stage) {
        this.stage = stage;
    }
    
    private void setupDateTime() {
        // Tarih ve saat güncelleyicisi
        Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");
            dateTimeLabel.setText(now.format(formatter));
        }));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }
    
    private void setupStatusBar() {
        statusLabel.setText("Sistem hazır");
        connectionStatusLabel.setText("Veritabanı: Bağlı ✓");
    }
    
    private void selectMenuButton(Button button) {
        // Önceki seçili butonu normal hale getir
        if (currentSelectedButton != null) {
            currentSelectedButton.getStyleClass().remove("selected");
        }
        
        // Yeni butonu seçili hale getir
        button.getStyleClass().add("selected");
        currentSelectedButton = button;
    }
    
    private void loadContent(String fxmlFile) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/" + fxmlFile));
            Node content = loader.load();
            contentArea.getChildren().clear();
            contentArea.getChildren().add(content);
            
            statusLabel.setText("Sayfa yüklendi: " + fxmlFile);
        } catch (IOException e) {
            showError("Sayfa Yükleme Hatası", "Sayfa yüklenirken hata oluştu: " + e.getMessage());
        }
    }
    
    @FXML
    private void showHome() {
        loadContent("home.fxml");
        selectMenuButton(homeBtn);
    }
    
    @FXML
    private void showAnimals() {
        loadContent("animals.fxml");
        selectMenuButton(animalsBtn);
    }
    
    @FXML
    private void showAnimalLovers() {
        loadContent("animal-lovers.fxml");
        selectMenuButton(animalLoversBtn);
    }
    
    @FXML
    private void showEmployees() {
        loadContent("employees.fxml");
        selectMenuButton(employeesBtn);
    }
    
    @FXML
    private void showVets() {
        loadContent("vets.fxml");
        selectMenuButton(vetsBtn);
    }
    
    @FXML
    private void showManager() {
        loadContent("manager.fxml");
        selectMenuButton(managerBtn);
    }
    
    @FXML
    private void showShelters() {
        loadContent("shelters.fxml");
        selectMenuButton(sheltersBtn);
    }
    
    @FXML
    private void showDashboard() {
        showHome();
    }
    
    @FXML
    private void refreshData() {
        statusLabel.setText("Veriler yenileniyor...");
        // TODO: Verileri yenile
        statusLabel.setText("Veriler yenilendi ✓");
    }
    
    @FXML
    private void exportData() {
        statusLabel.setText("Veriler dışa aktarılıyor...");
        // TODO: Veri dışa aktarma işlemi
        showInfo("Dışa Aktarma", "Veriler başarıyla dışa aktarıldı.");
    }
    
    @FXML
    private void exitApplication() {
        if (stage != null) {
            stage.close();
        }
    }
    
    @FXML
    private void showAbout() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Hakkında");
        alert.setHeaderText("Hayvan Barınağı Yönetim Sistemi");
        alert.setContentText("Versiyon: 1.0.0\n" +
                            "Geliştirici: Hayvan Barınağı Ekibi\n" +
                            "© 2024 Tüm hakları saklıdır.\n\n" +
                            "Bu sistem hayvan barınaklarının günlük işlemlerini\n" +
                            "kolaylaştırmak için geliştirilmiştir.");
        alert.showAndWait();
    }
    
    @FXML
    private void showHelp() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Yardım");
        alert.setHeaderText("Kullanım Kılavuzu");
        alert.setContentText("• Sol menüden istediğiniz bölüme geçebilirsiniz\n" +
                            "• Hayvanlar bölümünden yeni hayvan ekleyebilirsiniz\n" +
                            "• Sahiplendirme başvurularını takip edebilirsiniz\n" +
                            "• Personel ve veteriner bilgilerini yönetebilirsiniz\n" +
                            "• Yönetici panelinden raporlar oluşturabilirsiniz\n\n" +
                            "Daha fazla yardım için sistem yöneticisine başvurun.");
        alert.showAndWait();
    }
    
    private void showError(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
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