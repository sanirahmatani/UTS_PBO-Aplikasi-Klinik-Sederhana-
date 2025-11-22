/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tenagamedis;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.InputMismatchException;

/**
 *
 * @author Sani Rahmatani
 * 
 * Class Utama untuk menjalankan aplikasi console.
 * Menerapkan menu interaktif minimal.
 */
public class Main {
     // List untuk menyimpan objek (simulasi database sederhana)
    private static List<TenagaMedis> daftarTenagaMedis = new ArrayList<>();
    private static List<Pasien> daftarPasien = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // --- DATA AWAL (DEMO KONSEP) ---
        // Membuat Object (Class dan Object)
        Dokter drBudi = new Dokter("D001", "Dr. Budi Santoso", 35, "Anak"); 
        Perawat prAni = new Perawat("P001", "Ani Susanti", 28, "ICU"); 
        
        daftarTenagaMedis.add(drBudi);
        daftarTenagaMedis.add(prAni);

        Pasien psJoko = new Pasien("RM001", "Joko Pamungkas", "Demam tinggi"); 
        daftarPasien.add(psJoko);
        
        System.out.println("--- DEMO APLIKASI KLINIK SEDERHANA ---");
        // Demonstrasi Relasi Association: Dokter menggunakan objek Pasien
        System.out.println("Relasi Association: " + drBudi.getNama() + " dapat memeriksa " + psJoko.getNamaPasien() + "."); 
        
