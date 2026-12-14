
package com.mycompany.sistemmanajemenalattulis.view;

import com.mycompany.sistemmanajemenalattulis.model.AlatTulisTidakDitemukanException;
import com.mycompany.sistemmanajemenalattulis.model.DataAplikasi;
import com.mycompany.sistemmanajemenalattulis.view.DashboardView;
import com.mycompany.sistemmanajemenalattulis.model.TransaksiPeminjaman;
import com.mycompany.sistemmanajemenalattulis.model.TokoAlatTulis;
import com.mycompany.sistemmanajemenalattulis.model.Anggota;
import com.mycompany.sistemmanajemenalattulis.model.AlatTulis;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class TransaksiView {

    public void tampilkan(Stage stage) {
        Label judul = new Label("TRANSAKSI PEMINJAMAN");
        judul.setStyle("-fx-font-size: 23px; -fx-font-weight: bold; -fx-text-fill: #AD5682;");

        Label labelAnggota = new Label("ID Anggota");
        TextField inputAnggota = new TextField();
        inputAnggota.setPromptText("Contoh: A001");

        Label labelAlat = new Label("Kode Alat Tulis");
        TextField inputAlat = new TextField();
        inputAlat.setPromptText("Contoh: S001");

        Label pesan = new Label();
        pesan.setWrapText(true);

        Button proses = new Button("Proses Peminjaman");
        Button kembali = new Button("Kembali ke Dashboard");

        proses.setStyle("-fx-background-color: #D98CB2; -fx-text-fill: white; -fx-font-weight: bold;");
        
        proses.setOnAction(event -> {
            String idAnggota = inputAnggota.getText().trim();
            String kodeAlat = inputAlat.getText().trim();

            if (idAnggota.isEmpty() || kodeAlat.isEmpty()) {
                pesan.setText("ID anggota dan kode alat harus diisi!");
                return;
            }

            TokoAlatTulis toko = DataAplikasi.getToko();
            Anggota anggota = toko.cariAnggota(idAnggota);

            if (anggota == null) {
                pesan.setText("Anggota tidak ditemukan!");
                return;
            }

            AlatTulis alat;

            try {
                alat = toko.cariAlatTulis(kodeAlat);
            } catch (AlatTulisTidakDitemukanException e) {
                pesan.setText("Alat tulis tidak ditemukan!");
                return;
            }

            TransaksiPeminjaman transaksi = new TransaksiPeminjaman();
            transaksi.prosesPeminjaman(anggota, alat);

            pesan.setText("Transaksi berhasil diproses untuk "
                    + anggota.getNamaAnggota() + " - " + alat.getNama());

            inputAnggota.clear();
            inputAlat.clear();
        });

        kembali.setOnAction(event ->
                new DashboardView().tampilkan(stage));

        GridPane form = new GridPane();
        form.setAlignment(Pos.CENTER);
        form.setHgap(15);
        form.setVgap(18);

        form.add(labelAnggota, 0, 0);
        form.add(inputAnggota, 1, 0);
        form.add(labelAlat, 0, 1);
        form.add(inputAlat, 1, 1);
        form.add(proses, 1, 2);

        VBox bagianAtas = new VBox(judul);
        bagianAtas.setAlignment(Pos.CENTER);
        bagianAtas.setPadding(new Insets(30));

        VBox bagianTengah = new VBox(20, form, pesan);
        bagianTengah.setAlignment(Pos.CENTER);
        bagianTengah.setPadding(new Insets(20));

        VBox bagianBawah = new VBox(kembali);
        bagianBawah.setAlignment(Pos.CENTER);
        bagianBawah.setPadding(new Insets(20));

        BorderPane layout = new BorderPane();
        layout.setTop(bagianAtas);
        layout.setCenter(bagianTengah);
        layout.setBottom(bagianBawah);
        layout.setStyle("-fx-background-color: #FFF0F6;");

        Scene scene = new Scene(layout, 800, 550);

        stage.setTitle("Transaksi Peminjaman");
        stage.setScene(scene);
        stage.show();
    }
}
