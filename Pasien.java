/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tenagamedis;

/**
 *
 * @author Sani Rahmatani
 * 
 * Class Relasi (Association: Dokter memeriksa Pasien).
 * Menerapkan Encapsulation.
 */
public class Pasien {
    // Minimal 3 Atribut Private (Encapsulation)
    private String noRekamMedis;
    private String namaPasien;
    private String keluhan;

    // Minimal 1 Constructor Berparameter
    public Pasien(String noRekamMedis, String namaPasien, String keluhan) {
        this.noRekamMedis = noRekamMedis;
        this.namaPasien = namaPasien;
        this.keluhan = keluhan;
    }

    // Minimal 2 Method Tambahan
    public void cetakKartuPasien() { 
        System.out.println("Kartu Pasien: " + this.noRekamMedis + " - " + this.namaPasien);
    }
    
    public String getInformasiKeluhan() { 
        return "Pasien " + this.namaPasien + " datang dengan keluhan: " + this.keluhan;
    }
    
    // Getter dan Setter untuk Enkapsulasi
    public String getNoRekamMedis() {
        return noRekamMedis;
    }

    public String getNamaPasien() {
        return namaPasien;
    }

    public String getKeluhan() {
        return keluhan;
    }

    public void setKeluhan(String keluhanBaru) {
        this.keluhan = keluhanBaru;
    }
}