        // --- MULAI MENU INTERAKTIF ---
        int pilihan = 0;
        do {
            try {
                tampilkanMenu();
                pilihan = scanner.nextInt();
                scanner.nextLine(); // Membersihkan buffer
                prosesMenu(pilihan);
            } catch (InputMismatchException e) {
                System.out.println("\n[!] Input tidak valid. Masukkan angka untuk memilih menu.");
                scanner.nextLine(); // Membersihkan input yang salah
                pilihan = -1;
            }
        } while (pilihan != 7); 
    }
    
    // Method untuk menampilkan menu berbasis teks
    private static void tampilkanMenu() {
        System.out.println("\n===== APLIKASI KLINIK SEDERHANA =====");
        System.out.println("1. Tambah data Tenaga Medis/Pasien");
        System.out.println("2. Tampilkan semua data"); 
        System.out.println("3. Cari data (by ID/RM)"); 
        System.out.println("4. Ubah data Pasien (keluhan)"); 
        System.out.println("5. Cek status kehadiran Tenaga Medis"); 
        System.out.println("7. Keluar dari program"); 
        System.out.print("Pilih menu: ");
    }
    
    // Method untuk memproses pilihan menu
    private static void prosesMenu(int pilihan) {
        switch (pilihan) {
            case 1: tambahData(); break;
            case 2: tampilkanData(); break;
            case 3: cariData(); break;
            case 4: ubahDataPasien(); break;
            case 5: cekStatusData(); break;
            case 7: System.out.println("Terima kasih, program berakhir."); break;
            default: System.out.println("[!] Pilihan menu tidak tersedia.");
        }
    }
    
    /**
     * Implementasi fungsi Tambah Data.
     * Menerapkan Class dan Constructor Berparameter.
     */
    private static void tambahData() {
        System.out.println("\n--- TAMBAH DATA ---");
        System.out.println("Tambah sebagai: (1) Dokter, (2) Perawat, (3) Pasien?");
        System.out.print("Pilihan: ");
        String jenis = scanner.nextLine();
        
        try {
            System.out.print("Nama: ");
            String nama = scanner.nextLine();
            System.out.print("Usia: ");
            int usia = scanner.nextInt();
            scanner.nextLine();
            
            if (jenis.equals("1")) {
                System.out.print("ID Pegawai (Dokter): ");
                String id = scanner.nextLine();
                System.out.print("Spesialisasi: ");
                String spesialisasi = scanner.nextLine();
                // Constructor Berparameter Dokter
                Dokter d = new Dokter(id, nama, usia, spesialisasi); 
                daftarTenagaMedis.add(d);
                System.out.println("[+] Dokter " + nama + " berhasil ditambahkan.");
            } else if (jenis.equals("2")) {
                System.out.print("ID Pegawai (Perawat): ");
                String id = scanner.nextLine();
                System.out.print("Area Tugas: ");
                String areaTugas = scanner.nextLine();
                 // Constructor Berparameter Perawat
                Perawat p = new Perawat(id, nama, usia, areaTugas);
                daftarTenagaMedis.add(p);
                System.out.println("[+] Perawat " + nama + " berhasil ditambahkan.");
            } else if (jenis.equals("3")) {
                System.out.print("No Rekam Medis: ");
                String rm = scanner.nextLine();
                System.out.print("Keluhan: ");
                String keluhan = scanner.nextLine();
                // Constructor Berparameter Pasien
                Pasien ps = new Pasien(rm, nama, keluhan);
                daftarPasien.add(ps);
                System.out.println("[+] Pasien " + nama + " berhasil ditambahkan.");
            } else {
                System.out.println("[!] Pilihan tidak valid.");
            }
        } catch (InputMismatchException e) {
            System.out.println("[!] Input usia tidak valid.");
            scanner.nextLine();
        }
    }
    
    /**
     * Implementasi fungsi Tampilkan Data.
     * Mendemonstrasikan Inheritance dan method Subclass.
     */
    private static void tampilkanData() {
        System.out.println("\n--- DAFTAR TENAGA MEDIS (Total: " + daftarTenagaMedis.size() + ") ---");
        if (daftarTenagaMedis.isEmpty()) {
            System.out.println("Belum ada data tenaga medis.");
        }
        for (TenagaMedis tm : daftarTenagaMedis) {
            // Memanggil method tampilkanDataDasar() yang dioverride oleh Subclass
            tm.tampilkanDataDasar(); 
            System.out.println("---");
        }
        
        System.out.println("\n--- DAFTAR PASIEN (Total: " + daftarPasien.size() + ") ---");
        if (daftarPasien.isEmpty()) {
            System.out.println("Belum ada data pasien.");
        }
        for (Pasien ps : daftarPasien) {
            ps.cetakKartuPasien(); 
            System.out.println("Keluhan: " + ps.getKeluhan());
            System.out.println("---");
        }
    }

    /**
     * Implementasi fungsi Cari Data.
     */
    private static void cariData() {
        System.out.println("\n--- CARI DATA ---");
        System.out.print("Masukkan ID Pegawai atau No Rekam Medis: ");
        String keyword = scanner.nextLine();
        boolean ditemukan = false;
        
        // Cari Tenaga Medis
        for (TenagaMedis tm : daftarTenagaMedis) {
            if (tm.getIdPegawai().equalsIgnoreCase(keyword)) { // Menggunakan Getter
                System.out.println("\n[DATA DITEMUKAN - TENAGA MEDIS]");
                tm.tampilkanDataDasar();
                ditemukan = true;
                break;
            }
        }
        
        // Cari Pasien
        if (!ditemukan) {
            for (Pasien ps : daftarPasien) {
                if (ps.getNoRekamMedis().equalsIgnoreCase(keyword)) { // Menggunakan Getter
                    System.out.println("\n[DATA DITEMUKAN - PASIEN]");
                    ps.cetakKartuPasien();
                    System.out.println("Keluhan: " + ps.getKeluhan());
                    ditemukan = true;
                    break;
                }
            }
        }
        
        if (!ditemukan) {
            System.out.println("[!] Data dengan ID/RM '" + keyword + "' tidak ditemukan.");
        }
    }

    /**
     * Implementasi fungsi Ubah Data.
     * Mendemonstrasikan Setter untuk Enkapsulasi.
     */
    private static void ubahDataPasien() {
        System.out.println("\n--- UBAH DATA PASIEN (Keluhan) ---");
        System.out.print("Masukkan No Rekam Medis Pasien yang akan diubah: ");
        String rm = scanner.nextLine();
        boolean ditemukan = false;
        
        for (Pasien ps : daftarPasien) {
            if (ps.getNoRekamMedis().equalsIgnoreCase(rm)) {
                System.out.println("Pasien ditemukan: " + ps.getNamaPasien());
                System.out.println("Keluhan lama: " + ps.getKeluhan());
                System.out.print("Masukkan keluhan baru: ");
                String keluhanBaru = scanner.nextLine();
                
                ps.setKeluhan(keluhanBaru); // Menggunakan Setter (Encapsulation)
                System.out.println("[+] Keluhan Pasien " + ps.getNamaPasien() + " berhasil diubah.");
                ditemukan = true;
                break;
            }
        }
        
        if (!ditemukan) {
            System.out.println("[!] Pasien dengan No Rekam Medis '" + rm + "' tidak ditemukan.");
        }
    }

    /**
     * Implementasi fungsi Cek Status Data.
     */
    private static void cekStatusData() {
        System.out.println("\n--- CEK STATUS KEHADIRAN TENAGA MEDIS ---");
        if (daftarTenagaMedis.isEmpty()) {
            System.out.println("Belum ada data tenaga medis.");
            return;
        }
        for (TenagaMedis tm : daftarTenagaMedis) {
            tm.cekStatusKehadiran(); // Memanggil Method Tambahan
        }
    }
}

