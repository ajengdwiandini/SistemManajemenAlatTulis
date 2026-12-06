
package com.mycompany.sistemmanajemenalattulis;

import javafx.fxml.FXML;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import java.util.Optional;

public class FormAlatTulisController {

    @FXML private TextField kodeField;
    @FXML private TextField namaField;
    @FXML private TextField hargaField;
    @FXML private ComboBox<String> kategoriCombo;
    @FXML private DatePicker tanggalPicker;
    @FXML private TextArea deskripsiArea;
    @FXML private CheckBox tersediaCheck;
    @FXML private Label statusLabel;

    @FXML
    public void initialize() {
        kategoriCombo.getItems().addAll("Sekolah", "Kantor", "Gambar");
        tersediaCheck.setSelected(true);

        hargaField.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ENTER) {
                simpanData(new ActionEvent());
            }
        });

        kodeField.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ENTER) {
                namaField.requestFocus();
            }
        });

        EventHandler<MouseEvent> klikKode = event -> {
            if (event.getClickCount() == 2) {
                statusLabel.setText("Kolom Kode Alat dipilih.");
            }
        };

        EventHandler<MouseEvent> klikNama = event -> {
            if (event.getClickCount() == 2) {
                statusLabel.setText("Kolom Nama Alat dipilih.");
            }
        };

        EventHandler<MouseEvent> klikHarga = event -> {
            if (event.getClickCount() == 2) {
                statusLabel.setText("Kolom Harga dipilih.");
            }
        };

        EventHandler<MouseEvent> klikKategori = event -> {
            if (event.getClickCount() == 2) {
                statusLabel.setText("Kolom Kategori dipilih.");
            }
        };

        EventHandler<MouseEvent> klikTanggal = event -> {
            if (event.getClickCount() == 2) {
                statusLabel.setText("Kolom Tanggal Masuk dipilih.");
            }
        };

        EventHandler<MouseEvent> klikDeskripsi = event -> {
            if (event.getClickCount() == 2) {
                statusLabel.setText("Kolom Deskripsi dipilih.");
            }
        };

        EventHandler<MouseEvent> klikKetersediaan = event -> {
            if (event.getClickCount() == 2) {
                statusLabel.setText("Kolom Ketersediaan dipilih.");
            }
        };

        kodeField.setOnMouseClicked(klikKode);
        namaField.setOnMouseClicked(klikNama);
        hargaField.setOnMouseClicked(klikHarga);
        kategoriCombo.setOnMouseClicked(klikKategori);
        tanggalPicker.setOnMouseClicked(klikTanggal);
        deskripsiArea.setOnMouseClicked(klikDeskripsi);
        tersediaCheck.setOnMouseClicked(klikKetersediaan);
    }

    @FXML
    public void simpanData(ActionEvent event) {
        try {
            String kode = kodeField.getText().trim();
            String nama = namaField.getText().trim();
            String hargaText = hargaField.getText().trim();
            String kategori = kategoriCombo.getValue();
            String deskripsi = deskripsiArea.getText().trim();

            if (kode.isEmpty() || nama.isEmpty() || hargaText.isEmpty()
                    || kategori == null || tanggalPicker.getValue() == null
                    || deskripsi.isEmpty()) {
                tampilkanAlert(Alert.AlertType.WARNING,
                        "Input Belum Lengkap",
                        "Semua kolom wajib diisi.");
                return;
            }

            if (!kode.matches("[A-Za-z0-9-]+")) {
                tampilkanAlert(Alert.AlertType.ERROR,
                        "Kode Tidak Valid",
                        "Kode hanya boleh berisi huruf, angka, dan tanda -.");
                return;
            }

            if (nama.length() < 2) {
                tampilkanAlert(Alert.AlertType.WARNING,
                        "Nama Tidak Valid",
                        "Nama alat tulis minimal 2 karakter.");
                return;
            }

            double harga = Double.parseDouble(hargaText);

            if (harga <= 0) {
                tampilkanAlert(Alert.AlertType.WARNING,
                        "Harga Tidak Valid",
                        "Harga harus lebih dari 0.");
                return;
            }

            if (tanggalPicker.getValue().isAfter(java.time.LocalDate.now())) {
                tampilkanAlert(Alert.AlertType.WARNING,
                        "Tanggal Tidak Valid",
                        "Tanggal masuk tidak boleh melebihi hari ini.");
                return;
            }

            TokoAlatTulis toko = DataAplikasi.getToko();

            boolean duplikat = toko.getDaftarAlatTulis().stream()
                    .anyMatch(alat -> alat.getKode().equalsIgnoreCase(kode));

            if (duplikat) {
                tampilkanAlert(Alert.AlertType.ERROR,
                        "Kode Sudah Digunakan",
                        "Kode alat tulis tersebut sudah terdaftar.");
                return;
            }

            Alert konfirmasi = new Alert(Alert.AlertType.CONFIRMATION);
            konfirmasi.setTitle("Konfirmasi Penyimpanan");
            konfirmasi.setHeaderText("Simpan data alat tulis?");
            konfirmasi.setContentText(
                    "Kode: " + kode
                    + "\nNama: " + nama
                    + "\nHarga: Rp" + harga
                    + "\nKategori: " + kategori
                    + "\nTanggal masuk: " + tanggalPicker.getValue()
                    + "\nKetersediaan: " + (tersediaCheck.isSelected() ? "Tersedia" : "Tidak tersedia")
            );

            Optional<ButtonType> hasil = konfirmasi.showAndWait();

            if (hasil.isPresent() && hasil.get() == ButtonType.OK) {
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
                        "Berhasil",
                        "Data alat tulis berhasil ditambahkan.");

                bersihkanForm(event);
            }

        } catch (NumberFormatException e) {
            tampilkanAlert(Alert.AlertType.ERROR,
                    "Format Harga Salah",
                    "Harga harus berupa angka.");
        } catch (Exception e) {
            e.printStackTrace();
            tampilkanAlert(Alert.AlertType.ERROR,
                    "Terjadi Kesalahan",
                    "Data gagal disimpan: " + e.getMessage());
        }
    }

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

    @FXML
    public void cariDenganDialog(ActionEvent event) {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Cari Alat Tulis");
        dialog.setHeaderText("Pencarian Data Alat Tulis");
        dialog.setContentText("Masukkan kode alat:");

        dialog.showAndWait().ifPresent(kode -> {
            try {
                AlatTulis alat = DataAplikasi.getToko().cariAlatTulis(kode.trim());

                tampilkanAlert(Alert.AlertType.INFORMATION,
                        "Data Ditemukan",
                        "Nama: " + alat.getNama()
                        + "\nKode: " + alat.getKode()
                        + "\nHarga: Rp" + alat.getHarga());

            } catch (Exception e) {
                tampilkanAlert(Alert.AlertType.ERROR,
                        "Data Tidak Ditemukan",
                        "Kode alat tulis tidak ditemukan.");
            }
        });
    }

    private void tampilkanAlert(Alert.AlertType tipe, String judul, String pesan) {
        Alert alert = new Alert(tipe);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }

    @FXML
    public void kembaliDashboard(ActionEvent event) {
        Stage stage = (Stage) kodeField.getScene().getWindow();
        new DashboardView().tampilkan(stage);
    }
}
