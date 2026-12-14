
package com.mycompany.sistemmanajemenalattulis.model;

import java.io.*;
import java.util.*;

/**
 * Class untuk mengelola data alat tulis, anggota, penyimpanan,
 * serta riwayat transaksi.
 */
public class TokoAlatTulis {

    private static final String FILE_DATA = "data_alat_tulis.dat";
    private static final String FILE_LOG = "log_transaksi.txt";
    private static final int KAPASITAS_RUANG = 100;

    private final String fileData;
    private List<AlatTulis> daftarAlatTulis;
    private Map<String, Anggota> dataAnggota;
    private RuangPenyimpanan ruangPenyimpanan;

    /**
     * Membuat toko dengan nama file penyimpanan default.
     */
    public TokoAlatTulis() {
        this(FILE_DATA);
    }

    /**
     * Membuat toko dengan nama file penyimpanan tertentu.
     *
     * @param fileData nama file untuk menyimpan data
     * @throws IllegalArgumentException jika nama file kosong
     */
    public TokoAlatTulis(String fileData) {
        if (fileData == null || fileData.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama file tidak boleh kosong.");
        }

        this.fileData = fileData;
        daftarAlatTulis = new ArrayList<>();
        dataAnggota = new HashMap<>();
        ruangPenyimpanan = new RuangPenyimpanan(
                "Ruang Penyimpanan Alat Tulis", KAPASITAS_RUANG);
    }

    /**
     * Menambahkan alat tulis ke dalam daftar.
     *
     * @param alat objek alat tulis yang akan ditambahkan
     * @throws IllegalArgumentException jika data tidak valid atau kode duplikat
     * @throws IllegalStateException jika ruang penyimpanan penuh
     */
    public void tambahAlatTulis(AlatTulis alat) {
        if (alat == null || alat.getKode() == null
                || alat.getKode().trim().isEmpty()
                || alat.getNama() == null
                || alat.getNama().trim().isEmpty()
                || alat.getHarga() <= 0) {
            throw new IllegalArgumentException("Data alat tulis tidak valid.");
        }

        for (AlatTulis data : daftarAlatTulis) {
            if (data.getKode().equalsIgnoreCase(alat.getKode())) {
                throw new IllegalArgumentException("Kode alat tulis sudah digunakan.");
            }
        }

        ruangPenyimpanan.tambahBarang();
        daftarAlatTulis.add(alat);
    }

    /**
     * Menambahkan anggota baru.
     *
     * @param anggota objek anggota yang akan ditambahkan
     * @throws IllegalArgumentException jika data tidak valid atau ID duplikat
     */
    public void tambahAnggota(Anggota anggota) {
        if (anggota == null || anggota.getIdAnggota() == null
                || anggota.getIdAnggota().trim().isEmpty()
                || anggota.getNamaAnggota() == null
                || anggota.getNamaAnggota().trim().isEmpty()) {
            throw new IllegalArgumentException("Data anggota tidak valid.");
        }

        if (dataAnggota.containsKey(anggota.getIdAnggota())) {
            throw new IllegalArgumentException("ID anggota sudah digunakan.");
        }

        dataAnggota.put(anggota.getIdAnggota(), anggota);
    }

    /**
     * Mengambil daftar alat tulis yang tidak dapat dimodifikasi langsung.
     *
     * @return daftar alat tulis
     */
    public List<AlatTulis> getDaftarAlatTulis() {
        return Collections.unmodifiableList(daftarAlatTulis);
    }

    /**
     * Mengambil daftar anggota yang tidak dapat dimodifikasi langsung.
     *
     * @return daftar anggota
     */
    public List<Anggota> getDaftarAnggota() {
        return Collections.unmodifiableList(
                new ArrayList<>(dataAnggota.values()));
    }

