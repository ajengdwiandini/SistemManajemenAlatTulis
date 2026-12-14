
package com.mycompany.sistemmanajemenalattulis.view;

import com.mycompany.sistemmanajemenalattulis.view.DashboardView;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class RiwayatTransaksiView {

    public void tampilkan(Stage stage) {
        Label judul = new Label("RIWAYAT TRANSAKSI");
        judul.setStyle("-fx-font-size: 23px; -fx-font-weight: bold; -fx-text-fill: #AD5682;");

        TextArea riwayat = new TextArea();
        riwayat.setEditable(false);
        riwayat.setWrapText(true);
        riwayat.setPromptText("Belum ada riwayat transaksi.");

        try {
            Path file = Path.of("log_transaksi.txt");

            if (Files.exists(file)) {
                String isi = Files.readString(file);

                if (isi.isBlank()) {
                    riwayat.setText("Belum ada transaksi yang tercatat.");
                } else {
                    riwayat.setText(isi);
                }
            } else {
                riwayat.setText("File riwayat transaksi belum tersedia.");
            }

        } catch (IOException e) {
            riwayat.setText("Gagal membaca riwayat: " + e.getMessage());
        }

        Button kembali = new Button("Kembali ke Dashboard");
        kembali.setOnAction(event ->
                new DashboardView().tampilkan(stage));

        VBox bagianAtas = new VBox(judul);
        bagianAtas.setAlignment(Pos.CENTER);
        bagianAtas.setPadding(new Insets(25));

        VBox bagianBawah = new VBox(kembali);
        bagianBawah.setAlignment(Pos.CENTER);
        bagianBawah.setPadding(new Insets(20));

        BorderPane layout = new BorderPane();
        layout.setTop(bagianAtas);
        layout.setCenter(riwayat);
        layout.setBottom(bagianBawah);
        layout.setPadding(new Insets(15));
        layout.setStyle("-fx-background-color: #FFF0F6;");

        Scene scene = new Scene(layout, 800, 550);

        stage.setTitle("Riwayat Transaksi");
        stage.setScene(scene);
        stage.show();
    }
}
