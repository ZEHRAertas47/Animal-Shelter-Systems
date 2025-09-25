package com.hayvanbarinagi.ui;

import com.hayvanbarinagi.dao.HayvanDAO;
import com.hayvanbarinagi.model.Hayvan;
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

public class AnimalsController implements Initializable {
    
    @FXML private TextField searchField;
    @FXML private Label animalCountLabel;
    @FXML private TableView<Hayvan> animalsTable;
    @FXML private TableColumn<Hayvan, Integer> idColumn;
    @FXML private TableColumn<Hayvan, String> nameColumn;
    @FXML private TableColumn<Hayvan, String> typeColumn;
    @FXML private TableColumn<Hayvan, String> breedColumn;
    @FXML private TableColumn<Hayvan, Integer> ageColumn;
    @FXML private TableColumn<Hayvan, String> genderColumn;
    @FXML private TableColumn<Hayvan, String> colorColumn;
    @FXML private TableColumn<Hayvan, Double> weightColumn;
    @FXML private TableColumn<Hayvan, String> healthColumn;
    @FXML private TableColumn<Hayvan, String> arrivalDateColumn;
    @FXML private TableColumn<Hayvan, String> statusColumn;
    @FXML private Label selectedAnimalLabel;
    
    private HayvanDAO hayvanDAO;
    private ObservableList<Hayvan> hayvanListesi;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        hayvanDAO = new HayvanDAO();
        hayvanListesi = FXCollections.observableArrayList();
        
