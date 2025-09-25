package com.hayvanbarinagi.ui;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;

import java.net.URL;
import java.util.ResourceBundle;

public class VetsController implements Initializable {
    
    @FXML private TextField searchField;
    @FXML private ComboBox<String> specialtyFilterCombo;
    @FXML private ComboBox<String> statusFilterCombo;
    @FXML private Label vetCountLabel;
    @FXML private Label selectedVetLabel;
    @FXML private Label totalVetsLabel;
    @FXML private Label todayAppointmentsLabel;
    @FXML private Label monthlyTreatmentsLabel;
    @FXML private Label pendingVaccinationsLabel;
    
    @FXML private TableView<?> vetsTable;
    @FXML private TableView<?> appointmentsTable;
    @FXML private TableView<?> treatmentsTable;
    @FXML private TableView<?> vaccinationsTable;
    @FXML private DatePicker appointmentDatePicker;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        setupFilters();
        loadVetData();
        loadStatistics();
    }
    
    private void setupFilters() {
        specialtyFilterCombo.setValue("Tümü");
        statusFilterCombo.setValue("Tümü");
    }
    
    private void loadVetData() {
        vetCountLabel.setText("Toplam: 0 veteriner");
        selectedVetLabel.setText("Seçili veteriner yok");
    }
    
    private void loadStatistics() {
        totalVetsLabel.setText("0");
        todayAppointmentsLabel.setText("0");
        monthlyTreatmentsLabel.setText("0");
        pendingVaccinationsLabel.setText("0");
    }
    
    @FXML
    private void addVet() {
        showVetAddDialog();
    }
    
    private void showVetAddDialog() {
        Dialog<String> dialog = new Dialog<>();
        dialog.setTitle("Yeni Veteriner Ekle");
        dialog.setHeaderText("Veteriner Bilgilerini Girin");
        
        ButtonType ekleButtonType = new ButtonType("Ekle", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(ekleButtonType, ButtonType.CANCEL);
        
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new javafx.geometry.Insets(20, 150, 10, 10));
        
        TextField adField = new TextField();
        TextField soyadField = new TextField();
        ComboBox<String> uzmanlikCombo = new ComboBox<>();
        uzmanlikCombo.getItems().addAll("Genel Veteriner", "Cerrahi", "İç Hastalıklar", 
                                       "Ortopedi", "Dermatoloji", "Kardiyoloji");
        uzmanlikCombo.setValue("Genel Veteriner");
        TextField lisansField = new TextField();
        TextField telefonField = new TextField();
        TextField emailField = new TextField();
        TextField deneyimField = new TextField();
        deneyimField.setPromptText("Yıl");
        
        grid.add(new Label("Ad:"), 0, 0);
        grid.add(adField, 1, 0);
        grid.add(new Label("Soyad:"), 0, 1);
        grid.add(soyadField, 1, 1);
        grid.add(new Label("Uzmanlık:"), 0, 2);
        grid.add(uzmanlikCombo, 1, 2);
        grid.add(new Label("Lisans No:"), 0, 3);
        grid.add(lisansField, 1, 3);
        grid.add(new Label("Telefon:"), 0, 4);
        grid.add(telefonField, 1, 4);
        grid.add(new Label("E-posta:"), 0, 5);
        grid.add(emailField, 1, 5);
        grid.add(new Label("Deneyim (Yıl):"), 0, 6);
        grid.add(deneyimField, 1, 6);
        
        dialog.getDialogPane().setContent(grid);
        
        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == ekleButtonType) {
                if (!adField.getText().trim().isEmpty() && !soyadField.getText().trim().isEmpty()) {
                    return "Dr. " + adField.getText().trim() + " " + soyadField.getText().trim();
                }
            }
            return null;
        });
        
        dialog.showAndWait().ifPresent(tamAd -> {
            if (tamAd != null) {
                showInfo("Başarılı", tamAd + " başarıyla eklendi!");
                loadVetData();
            }
        });
    }
    
    @FXML
    private void searchVets() {
        showInfo("Bilgi", "Veteriner arama özelliği yakında eklenecek.");
    }
    
    @FXML
    private void clearFilters() {
        searchField.clear();
        specialtyFilterCombo.setValue("Tümü");
        statusFilterCombo.setValue("Tümü");
    }
    
    @FXML
    private void viewVetDetails() {
        showInfo("Bilgi", "Veteriner detayları özelliği yakında eklenecek.");
    }
    
    @FXML
    private void editVet() {
        showInfo("Bilgi", "Veteriner düzenleme özelliği yakında eklenecek.");
    }
    
    @FXML
    private void scheduleAppointment() {
        showInfo("Bilgi", "Randevu planlama özelliği yakında eklenecek.");
    }
    
    @FXML
    private void viewVetSchedule() {
        showInfo("Bilgi", "Program görüntüleme özelliği yakında eklenecek.");
    }
    
    @FXML
    private void deleteVet() {
        showInfo("Bilgi", "Veteriner silme özelliği yakında eklenecek.");
    }
    
    @FXML
    private void exportVets() {
        showInfo("Bilgi", "Dışa aktarma özelliği yakında eklenecek.");
    }
    
    @FXML
    private void refreshTable() {
        loadVetData();
    }
    
    @FXML
    private void addAppointment() {
        showInfo("Bilgi", "Randevu ekleme özelliği yakında eklenecek.");
    }
    
    @FXML
    private void addTreatmentRecord() {
        showInfo("Bilgi", "Tedavi kaydı ekleme özelliği yakında eklenecek.");
    }
    
    @FXML
    private void addVaccination() {
        showInfo("Bilgi", "Aşı kaydı ekleme özelliği yakında eklenecek.");
    }
    
    private void showInfo(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}