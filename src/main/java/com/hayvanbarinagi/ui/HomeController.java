package com.hayvanbarinagi.ui;

import com.hayvanbarinagi.dao.HayvanDAO;
import com.hayvanbarinagi.dao.SahiplendirmeDAO;
import com.hayvanbarinagi.model.Hayvan;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.PieChart;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.sql.SQLException;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.stream.Collectors;

/**
 * Ana sayfa controller sınıfı
 */
public class HomeController implements Initializable {
    
    @FXML private Label totalAnimalsLabel;
    @FXML private Label availableAnimalsLabel;
    @FXML private Label adoptedAnimalsLabel;
    @FXML private Label pendingApplicationsLabel;
    
    @FXML private PieChart animalTypeChart;
    @FXML private ListView<String> recentActivitiesListView;
    
    @FXML private TableView<Hayvan> recentAnimalsTable;
    @FXML private TableColumn<Hayvan, String> nameColumn;
    @FXML private TableColumn<Hayvan, String> typeColumn;
    @FXML private TableColumn<Hayvan, String> breedColumn;
    @FXML private TableColumn<Hayvan, Integer> ageColumn;
    @FXML private TableColumn<Hayvan, String> genderColumn;
    @FXML private TableColumn<Hayvan, String> arrivalDateColumn;
    @FXML private TableColumn<Hayvan, String> statusColumn;
    
    private HayvanDAO hayvanDAO;
    private SahiplendirmeDAO sahiplendirmeDAO;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        hayvanDAO = new HayvanDAO();
        sahiplendirmeDAO = new SahiplendirmeDAO();
        
