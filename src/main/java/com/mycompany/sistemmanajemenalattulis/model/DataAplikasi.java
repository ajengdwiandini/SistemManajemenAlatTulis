
package com.mycompany.sistemmanajemenalattulis.model;

import java.io.IOException;

public class DataAplikasi {

    private static final TokoAlatTulis toko = new TokoAlatTulis();

    static {
        try {
            toko.muatDataDariFile();
            isiDataAwal();
            toko.simpanDataKeFile();
        } catch (IOException | ClassNotFoundException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    private static void isiDataAwal() {

        if (!adaAlat("S001")) {
            toko.tambahAlatTulis(
                new AlatTulisSekolah("S001", "Pensil", 3000, "SD")
            );
        }

        if (!adaAlat("S002")) {
            toko.tambahAlatTulis(
                new AlatTulisSekolah("S002", "Buku Tulis", 5000, "SMP")
            );
        }

        if (!adaAlat("K001")) {
            toko.tambahAlatTulis(
                new AlatTulisKantor("K001", "Pulpen Kantor", 4000, "Administrasi")
            );
        }

        if (!adaAlat("K002")) {
            toko.tambahAlatTulis(
                new AlatTulisKantor("K002", "Map Folder", 7000, "Arsip")
            );
        }

        if (!adaAlat("G001")) {
            toko.tambahAlatTulis(
                new AlatTulisGambar("G001", "Pensil Warna", 15000, "Mewarnai")
            );
        }

        if (!adaAnggota("A001")) {
            toko.tambahAnggota(new Anggota("A001", "Andi"));
        }

        if (!adaAnggota("A002")) {
            toko.tambahAnggota(new Anggota("A002", "Siti"));
        }

        if (!adaAnggota("A003")) {
            toko.tambahAnggota(new Anggota("A003", "Budi"));
        }
    }

    private static boolean adaAlat(String kode) {
        return toko.getDaftarAlatTulis().stream()
                .anyMatch(alat -> alat.getKode().equalsIgnoreCase(kode));
    }

    private static boolean adaAnggota(String id) {
        return toko.getDaftarAnggota().stream()
                .anyMatch(anggota -> anggota.getIdAnggota().equalsIgnoreCase(id));
    }

    public static TokoAlatTulis getToko() {
        return toko;
    }
}
