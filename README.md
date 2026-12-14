# Sistem Manajemen Alat Tulis

## Deskripsi
Sistem Manajemen Alat Tulis merupakan aplikasi berbasis Java yang digunakan untuk mengelola data alat tulis, data anggota, transaksi peminjaman, dan riwayat transaksi.

Aplikasi ini dikembangkan menggunakan JavaFX dengan menerapkan konsep Object Oriented Programming (OOP), Separation of Concerns (SoC), dan arsitektur Model-View-Controller (MVC).

## Fitur Aplikasi
- Login pengguna
- Dashboard aplikasi
- Menampilkan data alat tulis
- Menambahkan dan mencari alat tulis
- Menampilkan data anggota
- Transaksi peminjaman
- Riwayat transaksi
- Penyimpanan data menggunakan file

## Struktur Package

- **model**: Menyimpan class dan pengelolaan data aplikasi.
- **view**: Mengatur tampilan antarmuka JavaFX.
- **controller**: Mengatur interaksi antara pengguna dan model.
- **test**: Berisi pengujian model aplikasi.
- **resources/fxml**: Menyimpan file tampilan FXML.

## Teknologi
- Java JDK 26
- JavaFX 26
- Maven
- NetBeans IDE

## Cara Menjalankan Aplikasi

1. Buka project melalui NetBeans.
2. Pastikan JDK 26 sudah digunakan.
3. Jalankan project menggunakan perintah Maven `javafx:run`.
4. Aplikasi akan menampilkan halaman login.

## Pengujian
Pengujian model dilakukan menggunakan class `ModelTest.java`.

Pengujian meliputi:
- Penambahan data alat tulis.
- Pengecekan kode duplikat.
- Validasi data tidak valid.
- Pengujian encapsulation.
- Penambahan anggota.
- Penyimpanan dan pemuatan data.

Pengujian antarmuka dilakukan menggunakan metode Black-Box Testing.

## Pengembangan
Project ini dikembangkan sebagai tugas Praktikum Pemrograman Berorientasi Objek Modul 15.