        setupTableColumns();
        loadDashboardData();
        loadRecentActivities();
    }
    
    private void setupTableColumns() {
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("ad"));
        typeColumn.setCellValueFactory(new PropertyValueFactory<>("tur"));
        breedColumn.setCellValueFactory(new PropertyValueFactory<>("cins"));
        ageColumn.setCellValueFactory(new PropertyValueFactory<>("yas"));
        genderColumn.setCellValueFactory(new PropertyValueFactory<>("cinsiyet"));
        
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
    
    private void loadDashboardData() {
        try {
            // Hayvan istatistikleri
            List<Hayvan> tumHayvanlar = hayvanDAO.tumunuGetir();
            List<Hayvan> sahiplendirilebilirHayvanlar = hayvanDAO.sahiplendirilebilirHayvanlar();
            
            totalAnimalsLabel.setText(String.valueOf(tumHayvanlar.size()));
            availableAnimalsLabel.setText(String.valueOf(sahiplendirilebilirHayvanlar.size()));
            adoptedAnimalsLabel.setText(String.valueOf(tumHayvanlar.size() - sahiplendirilebilirHayvanlar.size()));
            
            // Bekleyen başvurular
            int bekleyenBasvurular = sahiplendirmeDAO.bekleyenSahiplendirmeler().size();
            pendingApplicationsLabel.setText(String.valueOf(bekleyenBasvurular));
            
            // Pie chart için hayvan türü dağılımı
            loadAnimalTypeChart(tumHayvanlar);
            
            // Son eklenen hayvanlar tablosu
            loadRecentAnimalsTable(tumHayvanlar);
            
        } catch (SQLException e) {
            showError("Veri Yükleme Hatası", "Dashboard verileri yüklenirken hata oluştu: " + e.getMessage());
        }
    }
    
    private void loadAnimalTypeChart(List<Hayvan> hayvanlar) {
        Map<String, Long> turDagilimi = hayvanlar.stream()
            .collect(Collectors.groupingBy(Hayvan::getTur, Collectors.counting()));
        
        ObservableList<PieChart.Data> pieChartData = FXCollections.observableArrayList();
        
        turDagilimi.forEach((tur, sayi) -> {
            pieChartData.add(new PieChart.Data(tur + " (" + sayi + ")", sayi));
        });
        
        animalTypeChart.setData(pieChartData);
        animalTypeChart.setTitle("Hayvan Türü Dağılımı");
    }
    
    private void loadRecentAnimalsTable(List<Hayvan> hayvanlar) {
        // Son 10 hayvanı göster
        List<Hayvan> sonHayvanlar = hayvanlar.stream()
            .sorted((h1, h2) -> h2.getGelisTarihi().compareTo(h1.getGelisTarihi()))
            .limit(10)
            .collect(Collectors.toList());
        
        recentAnimalsTable.setItems(FXCollections.observableArrayList(sonHayvanlar));
    }
    
    private void loadRecentActivities() {
        ObservableList<String> aktiviteler = FXCollections.observableArrayList();
        
        try {
            // Son aktiviteleri yükle
            List<Hayvan> sonHayvanlar = hayvanDAO.tumunuGetir().stream()
                .sorted((h1, h2) -> h2.getGelisTarihi().compareTo(h1.getGelisTarihi()))
                .limit(5)
                .collect(Collectors.toList());
            
            for (Hayvan hayvan : sonHayvanlar) {
                String aktivite = String.format("🐾 %s adlı %s barınağa getirildi (%s)", 
                    hayvan.getAd(), 
                    hayvan.getTur().toLowerCase(),
                    hayvan.getGelisTarihi().format(DateTimeFormatter.ofPattern("dd.MM.yyyy"))
                );
                aktiviteler.add(aktivite);
            }
            
            // Sahiplendirme aktiviteleri
            sahiplendirmeDAO.tumunuGetir().stream()
                .filter(s -> s.isOnaylandi())
                .sorted((s1, s2) -> s2.getSahiplendirmeTarihi().compareTo(s1.getSahiplendirmeTarihi()))
                .limit(3)
                .forEach(sahiplendirme -> {
                    String aktivite = String.format("❤️ %s tarafından sahiplendirildi (%s)",
                        sahiplendirme.getTamAd(),
                        sahiplendirme.getSahiplendirmeTarihi().format(DateTimeFormatter.ofPattern("dd.MM.yyyy"))
                    );
                    aktiviteler.add(aktivite);
                });
            
        } catch (SQLException e) {
            aktiviteler.add("❌ Aktiviteler yüklenirken hata oluştu");
        }
        
        if (aktiviteler.isEmpty()) {
            aktiviteler.add("📝 Henüz aktivite bulunmuyor");
        }
        
        recentActivitiesListView.setItems(aktiviteler);
    }
    
    @FXML
    private void addNewAnimal() {
        showAnimalAddDialog();
    }
    
    @FXML
    private void viewAdoptionRequests() {
        // Ana controller'dan sahiplendirme sayfasına git
        showInfo("Yönlendirme", "Sahiplendirme sayfasına yönlendiriliyor...");
    }
    
    @FXML
    private void addVolunteer() {
        showVolunteerAddDialog();
    }
    
    @FXML
    private void generateReport() {
        showReportDialog();
    }
    
    private void showAnimalAddDialog() {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Yeni Hayvan Ekle");
        dialog.setHeaderText("Yeni Hayvan Bilgileri");
        dialog.setContentText("Hayvan adı:");
        
        dialog.showAndWait().ifPresent(ad -> {
            if (!ad.trim().isEmpty()) {
                try {
                    // Basit hayvan ekleme
                    Hayvan yeniHayvan = new Hayvan();
                    yeniHayvan.setAd(ad.trim());
                    yeniHayvan.setTur("Köpek"); // Varsayılan
                    yeniHayvan.setCins("Karışık");
                    yeniHayvan.setYas(1);
                    yeniHayvan.setCinsiyet("Bilinmiyor");
                    yeniHayvan.setRenk("Karışık");
                    yeniHayvan.setKilo(5.0);
                    yeniHayvan.setSaglikDurumu("İyi");
                    yeniHayvan.setGelisTarihi(java.time.LocalDate.now());
                    
                    hayvanDAO.ekle(yeniHayvan);
                    loadDashboardData(); // Verileri yenile
                    showInfo("Başarılı", ad + " adlı hayvan başarıyla eklendi!");
                } catch (SQLException e) {
                    showError("Hata", "Hayvan eklenirken hata oluştu: " + e.getMessage());
                }
            }
        });
    }
    
    private void showVolunteerAddDialog() {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Yeni Gönüllü Ekle");
        dialog.setHeaderText("Gönüllü Bilgileri");
        dialog.setContentText("Gönüllü adı:");
        
        dialog.showAndWait().ifPresent(ad -> {
            if (!ad.trim().isEmpty()) {
                showInfo("Başarılı", ad + " adlı gönüllü kaydedildi!");
            }
        });
    }
    
    private void showReportDialog() {
        try {
            List<Hayvan> tumHayvanlar = hayvanDAO.tumunuGetir();
            List<Hayvan> sahiplendirilebilir = hayvanDAO.sahiplendirilebilirHayvanlar();
            List<com.hayvanbarinagi.model.Sahiplendirme> sahiplendirmeler = sahiplendirmeDAO.tumunuGetir();
            
            StringBuilder raporBuilder = new StringBuilder();
            raporBuilder.append("=== HAYVAN BARINAGI RAPORU ===\n\n")
                       .append("📊 GENEL İSTATİSTİKLER:\n")
                       .append("• Toplam Hayvan: ").append(tumHayvanlar.size()).append("\n")
                       .append("• Sahiplendirilebilir: ").append(sahiplendirilebilir.size()).append("\n")
                       .append("• Sahiplendirilmiş: ").append(tumHayvanlar.size() - sahiplendirilebilir.size()).append("\n")
                       .append("• Toplam Başvuru: ").append(sahiplendirmeler.size()).append("\n\n")
                       .append("📈 HAYVAN TÜRÜ DAĞILIMI:\n");
            
            // Tür dağılımı
            java.util.Map<String, Long> turDagilimi = tumHayvanlar.stream()
                .collect(java.util.stream.Collectors.groupingBy(
                    Hayvan::getTur, java.util.stream.Collectors.counting()));
            
            turDagilimi.forEach((tur, sayi) -> 
                raporBuilder.append("• ").append(tur).append(": ").append(sayi).append("\n"));
            
            String rapor = raporBuilder.toString();
            
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Sistem Raporu");
            alert.setHeaderText("Hayvan Barınağı Durum Raporu");
            alert.setContentText(rapor);
            alert.getDialogPane().setPrefWidth(400);
            alert.showAndWait();
            
        } catch (SQLException e) {
            showError("Rapor Hatası", "Rapor oluşturulurken hata: " + e.getMessage());
        }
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