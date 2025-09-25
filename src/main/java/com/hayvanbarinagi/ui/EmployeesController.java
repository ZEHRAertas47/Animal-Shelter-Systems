package com.hayvanbarinagi.ui;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;

import java.net.URL;
import java.util.ResourceBundle;

public class EmployeesController implements Initializable {
    
    @FXML private TextField searchField;
    @FXML private ComboBox<String> departmentFilterCombo;
    @FXML private ComboBox<String> statusFilterCombo;
    @FXML private Label employeeCountLabel;
    @FXML private Label selectedEmployeeLabel;
    @FXML private Label totalEmployeesLabel;
    @FXML private Label activeEmployeesLabel;
    @FXML private Label pendingTasksLabel;
    @FXML private Label todayShiftsLabel;
    
    @FXML private TableView<?> employeesTable;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        setupFilters();
        loadEmployeeData();
        loadStatistics();
    }
    
    private void setupFilters() {
        departmentFilterCombo.setItems(FXCollections.observableArrayList(
            "Tümü", "Veteriner", "Bakım", "Yönetim", "Temizlik", "Güvenlik"
        ));
        departmentFilterCombo.setValue("Tümü");
        
        statusFilterCombo.setItems(FXCollections.observableArrayList(
            "Tümü", "Aktif", "Pasif", "İzinli"
        ));
        statusFilterCombo.setValue("Tümü");
    }
    
    private void loadEmployeeData() {
        employeeCountLabel.setText("Toplam: 0 çalışan");
        selectedEmployeeLabel.setText("Seçili çalışan yok");
    }
    
    private void loadStatistics() {
        totalEmployeesLabel.setText("0");
        activeEmployeesLabel.setText("0");
        pendingTasksLabel.setText("0");
        todayShiftsLabel.setText("0");
    }
    
    @FXML
    private void addEmployee() {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Yeni Çalışan Ekle");
        dialog.setHeaderText("Çalışan Bilgileri");
        dialog.setContentText("Çalışan adı:");
        
        dialog.showAndWait().ifPresent(ad -> {
            if (!ad.trim().isEmpty()) {
                showInfo("Başarılı", ad + " adlı çalışan başarıyla eklendi!");
                loadEmployeeData();
            }
        });
    }
    
    @FXML
    private void searchEmployees() {
        showInfo("Arama", "Çalışan arama özelliği yakında eklenecek.");
    }
    
    @FXML
    private void clearFilters() {
        searchField.clear();
        departmentFilterCombo.setValue("Tümü");
        statusFilterCombo.setValue("Tümü");
    }
    
    @FXML
    private void viewEmployeeDetails() {
        showInfo("Detay", "Çalışan detayları özelliği yakında eklenecek.");
    }
    
    @FXML
    private void editEmployee() {
        showInfo("Düzenleme", "Çalışan düzenleme özelliği yakında eklenecek.");
    }
    
    @FXML
    private void assignTask() {
        showInfo("Görev", "Görev atama özelliği yakında eklenecek.");
    }
    
    @FXML
    private void deleteEmployee() {
        showInfo("Silme", "Çalışan silme özelliği yakında eklenecek.");
    }
    
    @FXML
    private void exportEmployees() {
        showInfo("Dışa Aktarma", "Çalışan listesi dışa aktarılıyor...");
    }
    
    @FXML
    private void refreshTable() {
        loadEmployeeData();
    }
    
    private void showInfo(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}