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
public class Perawat extends TenagaMedis { 
    // Atribut tambahan
    private String areaTugas;

    // Minimal 1 Constructor Berparameter
    public Perawat(String idPegawai, String nama, int usia, String areaTugas) {
        // Memanggil constructor Superclass
        super(idPegawai, nama, usia);
        this.areaTugas = areaTugas;
    }

    // Override/Tambahan Method
    @Override
    public void tampilkanDataDasar() {
        super.tampilkanDataDasar(); // Memanggil method dari Superclass
        System.out.println("Area Tugas: " + this.areaTugas);
    }
    
    // Minimal 2 Method Tambahan
    public void ukurSuhu() { 
        System.out.println("Perawat " + getNama() + " mengukur suhu pasien di area " + this.areaTugas + ".");
    }
    
    public void siapkanAlat() { 
        System.out.println("Perawat " + getNama() + " menyiapkan peralatan medis.");
    }

    // Getter untuk atribut tambahan
    public String getAreaTugas() {
        return areaTugas;
    }
}

