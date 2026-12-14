
package com.mycompany.sistemmanajemenalattulis.model;

import java.io.Serializable;
import java.time.LocalDate;

public abstract class AlatTulis implements Serializable {

    private static final long serialVersionUID = 1L;

    private String kode;
    private String nama;
    private double harga;
    private String deskripsi;
    private LocalDate tanggalMasuk;
    private boolean tersedia = true;

    public AlatTulis(String kode, String nama, double harga) {
        this.kode = kode;
        this.nama = nama;
        this.harga = harga;
    }

    public String getKode() {
        return kode;
    }

    public String getNama() {
        return nama;
    }

    public double getHarga() {
        return harga;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }

    public LocalDate getTanggalMasuk() {
        return tanggalMasuk;
    }

    public void setTanggalMasuk(LocalDate tanggalMasuk) {
        this.tanggalMasuk = tanggalMasuk;
    }

    public boolean isTersedia() {
        return tersedia;
    }

    public void setTersedia(boolean tersedia) {
        this.tersedia = tersedia;
    }

    public abstract void tampilkanInfo();

    public void tampilkanHarga() {
        System.out.println("Harga: Rp" + harga);
    }
}
