package com.hayvanbarinagi.ui;

import com.hayvanbarinagi.dao.SahiplendirmeDAO;
import com.hayvanbarinagi.model.Sahiplendirme;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;

import java.net.URL;
import java.sql.SQLException;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.ResourceBundle;

public class AnimalLoversController implements Initializable {
    
    @FXML private TextField searchField;
    @FXML private ComboBox<String> statusFilterCombo;
    @FXML private Label adoptionCountLabel;
    @FXML private Label adoptedCountLabel;
    @FXML private Label totalApplicationsLabel;
    @FXML private Label approvedApplicationsLabel;
    @FXML private Label pendingApplicationsStatsLabel;
    
    @FXML private TableView<Sahiplendirme> adoptionsTable;
    @FXML private TableColumn<Sahiplendirme, Integer> adoptionIdColumn;
    @FXML private TableColumn<Sahiplendirme, String> animalNameColumn;
    @FXML private TableColumn<Sahiplendirme, String> ownerNameColumn;
    @FXML private TableColumn<Sahiplendirme, String> phoneColumn;
    @FXML private TableColumn<Sahiplendirme, String> emailColumn;
    @FXML private TableColumn<Sahiplendirme, String> applicationDateColumn;
    @FXML private TableColumn<Sahiplendirme, String> adoptionStatusColumn;
    
    @FXML private TableView<Sahiplendirme> adoptedAnimalsTable;
    @FXML private Label selectedAdoptionLabel;
    
    private SahiplendirmeDAO sahiplendirmeDAO;
    private ObservableList<Sahiplendirme> sahiplendirmeListesi;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        sahiplendirmeDAO = new SahiplendirmeDAO();
        sahiplendirmeListesi = FXCollections.observableArrayList();
        
