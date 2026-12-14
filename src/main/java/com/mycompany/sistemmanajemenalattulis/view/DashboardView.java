
package com.mycompany.sistemmanajemenalattulis.view;

import com.mycompany.sistemmanajemenalattulis.model.DataAplikasi;
import com.mycompany.sistemmanajemenalattulis.controller.FormAlatTulisController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.io.IOException;

public class DashboardView {

    public void tampilkan(Stage stage) {
        Label judul = new Label("DASHBOARD");
        judul.setStyle("-fx-font-size: 25px; -fx-font-weight: bold; -fx-text-fill: #AD5682;");

        Label sambutan = new Label("Selamat Datang di Sistem Manajemen Alat Tulis");
        sambutan.setStyle("-fx-font-size: 16px; -fx-text-fill: #777777;");

        Button dataBarang = new Button("Data Alat Tulis");
        Button tambahBarang = new Button("Tambah Alat Tulis");
        Button transaksi = new Button("Transaksi Peminjaman");
        Button anggota = new Button("Data Anggota");
        Button riwayat = new Button("Riwayat Transaksi");
        Button keluar = new Button("Logout");

        Button[] tombol = {
            dataBarang, tambahBarang, transaksi, anggota, riwayat
        };

        for (Button button : tombol) {
            button.setPrefSize(220, 65);
            button.setStyle("-fx-background-color: #E8A6C5; -fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold; -fx-background-radius: 10;");
            button.setOnMouseEntered(event ->
                button.setStyle("-fx-background-color: #C8759D; -fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold; -fx-background-radius: 10;"));
            button.setOnMouseExited(event ->
                button.setStyle("-fx-background-color: #E8A6C5; -fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold; -fx-background-radius: 10;"));
        }

        dataBarang.setOnAction(event ->
            new DataAlatTulisView().tampilkan(stage));

        tambahBarang.setOnAction(event -> bukaFormAlatTulis(stage));

        anggota.setOnAction(event ->
            new DataAnggotaView().tampilkan(stage));

        transaksi.setOnAction(event ->
            new TransaksiView().tampilkan(stage));

        riwayat.setOnAction(event ->
            new RiwayatTransaksiView().tampilkan(stage));

        keluar.setOnAction(event ->
            new LoginView().tampilkan(stage));

        GridPane menu = new GridPane();
        menu.setAlignment(Pos.CENTER);
        menu.setHgap(20);
        menu.setVgap(20);

        menu.add(dataBarang, 0, 0);
        menu.add(tambahBarang, 1, 0);
        menu.add(anggota, 0, 1);
        menu.add(transaksi, 1, 1);
        menu.add(riwayat, 0, 2);

        VBox bagianAtas = new VBox(10, judul, sambutan);
        bagianAtas.setAlignment(Pos.CENTER);
        bagianAtas.setPadding(new Insets(35));

        VBox bagianBawah = new VBox(keluar);
        bagianBawah.setAlignment(Pos.CENTER);
        bagianBawah.setPadding(new Insets(25));

        keluar.setStyle("-fx-background-color: #AD5682; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8;");
        keluar.setPrefWidth(150);

        BorderPane layout = new BorderPane();
        layout.setTop(bagianAtas);
        layout.setCenter(menu);
        layout.setBottom(bagianBawah);
        layout.setStyle("-fx-background-color: #FFF0F6;");

        stage.setTitle("Dashboard - Sistem Manajemen Alat Tulis");
        stage.setScene(new Scene(layout, 800, 650));
        stage.show();
    }

    private void bukaFormAlatTulis(Stage stage) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/FormAlatTulis.fxml"));

            Parent root = loader.load();

            FormAlatTulisController controller = loader.getController();
            controller.setToko(DataAplikasi.getToko());

            stage.setTitle("Form Input Alat Tulis");
            stage.setScene(new Scene(root));
            stage.show();

        } catch (IOException | RuntimeException e) {
            e.printStackTrace();

            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Kesalahan");
            alert.setHeaderText("Form tidak dapat dibuka");
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        }
    }
}
