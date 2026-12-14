
package com.mycompany.sistemmanajemenalattulis.view;

import com.mycompany.sistemmanajemenalattulis.model.DataAplikasi;
import com.mycompany.sistemmanajemenalattulis.view.DashboardView;
import com.mycompany.sistemmanajemenalattulis.model.AlatTulis;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class DataAlatTulisView {

    public void tampilkan(Stage stage) {
        Label judul = new Label("DATA ALAT TULIS");
        judul.setStyle("-fx-font-size: 23px; -fx-font-weight: bold; -fx-text-fill: #AD5682;");

        Label jumlahBarang = new Label();
        jumlahBarang.setStyle("-fx-font-size: 14px; -fx-text-fill: #777777;");

        TextField pencarian = new TextField();
        pencarian.setPromptText("Cari berdasarkan kode atau nama barang...");
        pencarian.setMaxWidth(350);

        TableView<AlatTulis> tabel = new TableView<>();

        TableColumn<AlatTulis, String> kolomKode =
                new TableColumn<>("Kode");
        kolomKode.setCellValueFactory(
                new PropertyValueFactory<>("kode"));

        TableColumn<AlatTulis, String> kolomNama =
                new TableColumn<>("Nama Barang");
        kolomNama.setCellValueFactory(
                new PropertyValueFactory<>("nama"));

        TableColumn<AlatTulis, Double> kolomHarga =
                new TableColumn<>("Harga");
        kolomHarga.setCellValueFactory(
                new PropertyValueFactory<>("harga"));

        tabel.getColumns().addAll(kolomKode, kolomNama, kolomHarga);
        tabel.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        var daftar = DataAplikasi.getToko().getDaftarAlatTulis();
        jumlahBarang.setText("Total Barang: " + daftar.size());
        tabel.setItems(FXCollections.observableArrayList(daftar));

        pencarian.textProperty().addListener((observable, lama, baru) -> {
            String kata = baru.toLowerCase();

            tabel.setItems(FXCollections.observableArrayList(
                    daftar.stream()
                            .filter(alat ->
                                    alat.getKode().toLowerCase().contains(kata)
                                    || alat.getNama().toLowerCase().contains(kata))
                            .toList()
            ));
        });

        Button kembali = new Button("Kembali ke Dashboard");
        kembali.setOnAction(event ->
                new DashboardView().tampilkan(stage));

        VBox bagianAtas = new VBox(12, judul, jumlahBarang, pencarian);
        bagianAtas.setAlignment(Pos.CENTER);
        bagianAtas.setPadding(new Insets(25));

        HBox bagianBawah = new HBox(kembali);
        bagianBawah.setAlignment(Pos.CENTER);
        bagianBawah.setPadding(new Insets(20));

        BorderPane layout = new BorderPane();
        layout.setTop(bagianAtas);
        layout.setCenter(tabel);
        layout.setBottom(bagianBawah);
        layout.setPadding(new Insets(15));
        layout.setStyle("-fx-background-color: #FFF0F6;");

        Scene scene = new Scene(layout, 800, 550);

        stage.setTitle("Data Alat Tulis");
        stage.setScene(scene);
        stage.show();
    }
}
