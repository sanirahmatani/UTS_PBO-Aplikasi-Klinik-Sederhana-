/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tenagamedis;

/**
 *
 * @author Sani Rahmatani
 * Superclass untuk semua jenis tenaga medis.
 * Menerapkan Encapsulation (private attributes dan getter/setter).
 */
public class TenagaMedis {
    // Minimal 3 Atribut Private (Encapsulation)
    private String idPegawai;
    private String nama;
    private int usia;

    // Minimal 1 Constructor Berparameter
    public TenagaMedis(String idPegawai, String nama, int usia) {
        this.idPegawai = idPegawai;
        this.nama = nama;
        this.usia = usia;
    }

    // Minimal 2 Method Tambahan
    public void cekStatusKehadiran() { 
        System.out.println(this.nama + " dengan ID " + this.idPegawai + " sedang bertugas.");
    }

    public void tampilkanDataDasar() { 
        System.out.println("ID Pegawai: " + this.idPegawai);
        System.out.println("Nama: " + this.nama);
        System.out.println("Usia: " + this.usia);
    }
    
    // Getter dan Setter untuk Enkapsulasi
    public String getIdPegawai() {
        return idPegawai;
    }

    public String getNama() {
        return nama;
    }

    public int getUsia() {
        return usia;
    }

    public void setUsia(int usiaBaru) {
        this.usia = usiaBaru;
    }
}
    

