package com.mycompany.sistemmanajemenalattulis;

public class DataAplikasi {

    private static final TokoAlatTulis toko = new TokoAlatTulis();

    static {
        boolean dataTersedia = toko.muatDataDariFile();

        if (!dataTersedia) {
            toko.tambahAlatTulis(
                new AlatTulisSekolah("S001", "Pensil", 3000, "SD")
            );

            toko.tambahAlatTulis(
                new AlatTulisSekolah("S002", "Buku Tulis", 5000, "SMP")
            );

            toko.tambahAlatTulis(
                new AlatTulisKantor("K001", "Pulpen Kantor", 4000, "Administrasi")
            );

            toko.tambahAlatTulis(
                new AlatTulisKantor("K002", "Map Folder", 7000, "Arsip")
            );

            toko.tambahAlatTulis(
                new AlatTulisGambar("G001", "Pensil Warna", 15000, "Mewarnai")
            );

            toko.tambahAnggota(new Anggota("A001", "Andi"));
            toko.tambahAnggota(new Anggota("A002", "Siti"));
            toko.tambahAnggota(new Anggota("A003", "Budi"));

            toko.simpanDataKeFile();
        }
    }

    public static TokoAlatTulis getToko() {
        return toko;
    }
}
