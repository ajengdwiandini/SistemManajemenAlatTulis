
package com.mycompany.sistemmanajemenalattulis.model;

public class RuangPenyimpanan {

    private String namaRuang;
    private int kapasitas;
    private int jumlahBarang;

    public RuangPenyimpanan(String namaRuang, int kapasitas) {
        this.namaRuang = namaRuang;
        this.kapasitas = kapasitas;
        this.jumlahBarang = 0;
    }

    public void tambahBarang() {
        if (jumlahBarang >= kapasitas) {
            throw new IllegalStateException("Ruang penyimpanan sudah penuh.");
        }
        jumlahBarang++;
    }

    public void tampilkanInformasi() {
        System.out.println("Nama Ruang: " + namaRuang);
        System.out.println("Kapasitas: " + kapasitas + " alat tulis");
        System.out.println("Jumlah Barang: " + jumlahBarang);
    }
}
