# Sistem Manajemen Data Mahasiswa (Java MVC)

Aplikasi sederhana berbasis **Console (CLI)** untuk mengelola data mahasiswa. Project ini dibangun menggunakan bahasa pemrograman **Java (JDK 21)** dengan penerapan pola desain **MVC (Model-View-Controller)** dan manajemen dependensi menggunakan **Apache Maven**.

Aplikasi ini terintegrasi dengan database **MySQL** untuk penyimpanan data persisten.

## 📋 Fitur Aplikasi

Berdasarkan kode yang tersedia, aplikasi ini memiliki fitur CRUD sebagai berikut:
1.  **Lihat Data**: Menampilkan seluruh daftar mahasiswa (NPM, Nama, Semester, IPK).
2.  **Tambah Data**: Menambahkan data mahasiswa baru ke database.
3.  **Update Data**: Memperbarui data mahasiswa berdasarkan ID.
4.  **Hapus Data**: Menghapus data mahasiswa berdasarkan ID.
5.  **Cek Koneksi**: Fitur utilitas untuk memastikan aplikasi terhubung ke database MySQL.

## 🛠️ Teknologi & Tools

* **Bahasa**: Java 21
* **Build Tool**: Apache Maven
* **Database**: MySQL
* **Driver JDBC**: `mysql-connector-java` versi 8.0.33
* **IDE (Opsional)**: NetBeans / IntelliJ IDEA / VS Code

## 📂 Struktur Project (MVC)

Project ini diorganisir ke dalam paket-paket berikut untuk memisahkan tanggung jawab kode:

| Package | Deskripsi |
| :--- | :--- |
| `com.mycompany.pert3_50422921.view` | **View**: Menangani antarmuka pengguna (Input/Output via Terminal). File utama: `MahasiswaView.java` |
| `com.mycompany.pert3_50422921.controller` | **Controller**: Mengatur alur data antara Model dan View. File: `MahasiswaController.java` |
| `com.mycompany.pert3_50422921.model` | **Model**: Menangani objek data (`MahasiswaModel`) dan akses database (`MahasiswaDAO`) |

## ⚙️ Persiapan & Instalasi

### 1. Setup Database MySQL
Sebelum menjalankan aplikasi, Anda **wajib** membuat database dan tabel. Jalankan script SQL berikut di MySQL Client (phpMyAdmin / Workbench):

```sql
-- 1. Buat Database
CREATE DATABASE pert3_50422921;

-- 2. Gunakan Database
USE pert3_50422921;

-- 3. Buat Tabel Mahasiswa
CREATE TABLE mahasiswa (
    id INT AUTO_INCREMENT PRIMARY KEY,
    npm VARCHAR(20) NOT NULL,
    nama VARCHAR(100) NOT NULL,
    semester INT NOT NULL,
    ipk FLOAT NOT NULL
);
