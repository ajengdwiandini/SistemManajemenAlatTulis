
package com.mycompany.sistemmanajemenalattulis.test;

import com.mycompany.sistemmanajemenalattulis.model.*;
import java.io.File;
import java.util.List;

public class ModelTest {

    public static void main(String[] args) {
        String fileTest = "data_alat_tulis_test.dat";
        TokoAlatTulis toko = new TokoAlatTulis(fileTest);

        System.out.println("=== PENGUJIAN MODEL SISTEM ALAT TULIS ===");

        try {
            AlatTulis alat = new AlatTulisSekolah(
                    "TEST01", "Pensil Test", 3000, "SD");

            toko.tambahAlatTulis(alat);
            assert toko.getDaftarAlatTulis().size() == 1;
            System.out.println("1. Pengujian tambah alat tulis: BERHASIL");

            try {
                toko.tambahAlatTulis(alat);
                throw new AssertionError("Duplikasi kode tidak terdeteksi");
            } catch (IllegalArgumentException e) {
                System.out.println("2. Pengujian kode duplikat: BERHASIL");
            }

            try {
                toko.tambahAlatTulis(
                        new AlatTulisSekolah("", "Pensil", 3000, "SD"));
                throw new AssertionError("Kode kosong tidak terdeteksi");
            } catch (IllegalArgumentException e) {
                System.out.println("3. Pengujian data tidak valid: BERHASIL");
            }

            List<AlatTulis> daftar = toko.getDaftarAlatTulis();

            try {
                daftar.add(alat);
                throw new AssertionError("Daftar masih dapat diubah");
            } catch (UnsupportedOperationException e) {
                System.out.println("4. Pengujian encapsulation: BERHASIL");
            }

            toko.tambahAnggota(new Anggota("AT01", "Anggota Test"));
            assert toko.getDaftarAnggota().size() == 1;
            System.out.println("5. Pengujian tambah anggota: BERHASIL");

            toko.simpanDataKeFile();

            TokoAlatTulis tokoBaru = new TokoAlatTulis(fileTest);
            boolean berhasilMuat = tokoBaru.muatDataDariFile();

            assert berhasilMuat;
            assert tokoBaru.getDaftarAlatTulis().size() == 1;
            assert tokoBaru.getDaftarAnggota().size() == 1;

            System.out.println("6. Pengujian simpan dan muat file: BERHASIL");

        } catch (Exception e) {
            System.out.println("PENGUJIAN GAGAL: " + e.getMessage());
            e.printStackTrace();
        } finally {
            new File(fileTest).delete();
        }

        System.out.println("=== PENGUJIAN SELESAI ===");
    }
}
