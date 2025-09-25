package com.hayvanbarinagi;

import com.hayvanbarinagi.database.DatabaseManager;
import com.hayvanbarinagi.ui.MainController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Hayvan Barınağı Yönetim Sistemi Ana Uygulama Sınıfı
 */
public class HayvanBarinagiApp extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        try {
            // Veritabanını başlat
            DatabaseManager.getInstance().initializeDatabase();
            
            // Ana pencereyi yükle
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/main.fxml"));
            Scene scene = new Scene(loader.load(), 1200, 800);
            
            // CSS stil dosyasını yükle
            scene.getStylesheets().add(getClass().getResource("/css/style.css").toExternalForm());
            
            primaryStage.setTitle("🐾 Hayvan Barınağı Yönetim Sistemi");
            primaryStage.setScene(scene);
            primaryStage.setMinWidth(1000);
            primaryStage.setMinHeight(700);
            primaryStage.show();
            
            // Controller'a stage referansını ver
            MainController controller = loader.getController();
            controller.setStage(primaryStage);
            
        } catch (Exception e) {
            System.err.println("Uygulama başlatılırken hata oluştu: " + e.getMessage());
            e.printStackTrace();
            
            // Hata durumunda basit arayüz göster
            showFallbackUI(primaryStage);
        }
    }
    
    private void showFallbackUI(Stage primaryStage) {
        System.err.println("FXML arayüzü yüklenemedi, konsol uygulamasını kullanın.");
        System.err.println("Konsol uygulaması için: java -cp \"target/classes;lib/*\" com.hayvanbarinagi.ConsoleApp");
    }

    @Override
    public void stop() throws Exception {
        try {
            DatabaseManager.getInstance().closeConnection();
        } catch (Exception e) {
            System.out.println("Veritabani kapatilirken hata: " + e.getMessage());
        }
        super.stop();
    }

    public static void main(String[] args) {
        launch(args);
    }
}