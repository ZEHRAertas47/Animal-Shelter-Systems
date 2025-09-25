package com.hayvanbarinagi.ui;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;

import java.net.URL;
import java.util.ResourceBundle;

public class SheltersController implements Initializable {
    
    @FXML private TextField searchField;
    @FXML private ComboBox<String> cityFilterCombo;
    @FXML private ComboBox<String> statusFilterCombo;
    @FXML private Label shelterCountLabel;
    @FXML private Label selectedShelterLabel;
    
    @FXML private Label totalSheltersLabel;
    @FXML private Label totalCapacityLabel;
    @FXML private Label totalOccupiedLabel;
    @FXML private Label averageOccupancyLabel;
    
    @FXML private TableView<?> sheltersTable;
    @FXML private TableView<?> capacityTable;
    @FXML private TableView<?> transfersTable;
    @FXML private ListView<String> locationListView;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        setupFilters();
        loadShelterData();
        loadStatistics();
        loadLocations();
    }
    
    private void setupFilters() {
        statusFilterCombo.setValue("Tümü");
    }
    
    private void loadShelterData() {
        shelterCountLabel.setText("Toplam: 0 barınak");
        selectedShelterLabel.setText("Seçili barınak yok");
    }
    
    private void loadStatistics() {
        totalSheltersLabel.setText("0");
        totalCapacityLabel.setText("0");
        totalOccupiedLabel.setText("0");
        averageOccupancyLabel.setText("0%");
    }
    
    private void loadLocations() {
        locationListView.getItems().addAll(
            "📍 Ana Barınak - İstanbul/Kadıköy",
            "📍 Şube Barınak - İstanbul/Beşiktaş",
            "📍 Geçici Barınak - İstanbul/Şişli"
        );
    }
    
    @FXML
    private void addShelter() {
        showShelterAddDialog();
    }
    
    private void showShelterAddDialog() {
        Dialog<String> dialog = new Dialog<>();
        dialog.setTitle("Yeni Barınak Ekle");
        dialog.setHeaderText("Barınak Bilgilerini Girin");
        
        ButtonType ekleButtonType = new ButtonType("Ekle", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(ekleButtonType, ButtonType.CANCEL);
        
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new javafx.geometry.Insets(20, 150, 10, 10));
        
        TextField adField = new TextField();
        TextField sehirField = new TextField();
        TextField ilceField = new TextField();
        TextField kapasiteField = new TextField();
        TextField telefonField = new TextField();
        TextArea adresArea = new TextArea();
        adresArea.setPrefRowCount(2);
        
        grid.add(new Label("Barınak Adı:"), 0, 0);
        grid.add(adField, 1, 0);
        grid.add(new Label("Şehir:"), 0, 1);
        grid.add(sehirField, 1, 1);
        grid.add(new Label("İlçe:"), 0, 2);
        grid.add(ilceField, 1, 2);
        grid.add(new Label("Kapasite:"), 0, 3);
        grid.add(kapasiteField, 1, 3);
        grid.add(new Label("Telefon:"), 0, 4);
        grid.add(telefonField, 1, 4);
        grid.add(new Label("Adres:"), 0, 5);
        grid.add(adresArea, 1, 5);
        
        dialog.getDialogPane().setContent(grid);
        
        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == ekleButtonType) {
                if (!adField.getText().trim().isEmpty()) {
                    return adField.getText().trim();
                }
            }
            return null;
        });
        
        dialog.showAndWait().ifPresent(barinakAdi -> {
            if (barinakAdi != null) {
                showInfo("Başarılı", barinakAdi + " barınağı başarıyla eklendi!");
                loadShelterData();
            }
        });
    }
    
    @FXML
    private void searchShelters() {
        showInfo("Bilgi", "Barınak arama özelliği yakında eklenecek.");
    }
    
    @FXML
    private void clearFilters() {
        searchField.clear();
        cityFilterCombo.setValue(null);
        statusFilterCombo.setValue("Tümü");
    }
    
    @FXML
    private void viewShelterDetails() {
        showInfo("Bilgi", "Barınak detayları özelliği yakında eklenecek.");
    }
    
    @FXML
    private void editShelter() {
        showInfo("Bilgi", "Barınak düzenleme özelliği yakında eklenecek.");
    }
    
    @FXML
    private void viewShelterAnimals() {
        showInfo("Bilgi", "Barınak hayvanları özelliği yakında eklenecek.");
    }
    
    @FXML
    private void transferAnimal() {
        showInfo("Bilgi", "Hayvan transfer özelliği yakında eklenecek.");
    }
    
    @FXML
    private void deleteShelter() {
        showInfo("Bilgi", "Barınak silme özelliği yakında eklenecek.");
    }
    
    @FXML
    private void exportShelters() {
        showInfo("Bilgi", "Dışa aktarma özelliği yakında eklenecek.");
    }
    
    @FXML
    private void refreshTable() {
        loadShelterData();
        loadStatistics();
    }
    
    @FXML
    private void newTransfer() {
        showInfo("Bilgi", "Yeni transfer özelliği yakında eklenecek.");
    }
    
    @FXML
    private void refreshMap() {
        showInfo("Bilgi", "Harita yenileme özelliği yakında eklenecek.");
    }
    
    @FXML
    private void loadMap() {
        showInfo("Bilgi", "Harita yükleme özelliği yakında eklenecek.");
    }
    
    private void showInfo(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}