        setupTableColumns();
        setupFilters();
        loadAdoptions();
        loadStatistics();
    }
    
    private void setupTableColumns() {
        adoptionIdColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        ownerNameColumn.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleStringProperty(cellData.getValue().getTamAd()));
        phoneColumn.setCellValueFactory(new PropertyValueFactory<>("telefon"));
        emailColumn.setCellValueFactory(new PropertyValueFactory<>("email"));
        
        applicationDateColumn.setCellValueFactory(cellData -> {
            if (cellData.getValue().getSahiplendirmeTarihi() != null) {
                return new javafx.beans.property.SimpleStringProperty(
                    cellData.getValue().getSahiplendirmeTarihi().format(DateTimeFormatter.ofPattern("dd.MM.yyyy"))
                );
            }
            return new javafx.beans.property.SimpleStringProperty("");
        });
        
        adoptionStatusColumn.setCellValueFactory(cellData -> {
            String status = cellData.getValue().isOnaylandi() ? "Onaylandı" : "Bekliyor";
            return new javafx.beans.property.SimpleStringProperty(status);
        });
    }
    
    private void setupFilters() {
        statusFilterCombo.setItems(FXCollections.observableArrayList("Tümü", "Bekliyor", "Onaylandı", "Reddedildi"));
        statusFilterCombo.setValue("Tümü");
    }
    
    private void loadAdoptions() {
        try {
            List<Sahiplendirme> sahiplendirmeler = sahiplendirmeDAO.tumunuGetir();
            sahiplendirmeListesi.clear();
            sahiplendirmeListesi.addAll(sahiplendirmeler);
            adoptionsTable.setItems(sahiplendirmeListesi);
            adoptionCountLabel.setText("Toplam: " + sahiplendirmeListesi.size() + " başvuru");
        } catch (SQLException e) {
            showError("Veri Yükleme Hatası", "Sahiplendirmeler yüklenirken hata oluştu: " + e.getMessage());
        }
    }
    
    private void loadStatistics() {
        try {
            List<Sahiplendirme> tumBasvurular = sahiplendirmeDAO.tumunuGetir();
            long onaylananSayi = tumBasvurular.stream().filter(Sahiplendirme::isOnaylandi).count();
            long bekleyenSayi = tumBasvurular.stream().filter(s -> !s.isOnaylandi()).count();
            
            totalApplicationsLabel.setText(String.valueOf(tumBasvurular.size()));
            approvedApplicationsLabel.setText(String.valueOf(onaylananSayi));
            pendingApplicationsStatsLabel.setText(String.valueOf(bekleyenSayi));
            
        } catch (SQLException e) {
            showError("İstatistik Hatası", "İstatistikler yüklenirken hata oluştu: " + e.getMessage());
        }
    }
    
    @FXML
    private void addAdoptionRequest() {
        try {
            com.hayvanbarinagi.dao.HayvanDAO hayvanDAO = new com.hayvanbarinagi.dao.HayvanDAO();
            List<com.hayvanbarinagi.model.Hayvan> mevcutHayvanlar = hayvanDAO.sahiplendirilebilirHayvanlar();
            
            if (mevcutHayvanlar.isEmpty()) {
                showWarning("Uyarı", "Şu anda sahiplendirilebilir hayvan bulunmuyor.");
                return;
            }
            
            Dialog<Sahiplendirme> dialog = new Dialog<>();
            dialog.setTitle("Yeni Sahiplendirme Başvurusu");
            dialog.setHeaderText("Sahiplendirme Başvuru Bilgileri");
            
            ButtonType ekleButtonType = new ButtonType("Başvuru Yap", ButtonBar.ButtonData.OK_DONE);
            dialog.getDialogPane().getButtonTypes().addAll(ekleButtonType, ButtonType.CANCEL);
            
            GridPane grid = new GridPane();
            grid.setHgap(10);
            grid.setVgap(10);
            grid.setPadding(new javafx.geometry.Insets(20, 150, 10, 10));
            
            ComboBox<com.hayvanbarinagi.model.Hayvan> hayvanCombo = new ComboBox<>();
            hayvanCombo.getItems().addAll(mevcutHayvanlar);
            hayvanCombo.setConverter(new javafx.util.StringConverter<com.hayvanbarinagi.model.Hayvan>() {
                @Override
                public String toString(com.hayvanbarinagi.model.Hayvan hayvan) {
                    return hayvan != null ? hayvan.getAd() + " (" + hayvan.getTur() + ")" : "";
                }
                @Override
                public com.hayvanbarinagi.model.Hayvan fromString(String string) { return null; }
            });
            
            TextField adField = new TextField();
            adField.setPromptText("Sahip adı");
            TextField soyadField = new TextField();
            soyadField.setPromptText("Sahip soyadı");
            TextField telefonField = new TextField();
            telefonField.setPromptText("Telefon numarası");
            TextField emailField = new TextField();
            emailField.setPromptText("E-posta adresi");
            TextArea adresArea = new TextArea();
            adresArea.setPromptText("Adres");
            adresArea.setPrefRowCount(2);
            TextField kimlikField = new TextField();
            kimlikField.setPromptText("Kimlik numarası");
            TextField meslekField = new TextField();
            meslekField.setPromptText("Meslek");
            
            grid.add(new Label("Hayvan:"), 0, 0);
            grid.add(hayvanCombo, 1, 0);
            grid.add(new Label("Ad:"), 0, 1);
            grid.add(adField, 1, 1);
            grid.add(new Label("Soyad:"), 0, 2);
            grid.add(soyadField, 1, 2);
            grid.add(new Label("Telefon:"), 0, 3);
            grid.add(telefonField, 1, 3);
            grid.add(new Label("E-posta:"), 0, 4);
            grid.add(emailField, 1, 4);
            grid.add(new Label("Kimlik No:"), 0, 5);
            grid.add(kimlikField, 1, 5);
            grid.add(new Label("Meslek:"), 0, 6);
            grid.add(meslekField, 1, 6);
            grid.add(new Label("Adres:"), 0, 7);
            grid.add(adresArea, 1, 7);
            
            dialog.getDialogPane().setContent(grid);
            
            dialog.setResultConverter(dialogButton -> {
                if (dialogButton == ekleButtonType) {
                    if (hayvanCombo.getValue() != null && !adField.getText().trim().isEmpty()) {
                        Sahiplendirme sahiplendirme = new Sahiplendirme();
                        sahiplendirme.setHayvanId(hayvanCombo.getValue().getId());
                        sahiplendirme.setSahipAdi(adField.getText().trim());
                        sahiplendirme.setSahipSoyadi(soyadField.getText().trim());
                        sahiplendirme.setTelefon(telefonField.getText().trim());
                        sahiplendirme.setEmail(emailField.getText().trim());
                        sahiplendirme.setAdres(adresArea.getText().trim());
                        sahiplendirme.setKimlikNo(kimlikField.getText().trim());
                        sahiplendirme.setMeslek(meslekField.getText().trim());
                        sahiplendirme.setSahiplendirmeTarihi(java.time.LocalDate.now());
                        return sahiplendirme;
                    }
                }
                return null;
            });
            
            dialog.showAndWait().ifPresent(sahiplendirme -> {
                if (sahiplendirme != null) {
                    try {
                        sahiplendirmeDAO.ekle(sahiplendirme);
                        loadAdoptions();
                        loadStatistics();
                        showInfo("Başarılı", "Sahiplendirme başvurusu başarıyla kaydedildi!");
                    } catch (SQLException e) {
                        showError("Veritabanı Hatası", "Başvuru kaydedilirken hata: " + e.getMessage());
                    }
                }
            });
            
        } catch (SQLException e) {
            showError("Veri Hatası", "Hayvanlar yüklenirken hata: " + e.getMessage());
        }
    }
    
    @FXML
    private void searchAdoptions() {
        showInfo("Arama", "Arama özelliği yakında eklenecek.");
    }
    
    @FXML
    private void clearFilters() {
        searchField.clear();
        statusFilterCombo.setValue("Tümü");
        loadAdoptions();
    }
    
    @FXML
    private void viewAdoptionDetails() {
        showInfo("Detay", "Detay görüntüleme özelliği yakında eklenecek.");
    }
    
    @FXML
    private void editAdoption() {
        Sahiplendirme selected = adoptionsTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showWarning("Uyarı", "Lütfen düzenlemek için bir başvuru seçin.");
            return;
        }
        
        Dialog<Sahiplendirme> dialog = new Dialog<>();
        dialog.setTitle("Sahiplendirme Düzenle");
        dialog.setHeaderText("Başvuru Bilgilerini Düzenleyin");
        
        ButtonType guncelleButtonType = new ButtonType("Güncelle", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(guncelleButtonType, ButtonType.CANCEL);
        
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new javafx.geometry.Insets(20, 150, 10, 10));
        
        TextField adField = new TextField(selected.getSahipAdi());
        TextField soyadField = new TextField(selected.getSahipSoyadi());
        TextField telefonField = new TextField(selected.getTelefon());
        TextField emailField = new TextField(selected.getEmail());
        TextArea adresArea = new TextArea(selected.getAdres());
        adresArea.setPrefRowCount(2);
        TextField kimlikField = new TextField(selected.getKimlikNo());
        TextField meslekField = new TextField(selected.getMeslek());
        
        grid.add(new Label("Ad:"), 0, 0);
        grid.add(adField, 1, 0);
        grid.add(new Label("Soyad:"), 0, 1);
        grid.add(soyadField, 1, 1);
        grid.add(new Label("Telefon:"), 0, 2);
        grid.add(telefonField, 1, 2);
        grid.add(new Label("E-posta:"), 0, 3);
        grid.add(emailField, 1, 3);
        grid.add(new Label("Kimlik No:"), 0, 4);
        grid.add(kimlikField, 1, 4);
        grid.add(new Label("Meslek:"), 0, 5);
        grid.add(meslekField, 1, 5);
        grid.add(new Label("Adres:"), 0, 6);
        grid.add(adresArea, 1, 6);
        
        dialog.getDialogPane().setContent(grid);
        
        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == guncelleButtonType) {
                selected.setSahipAdi(adField.getText().trim());
                selected.setSahipSoyadi(soyadField.getText().trim());
                selected.setTelefon(telefonField.getText().trim());
                selected.setEmail(emailField.getText().trim());
                selected.setAdres(adresArea.getText().trim());
                selected.setKimlikNo(kimlikField.getText().trim());
                selected.setMeslek(meslekField.getText().trim());
                return selected;
            }
            return null;
        });
        
        dialog.showAndWait().ifPresent(sahiplendirme -> {
            if (sahiplendirme != null) {
                try {
                    sahiplendirmeDAO.guncelle(sahiplendirme);
                    loadAdoptions();
                    showInfo("Başarılı", "Başvuru başarıyla güncellendi!");
                } catch (SQLException e) {
                    showError("Veritabanı Hatası", "Başvuru güncellenirken hata: " + e.getMessage());
                }
            }
        });
    }
    
    @FXML
    private void approveAdoption() {
        Sahiplendirme selected = adoptionsTable.getSelectionModel().getSelectedItem();
        if (selected != null && !selected.isOnaylandi()) {
            try {
                sahiplendirmeDAO.onayla(selected.getId());
                loadAdoptions();
                loadStatistics();
                showInfo("Başarılı", "Sahiplendirme başvurusu onaylandı.");
            } catch (SQLException e) {
                showError("Onaylama Hatası", "Başvuru onaylanırken hata oluştu: " + e.getMessage());
            }
        } else {
            showWarning("Uyarı", "Lütfen onaylanmamış bir başvuru seçin.");
        }
    }
    
    @FXML
    private void rejectAdoption() {
        showInfo("Reddetme", "Reddetme özelliği yakında eklenecek.");
    }
    
    @FXML
    private void exportAdoptions() {
        showInfo("Dışa Aktarma", "Başvuru listesi dışa aktarılıyor...");
    }
    
    @FXML
    private void refreshAdoptionTable() {
        loadAdoptions();
        loadStatistics();
    }
    
    @FXML
    private void exportAdoptedAnimals() {
        showInfo("Dışa Aktarma", "Sahiplendirilmiş hayvan listesi dışa aktarılıyor...");
    }
    
    @FXML
    private void refreshAdoptedTable() {
        loadAdoptions();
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