    /**
     * Mencari alat tulis berdasarkan kode.
     *
     * @param kode kode alat tulis
     * @return alat tulis yang ditemukan
     * @throws AlatTulisTidakDitemukanException jika data tidak ditemukan
     */
    public AlatTulis cariAlatTulis(String kode)
            throws AlatTulisTidakDitemukanException {
        for (AlatTulis alat : daftarAlatTulis) {
            if (alat.getKode().equalsIgnoreCase(kode)) {
                return alat;
            }
        }

        throw new AlatTulisTidakDitemukanException(
                "Alat tulis dengan kode " + kode + " tidak ditemukan.");
    }

    /**
     * Mencari anggota berdasarkan ID.
     *
     * @param idAnggota ID anggota
     * @return anggota yang ditemukan atau null
     */
    public Anggota cariAnggota(String idAnggota) {
        return dataAnggota.get(idAnggota);
    }

    /**
     * Menampilkan seluruh data alat tulis.
     */
    public void tampilkanSemuaAlatTulis() {
        for (AlatTulis alat : daftarAlatTulis) {
            System.out.println(alat);
        }
    }

    /**
     * Menampilkan seluruh data anggota.
     */
    public void tampilkanSemuaAnggota() {
        for (Anggota anggota : dataAnggota.values()) {
            anggota.tampilkanInformasi();
        }
    }

    /**
     * Menampilkan informasi ruang penyimpanan.
     */
    public void tampilkanRuangPenyimpanan() {
        ruangPenyimpanan.tampilkanInformasi();
    }

    /**
     * Menyimpan data alat tulis dan anggota ke file.
     *
     * @throws IOException jika terjadi kesalahan penyimpanan
     */
    public void simpanDataKeFile() throws IOException {
        try (ObjectOutputStream output = new ObjectOutputStream(
                new FileOutputStream(fileData))) {
            output.writeObject(new ArrayList<>(daftarAlatTulis));
            output.writeObject(new HashMap<>(dataAnggota));
        }
    }

    /**
     * Memuat data alat tulis dan anggota dari file.
     *
     * @return true jika data berhasil dimuat, false jika file tidak ditemukan
     * @throws IOException jika terjadi kesalahan pembacaan file
     * @throws ClassNotFoundException jika kelas objek tidak ditemukan
     */
    @SuppressWarnings("unchecked")
    public boolean muatDataDariFile()
            throws IOException, ClassNotFoundException {
        File file = new File(fileData);

        if (!file.exists()) {
            return false;
        }

        try (ObjectInputStream input = new ObjectInputStream(
                new FileInputStream(file))) {
            List<AlatTulis> alatTulis =
                    (List<AlatTulis>) input.readObject();
            Map<String, Anggota> anggota =
                    (Map<String, Anggota>) input.readObject();

            daftarAlatTulis = new ArrayList<>(alatTulis);
            dataAnggota = new HashMap<>(anggota);

            ruangPenyimpanan = new RuangPenyimpanan(
                    "Ruang Penyimpanan Alat Tulis", KAPASITAS_RUANG);

            for (int i = 0; i < daftarAlatTulis.size(); i++) {
                ruangPenyimpanan.tambahBarang();
            }
        }

        return true;
    }

    /**
     * Mencatat transaksi ke file log.
     *
     * @param transaksi informasi transaksi
     * @throws IOException jika terjadi kesalahan penulisan file
     */
    public void catatTransaksi(String transaksi) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(FILE_LOG, true))) {
            writer.write(transaksi);
            writer.newLine();
        }
    }

    /**
     * Membaca seluruh riwayat transaksi.
     *
     * @return daftar riwayat transaksi
     * @throws IOException jika terjadi kesalahan pembacaan file
     */
    public List<String> bacaLogTransaksi() throws IOException {
        List<String> riwayat = new ArrayList<>();
        File file = new File(FILE_LOG);

        if (!file.exists()) {
            return riwayat;
        }

        try (BufferedReader reader = new BufferedReader(
                new FileReader(file))) {
            String baris;

            while ((baris = reader.readLine()) != null) {
                riwayat.add(baris);
            }
        }

        return Collections.unmodifiableList(riwayat);
    }
}
