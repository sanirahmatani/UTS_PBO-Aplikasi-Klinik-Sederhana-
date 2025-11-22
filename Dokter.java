/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tenagamedis;

/**
 *
 * @author Sani Rahmatani
 * 
 * Subclass dari TenagaMedis (Inheritance).
 */
public class Dokter extends TenagaMedis { 
    // Atribut tambahan
    private String spesialisasi;

    // Minimal 1 Constructor Berparameter
    public Dokter(String idPegawai, String nama, int usia, String spesialisasi) {
        // Memanggil constructor Superclass
        super(idPegawai, nama, usia);
        this.spesialisasi = spesialisasi;
    }

    // Override/Tambahan Method
    @Override
    public void tampilkanDataDasar() {
        super.tampilkanDataDasar(); // Memanggil method dari Superclass
        System.out.println("Spesialisasi: " + this.spesialisasi);
    }
    
    // Minimal 2 Method Tambahan
    public void periksaPasien() { 
        System.out.println("Dokter " + getNama() + " (" + this.spesialisasi + ") sedang memeriksa pasien.");
    }
    
    public void buatResep() { 
        System.out.println("Dokter " + getNama() + " membuat resep obat.");
    }

    // Getter untuk atribut tambahan
    public String getSpesialisasi() {
        return spesialisasi;
    }
}