        setupTableColumns();
        loadAnimals();
        setupTableSelection();
    }
    
    private void setupTableColumns() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("ad"));
        typeColumn.setCellValueFactory(new PropertyValueFactory<>("tur"));
        breedColumn.setCellValueFactory(new PropertyValueFactory<>("cins"));
        ageColumn.setCellValueFactory(new PropertyValueFactory<>("yas"));
        genderColumn.setCellValueFactory(new PropertyValueFactory<>("cinsiyet"));
        colorColumn.setCellValueFactory(new PropertyValueFactory<>("renk"));
        weightColumn.setCellValueFactory(new PropertyValueFactory<>("kilo"));
        healthColumn.setCellValueFactory(new PropertyValueFactory<>("saglikDurumu"));
        
        arrivalDateColumn.setCellValueFactory(cellData -> {
            if (cellData.getValue().getGelisTarihi() != null) {
                return new javafx.beans.property.SimpleStringProperty(
                    cellData.getValue().getGelisTarihi().format(DateTimeFormatter.ofPattern("dd.MM.yyyy"))
                );
            }
            return new javafx.beans.property.SimpleStringProperty("");
        });
        
        statusColumn.setCellValueFactory(cellData -> {
            String status = cellData.getValue().isSahiplenildi() ? "Sahiplenildi" : "Sahiplendirilebilir";
            return new javafx.beans.property.SimpleStringProperty(status);
        });
    }
    
    private void setupTableSelection() {
        animalsTable.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                selectedAnimalLabel.setText("Seçili: " + newSelection.getAd() + " (" + newSelection.getTur() + ")");
            } else {
                selectedAnimalLabel.setText("Seçili hayvan yok");
            }
        });
    }
    
    private void loadAnimals() {
        try {
            List<Hayvan> hayvanlar = hayvanDAO.tumunuGetir();
            hayvanListesi.clear();
            hayvanListesi.addAll(hayvanlar);
            animalsTable.setItems(hayvanListesi);
            updateAnimalCount();
        } catch (SQLException e) {
            showError("Veri Yükleme Hatası", "Hayvanlar yüklenirken hata oluştu: " + e.getMessage());
        }
    }
    
    private void updateAnimalCount() {
        animalCountLabel.setText("Toplam: " + hayvanListesi.size() + " hayvan");
    }
    
    @FXML
    private void addAnimal() {
        Dialog<Hayvan> dialog = new Dialog<>();
        dialog.setTitle("Yeni Hayvan Ekle");
        dialog.setHeaderText("Hayvan Bilgilerini Girin");
        
        ButtonType ekleButtonType = new ButtonType("Ekle", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(ekleButtonType, ButtonType.CANCEL);
        
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new javafx.geometry.Insets(20, 150, 10, 10));
        
        TextField adField = new TextField();
        adField.setPromptText("Hayvan adı");
        ComboBox<String> turCombo = new ComboBox<>();
        turCombo.getItems().addAll("Köpek", "Kedi", "Kuş", "Tavşan", "Diğer");
        turCombo.setValue("Köpek");
        TextField cinsField = new TextField();
        cinsField.setPromptText("Cins");
        TextField yasField = new TextField();
        yasField.setPromptText("Yaş");
        ComboBox<String> cinsiyetCombo = new ComboBox<>();
        cinsiyetCombo.getItems().addAll("Erkek", "Dişi", "Bilinmiyor");
        cinsiyetCombo.setValue("Bilinmiyor");
        TextField renkField = new TextField();
        renkField.setPromptText("Renk");
        TextField kiloField = new TextField();
        kiloField.setPromptText("Kilo (kg)");
        TextField saglikField = new TextField();
        saglikField.setPromptText("Sağlık durumu");
        saglikField.setText("İyi");
        
        grid.add(new Label("Ad:"), 0, 0);
        grid.add(adField, 1, 0);
        grid.add(new Label("Tür:"), 0, 1);
        grid.add(turCombo, 1, 1);
        grid.add(new Label("Cins:"), 0, 2);
        grid.add(cinsField, 1, 2);
        grid.add(new Label("Yaş:"), 0, 3);
        grid.add(yasField, 1, 3);
        grid.add(new Label("Cinsiyet:"), 0, 4);
        grid.add(cinsiyetCombo, 1, 4);
        grid.add(new Label("Renk:"), 0, 5);
        grid.add(renkField, 1, 5);
        grid.add(new Label("Kilo:"), 0, 6);
        grid.add(kiloField, 1, 6);
        grid.add(new Label("Sağlık:"), 0, 7);
        grid.add(saglikField, 1, 7);
        
        dialog.getDialogPane().setContent(grid);
        
        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == ekleButtonType) {
                try {
                    Hayvan hayvan = new Hayvan();
                    hayvan.setAd(adField.getText().trim());
                    hayvan.setTur(turCombo.getValue());
                    hayvan.setCins(cinsField.getText().trim());
                    hayvan.setYas(Integer.parseInt(yasField.getText().trim()));
                    hayvan.setCinsiyet(cinsiyetCombo.getValue());
                    hayvan.setRenk(renkField.getText().trim());
                    hayvan.setKilo(Double.parseDouble(kiloField.getText().trim()));
                    hayvan.setSaglikDurumu(saglikField.getText().trim());
                    hayvan.setGelisTarihi(java.time.LocalDate.now());
                    return hayvan;
                } catch (NumberFormatException e) {
                    showError("Hata", "Yaş ve kilo sayısal değer olmalıdır!");
                    return null;
                }
            }
            return null;
        });
        
        dialog.showAndWait().ifPresent(hayvan -> {
            if (hayvan != null && !hayvan.getAd().isEmpty()) {
                try {
                    hayvanDAO.ekle(hayvan);
                    loadAnimals();
                    showInfo("Başarılı", hayvan.getAd() + " adlı hayvan başarıyla eklendi!");
                } catch (SQLException e) {
                    showError("Veritabanı Hatası", "Hayvan eklenirken hata oluştu: " + e.getMessage());
                }
            }
        });
    }
    
    @FXML
    private void searchAnimals() {
        String searchText = searchField.getText().trim();
        if (searchText.isEmpty()) {
            loadAnimals();
            return;
        }
        
        try {
            List<Hayvan> sonuclar = hayvanDAO.ara(searchText);
            hayvanListesi.clear();
            hayvanListesi.addAll(sonuclar);
            animalsTable.setItems(hayvanListesi);
            updateAnimalCount();
        } catch (SQLException e) {
            showError("Arama Hatası", "Arama yapılırken hata oluştu: " + e.getMessage());
        }
    }
    
    @FXML
    private void clearFilters() {
        searchField.clear();
        loadAnimals();
    }
    
    @FXML
    private void refreshTable() {
        loadAnimals();
    }
    
    @FXML
    private void exportAnimals() {
        showInfo("Dışa Aktarma", "Hayvan listesi dışa aktarılıyor...");
    }
    
    @FXML
    private void viewAnimalDetails() {
        Hayvan selectedHayvan = animalsTable.getSelectionModel().getSelectedItem();
        if (selectedHayvan != null) {
            showInfo("Hayvan Detayları", 
                "Ad: " + selectedHayvan.getAd() + "\n" +
                "Tür: " + selectedHayvan.getTur() + "\n" +
                "Cins: " + selectedHayvan.getCins() + "\n" +
                "Yaş: " + selectedHayvan.getYas() + "\n" +
                "Cinsiyet: " + selectedHayvan.getCinsiyet() + "\n" +
                "Renk: " + selectedHayvan.getRenk() + "\n" +
                "Kilo: " + selectedHayvan.getKilo() + " kg\n" +
                "Sağlık Durumu: " + selectedHayvan.getSaglikDurumu()
            );
        } else {
            showWarning("Uyarı", "Lütfen bir hayvan seçin.");
        }
    }
    
    @FXML
    private void editAnimal() {
        Hayvan selectedHayvan = animalsTable.getSelectionModel().getSelectedItem();
        if (selectedHayvan == null) {
            showWarning("Uyarı", "Lütfen düzenlemek için bir hayvan seçin.");
            return;
        }
        
        Dialog<Hayvan> dialog = new Dialog<>();
        dialog.setTitle("Hayvan Düzenle");
        dialog.setHeaderText("Hayvan Bilgilerini Düzenleyin");
        
        ButtonType guncelleButtonType = new ButtonType("Güncelle", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(guncelleButtonType, ButtonType.CANCEL);
        
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new javafx.geometry.Insets(20, 150, 10, 10));
        
        TextField adField = new TextField(selectedHayvan.getAd());
        ComboBox<String> turCombo = new ComboBox<>();
        turCombo.getItems().addAll("Köpek", "Kedi", "Kuş", "Tavşan", "Diğer");
        turCombo.setValue(selectedHayvan.getTur());
        TextField cinsField = new TextField(selectedHayvan.getCins());
        TextField yasField = new TextField(String.valueOf(selectedHayvan.getYas()));
        ComboBox<String> cinsiyetCombo = new ComboBox<>();
        cinsiyetCombo.getItems().addAll("Erkek", "Dişi", "Bilinmiyor");
        cinsiyetCombo.setValue(selectedHayvan.getCinsiyet());
        TextField renkField = new TextField(selectedHayvan.getRenk());
        TextField kiloField = new TextField(String.valueOf(selectedHayvan.getKilo()));
        TextField saglikField = new TextField(selectedHayvan.getSaglikDurumu());
        
        grid.add(new Label("Ad:"), 0, 0);
        grid.add(adField, 1, 0);
        grid.add(new Label("Tür:"), 0, 1);
        grid.add(turCombo, 1, 1);
        grid.add(new Label("Cins:"), 0, 2);
        grid.add(cinsField, 1, 2);
        grid.add(new Label("Yaş:"), 0, 3);
        grid.add(yasField, 1, 3);
        grid.add(new Label("Cinsiyet:"), 0, 4);
        grid.add(cinsiyetCombo, 1, 4);
        grid.add(new Label("Renk:"), 0, 5);
        grid.add(renkField, 1, 5);
        grid.add(new Label("Kilo:"), 0, 6);
        grid.add(kiloField, 1, 6);
        grid.add(new Label("Sağlık:"), 0, 7);
        grid.add(saglikField, 1, 7);
        
        dialog.getDialogPane().setContent(grid);
        
        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == guncelleButtonType) {
                try {
                    selectedHayvan.setAd(adField.getText().trim());
                    selectedHayvan.setTur(turCombo.getValue());
                    selectedHayvan.setCins(cinsField.getText().trim());
                    selectedHayvan.setYas(Integer.parseInt(yasField.getText().trim()));
                    selectedHayvan.setCinsiyet(cinsiyetCombo.getValue());
                    selectedHayvan.setRenk(renkField.getText().trim());
                    selectedHayvan.setKilo(Double.parseDouble(kiloField.getText().trim()));
                    selectedHayvan.setSaglikDurumu(saglikField.getText().trim());
                    return selectedHayvan;
                } catch (NumberFormatException e) {
                    showError("Hata", "Yaş ve kilo sayısal değer olmalıdır!");
                    return null;
                }
            }
            return null;
        });
        
        dialog.showAndWait().ifPresent(hayvan -> {
            if (hayvan != null) {
                try {
                    hayvanDAO.guncelle(hayvan);
                    loadAnimals();
                    showInfo("Başarılı", hayvan.getAd() + " adlı hayvan başarıyla güncellendi!");
                } catch (SQLException e) {
                    showError("Veritabanı Hatası", "Hayvan güncellenirken hata oluştu: " + e.getMessage());
                }
            }
        });
    }
    
    @FXML
    private void adoptAnimal() {
        Hayvan selectedHayvan = animalsTable.getSelectionModel().getSelectedItem();
        if (selectedHayvan == null) {
            showWarning("Uyarı", "Lütfen sahiplendirmek için bir hayvan seçin.");
            return;
        }
        
        if (selectedHayvan.isSahiplenildi()) {
            showWarning("Uyarı", "Bu hayvan zaten sahiplenilmiş.");
            return;
        }
        
        Dialog<com.hayvanbarinagi.model.Sahiplendirme> dialog = new Dialog<>();
        dialog.setTitle("Sahiplendirme Başvurusu");
        dialog.setHeaderText(selectedHayvan.getAd() + " için Sahiplendirme Bilgileri");
        
        ButtonType sahiplendirButtonType = new ButtonType("Sahiplendir", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(sahiplendirButtonType, ButtonType.CANCEL);
        
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new javafx.geometry.Insets(20, 150, 10, 10));
        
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
        adresArea.setPrefRowCount(3);
        TextField kimlikField = new TextField();
        kimlikField.setPromptText("Kimlik numarası");
        TextField meslekField = new TextField();
        meslekField.setPromptText("Meslek");
        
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
            if (dialogButton == sahiplendirButtonType) {
                if (!adField.getText().trim().isEmpty() && !soyadField.getText().trim().isEmpty()) {
                    com.hayvanbarinagi.model.Sahiplendirme sahiplendirme = 
                        new com.hayvanbarinagi.model.Sahiplendirme();
                    sahiplendirme.setHayvanId(selectedHayvan.getId());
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
                    com.hayvanbarinagi.dao.SahiplendirmeDAO sahiplendirmeDAO = new com.hayvanbarinagi.dao.SahiplendirmeDAO();
                    sahiplendirmeDAO.ekle(sahiplendirme);
                    
                    // Hayvanı sahiplenildi olarak işaretle
                    selectedHayvan.setSahiplenildi(true);
                    hayvanDAO.guncelle(selectedHayvan);
                    
                    loadAnimals();
                    showInfo("Başarılı", selectedHayvan.getAd() + " başarıyla " + sahiplendirme.getTamAd() + " tarafından sahiplenildi!");
                } catch (SQLException e) {
                    showError("Veritabanı Hatası", "Sahiplendirme kaydedilirken hata oluştu: " + e.getMessage());
                }
            }
        });
    }
    
    @FXML
    private void deleteAnimal() {
        Hayvan selectedHayvan = animalsTable.getSelectionModel().getSelectedItem();
        if (selectedHayvan != null) {
            Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
            confirmAlert.setTitle("Silme Onayı");
            confirmAlert.setHeaderText("Hayvanı Sil");
            confirmAlert.setContentText(selectedHayvan.getAd() + " adlı hayvanı silmek istediğinizden emin misiniz?");
            
            if (confirmAlert.showAndWait().get() == ButtonType.OK) {
                try {
                    hayvanDAO.sil(selectedHayvan.getId());
                    loadAnimals();
                    showInfo("Başarılı", "Hayvan başarıyla silindi.");
                } catch (SQLException e) {
                    showError("Silme Hatası", "Hayvan silinirken hata oluştu: " + e.getMessage());
                }
            }
        } else {
            showWarning("Uyarı", "Lütfen silmek için bir hayvan seçin.");
        }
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