
package com.mycompany.sistemmanajemenalattulis.view;

import com.mycompany.sistemmanajemenalattulis.model.DataAplikasi;
import com.mycompany.sistemmanajemenalattulis.view.DashboardView;
import com.mycompany.sistemmanajemenalattulis.model.Anggota;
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
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class DataAnggotaView {

    public void tampilkan(Stage stage) {
        Label judul = new Label("DATA ANGGOTA");
        judul.setStyle("-fx-font-size: 23px; -fx-font-weight: bold; -fx-text-fill: #AD5682;");

        var daftar = DataAplikasi.getToko().getDaftarAnggota();

        Label jumlahAnggota = new Label("Total Anggota: " + daftar.size());

        TextField pencarian = new TextField();
        pencarian.setPromptText("Cari berdasarkan ID atau nama anggota...");
        pencarian.setMaxWidth(350);

        TableView<Anggota> tabel = new TableView<>();

        TableColumn<Anggota, String> kolomID =
                new TableColumn<>("ID Anggota");
        kolomID.setCellValueFactory(
                new PropertyValueFactory<>("idAnggota"));

        TableColumn<Anggota, String> kolomNama =
                new TableColumn<>("Nama Anggota");
        kolomNama.setCellValueFactory(
                new PropertyValueFactory<>("namaAnggota"));

        tabel.getColumns().addAll(kolomID, kolomNama);
        tabel.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tabel.setItems(FXCollections.observableArrayList(daftar));

        pencarian.textProperty().addListener((observable, lama, baru) -> {
            String kata = baru.toLowerCase();

            tabel.setItems(FXCollections.observableArrayList(
                    daftar.stream()
                            .filter(anggota ->
                                    anggota.getIdAnggota().toLowerCase().contains(kata)
                                    || anggota.getNamaAnggota().toLowerCase().contains(kata))
                            .toList()
            ));
        });

        Button kembali = new Button("Kembali ke Dashboard");
        kembali.setOnAction(event ->
                new DashboardView().tampilkan(stage));

        VBox bagianAtas = new VBox(12, judul, jumlahAnggota, pencarian);
        bagianAtas.setAlignment(Pos.CENTER);
        bagianAtas.setPadding(new Insets(25));

        VBox bagianBawah = new VBox(kembali);
        bagianBawah.setAlignment(Pos.CENTER);
        bagianBawah.setPadding(new Insets(20));

        BorderPane layout = new BorderPane();
        layout.setTop(bagianAtas);
        layout.setCenter(tabel);
        layout.setBottom(bagianBawah);
        layout.setPadding(new Insets(15));
        layout.setStyle("-fx-background-color: #FFF0F6;");

        Scene scene = new Scene(layout, 800, 550);

        stage.setTitle("Data Anggota");
        stage.setScene(scene);
        stage.show();
    }
}
