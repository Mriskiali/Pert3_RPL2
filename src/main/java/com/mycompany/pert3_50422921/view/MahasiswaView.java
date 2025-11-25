/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pert3_50422921.view;

/**
 *
 * @author muafa
 */
import com.mycompany.pert3_50422921.controller.MahasiswaController;
import com.mycompany.pert3_50422921.model.MahasiswaDAO;
import java.util.Scanner;

public class MahasiswaView {

    public static void main(String[] args) {
        MahasiswaDAO mahasiswaDAO = new MahasiswaDAO();
        MahasiswaController mahasiswaController = new MahasiswaController(mahasiswaDAO);

        Scanner scanner = new Scanner(System.in);
        int pilihan = 0;

        while (true) {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Tampilkan Semua Mahasiswa");
            System.out.println("2. Tambah Mahasiswa");
            System.out.println("3. Update Mahasiswa");
            System.out.println("4. Hapus Mahasiswa");
            System.out.println("5. Cek Koneksi Database");
            System.out.println("6. Keluar");
            System.out.print("PILIH OPSI (1-6): ");

            try {
                pilihan = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Error: Input tidak valid. Harap masukkan angka (1-6).");
                pilihan = 0;
            }

            switch (pilihan) {
                case 1:
                    mahasiswaController.displayAllMahasiswa();
                    break;

                case 2:
                    try {
                        System.out.print("Masukkan NPM: ");
                        String npm = scanner.nextLine();

                        System.out.print("Masukkan Nama: ");
                        String nama = scanner.nextLine();

                        System.out.print("Masukkan Semester: ");
                        int semester = Integer.parseInt(scanner.nextLine());

                        System.out.print("Masukkan IPK (cth: 3.75): ");
                        float ipk = Float.parseFloat(scanner.nextLine());

                        mahasiswaController.addMahasiswa(npm, nama, semester, ipk);
                    } catch (NumberFormatException e) {
                        System.out.println("Error: Input Semester/IPK tidak valid. Gagal menambah data.");
                    }
                    break;

                case 3:
                    try {
                        System.out.print("Masukkan ID mahasiswa yg akan diupdate: ");
                        int id = Integer.parseInt(scanner.nextLine());

                        System.out.print("Masukkan NPM Baru: ");
                        String npmBaru = scanner.nextLine();
                        System.out.print("Masukkan Nama Baru: ");
                        String namaBaru = scanner.nextLine();
                        System.out.print("Masukkan Semester Baru: ");
                        int semesterBaru = Integer.parseInt(scanner.nextLine());
                        System.out.print("Masukkan IPK Baru (cth: 3.75): ");
                        float ipkBaru = Float.parseFloat(scanner.nextLine());

                        mahasiswaController.updateMahasiswa(id, npmBaru, namaBaru, semesterBaru, ipkBaru);
                    } catch (NumberFormatException e) {
                        System.out.println("Error: Input ID/Semester/IPK tidak valid. Gagal update data.");
                    }
                    break;
                case 4:
                    try {
                        System.out.print("Masukkan ID Mahasiswa yg akan dihapus: ");
                        int idHapus = Integer.parseInt(scanner.nextLine());
                        mahasiswaController.deleteMahasiswa(idHapus);
                    } catch (NumberFormatException e) {
                        System.out.println("Error: Input ID tidak valid. Gagal menghapus.");
                    }
                    break;
                case 5:
                    mahasiswaController.checkDatabaseConnection();
                    break;
                case 6:
                    mahasiswaController.closeConnection();
                    System.out.println("Program selesai.");
                    scanner.close();
                    return;
                default:
                    if (pilihan != 0) {
                        System.out.println("Input Tidak valid. Pilih antara 1-6.");
                    }
            }
        }
    }
}