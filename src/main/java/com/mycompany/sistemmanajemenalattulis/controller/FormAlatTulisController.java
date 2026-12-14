
package com.mycompany.sistemmanajemenalattulis.controller;

import com.mycompany.sistemmanajemenalattulis.model.*;
import com.mycompany.sistemmanajemenalattulis.view.DashboardView;
import java.io.IOException;
import java.time.LocalDate;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

/**
 * Controller untuk mengatur interaksi pengguna pada form alat tulis.
 * Menghubungkan tampilan form dengan model TokoAlatTulis.
 */
public class FormAlatTulisController {

    @FXML private TextField kodeField;
    @FXML private TextField namaField;
    @FXML private TextField hargaField;
    @FXML private ComboBox<String> kategoriCombo;
    @FXML private DatePicker tanggalPicker;
    @FXML private TextArea deskripsiArea;
    @FXML private CheckBox tersediaCheck;
    @FXML private Label statusLabel;

    private TokoAlatTulis toko;

    /**
     * Menghubungkan model toko dengan controller.
     *
     * @param toko objek model toko alat tulis
     */
    public void setToko(TokoAlatTulis toko) {
        this.toko = toko;
    }

    /**
     * Mengatur pilihan kategori dan nilai awal form.
     */
    @FXML
    public void initialize() {
        kategoriCombo.getItems().addAll("Sekolah", "Kantor", "Gambar");
        tersediaCheck.setSelected(true);
    }

    /**
     * Memvalidasi dan menyimpan data alat tulis.
     *
     * @param event kejadian ketika tombol simpan ditekan
     */
    @FXML
    public void simpanData(ActionEvent event) {
        try {
            if (toko == null) {
                tampilkanAlert(Alert.AlertType.ERROR, "Kesalahan",
                        "Model aplikasi belum terhubung.");
                return;
            }

            String kode = kodeField.getText().trim();
            String nama = namaField.getText().trim();
            String hargaText = hargaField.getText().trim();
            String kategori = kategoriCombo.getValue();
            String deskripsi = deskripsiArea.getText().trim();

            if (kode.isEmpty() || nama.isEmpty() || hargaText.isEmpty()
                    || kategori == null || tanggalPicker.getValue() == null
                    || deskripsi.isEmpty()) {
                tampilkanAlert(Alert.AlertType.WARNING,
                        "Input Belum Lengkap", "Semua kolom wajib diisi.");
                return;
            }

            double harga = Double.parseDouble(hargaText);

            if (tanggalPicker.getValue().isAfter(LocalDate.now())) {
                tampilkanAlert(Alert.AlertType.WARNING,
                        "Tanggal Tidak Valid",
                        "Tanggal masuk tidak boleh melebihi hari ini.");
                return;
            }

            AlatTulis alat;

            switch (kategori) {
                case "Sekolah":
                    alat = new AlatTulisSekolah(kode, nama, harga, "Umum");
                    break;
                case "Kantor":
                    alat = new AlatTulisKantor(kode, nama, harga, "Umum");
                    break;
                default:
                    alat = new AlatTulisGambar(kode, nama, harga, "Umum");
                    break;
            }

            alat.setDeskripsi(deskripsi);
            alat.setTanggalMasuk(tanggalPicker.getValue());
            alat.setTersedia(tersediaCheck.isSelected());

            toko.tambahAlatTulis(alat);
            toko.simpanDataKeFile();

            tampilkanAlert(Alert.AlertType.INFORMATION,
                    "Berhasil", "Data alat tulis berhasil ditambahkan.");

            bersihkanForm(event);

        } catch (NumberFormatException e) {
            tampilkanAlert(Alert.AlertType.ERROR,
                    "Format Harga Salah", "Harga harus berupa angka.");
        } catch (IllegalArgumentException | IllegalStateException e) {
            tampilkanAlert(Alert.AlertType.ERROR,
                    "Data Tidak Valid", e.getMessage());
        } catch (IOException e) {
            tampilkanAlert(Alert.AlertType.ERROR,
                    "Kesalahan Penyimpanan", e.getMessage());
        }
    }

    /**
     * Mengosongkan seluruh input pada form.
     *
     * @param event kejadian ketika tombol bersihkan ditekan
     */
    @FXML
    public void bersihkanForm(ActionEvent event) {
        kodeField.clear();
        namaField.clear();
        hargaField.clear();
        kategoriCombo.setValue(null);
        tanggalPicker.setValue(null);
        deskripsiArea.clear();
        tersediaCheck.setSelected(true);
        statusLabel.setText("Form berhasil dibersihkan.");
    }

    /**
     * Membuka dialog untuk mencari alat tulis berdasarkan kode.
     *
     * @param event kejadian ketika tombol pencarian ditekan
     */
    @FXML
    public void cariDenganDialog(ActionEvent event) {
        if (toko == null) {
            tampilkanAlert(Alert.AlertType.ERROR,
                    "Kesalahan", "Model aplikasi belum terhubung.");
            return;
        }

        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Cari Alat Tulis");
        dialog.setHeaderText("Pencarian Data Alat Tulis");
        dialog.setContentText("Masukkan kode alat:");

        dialog.showAndWait().ifPresent(kode -> {
            try {
                AlatTulis alat = toko.cariAlatTulis(kode.trim());
                tampilkanAlert(Alert.AlertType.INFORMATION,
                        "Data Ditemukan",
                        "Kode: " + alat.getKode()
                        + "\nNama: " + alat.getNama()
                        + "\nHarga: Rp" + alat.getHarga());
            } catch (Exception e) {
                tampilkanAlert(Alert.AlertType.ERROR,
                        "Data Tidak Ditemukan",
                        "Kode alat tulis tidak ditemukan.");
            }
        });
    }

    /**
     * Menampilkan pesan informasi kepada pengguna.
     *
     * @param tipe jenis alert
     * @param judul judul pesan
     * @param pesan isi pesan
     */
    private void tampilkanAlert(Alert.AlertType tipe,
            String judul, String pesan) {
        Alert alert = new Alert(tipe);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }

    /**
     * Kembali ke halaman dashboard.
     *
     * @param event kejadian ketika tombol kembali ditekan
     */
    @FXML
    public void kembaliDashboard(ActionEvent event) {
        Stage stage = (Stage) kodeField.getScene().getWindow();
        new DashboardView().tampilkan(stage);
    }
}
