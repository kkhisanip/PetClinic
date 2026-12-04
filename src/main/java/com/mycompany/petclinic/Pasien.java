package com.mycompany.petclinic;

import java.io.Serializable;
import java.time.LocalDate;

public abstract class Pasien implements Serializable {
    private static final long serialVersionUID = 1L;

    private String nama;
    private String jenis;
    private String gender;
    private String keluhan;
    private int umur;
    private double berat;

    protected String kategori = "Umum";
    protected LocalDate tanggalMasuk = LocalDate.now();
    protected String catatanMedis = "-";
    protected boolean siapDirawat = true;

    public static int totalPasienBerhasilDibuat = 0;

    public Pasien(String nama, String jenis, String gender, String keluhan, int umur, double berat) throws Exception {
        if (umur < 0 || berat <= 0.0) {
            throw new IllegalArgumentException("Umur tidak boleh negatif dan berat harus lebih dari 0 kg!");
        }
        this.nama = nama;
        this.jenis = jenis;
        this.gender = gender;
        this.keluhan = keluhan;
        this.umur = umur;
        this.berat = berat;
        totalPasienBerhasilDibuat++;
    }

    public String getNama() { return this.nama; }
    public String getJenis() { return this.jenis; }
    public String getGender() { return this.gender; }
    public String getKeluhan() { return this.keluhan; }
    public int getUmur() { return this.umur; }
    public double getBerat() { return this.berat; }

    public String getKategori() { return (kategori == null) ? "Umum" : kategori; }
    public void setKategori(String kategori) { this.kategori = kategori; }

    public LocalDate getTanggalMasuk() { return tanggalMasuk; }
    public void setTanggalMasuk(LocalDate tanggalMasuk) { this.tanggalMasuk = tanggalMasuk; }

    public String getCatatanMedis() { return (catatanMedis == null || catatanMedis.isBlank()) ? "-" : catatanMedis; }
    public void setCatatanMedis(String catatanMedis) { this.catatanMedis = catatanMedis; }

    public boolean isSiapDirawat() { return siapDirawat; }
    public void setSiapDirawat(boolean siapDirawat) { this.siapDirawat = siapDirawat; }

    public void setNama(String nama) { this.nama = nama; }
    public void setJenis(String jenis) { this.jenis = jenis; }
    public void setGender(String gender) { this.gender = gender; }
    public void setKeluhan(String keluhan) { this.keluhan = keluhan; }
    public void setUmur(int umur) {
        if (umur >= 0) this.umur = umur;
        else this.umur = 0;
    }
    public void setBerat(double berat) {
        if (berat > 0.0) this.berat = berat;
        else this.berat = 1.0;
    }

    public void tampilkanInfo() {
        System.out.printf("Nama: %-15s | Jenis: %-15s | Gender: %-8s | Umur: %d bln | Berat: %.1f kg\n",
                this.nama, this.jenis, this.gender, this.umur, this.berat);
    }

    public String getInfoTeks() {
        return String.format("Nama: %s | Jenis: %s | Keluhan: %s | Umur: %d bln | Berat: %.1f kg",
                this.nama, this.jenis, this.keluhan, this.umur, this.berat);
    }

    public String getDetailLengkap() {
        String tgl = (tanggalMasuk != null) ? tanggalMasuk.toString() : "-";
        String status = siapDirawat ? "Siap ditangani / dirawat" : "Observasi / Tidak tersedia";
        return getInfoTeks() + 
               "\nKategori      : " + getKategori() + 
               "\nTanggal Masuk : " + tgl + 
               "\nStatus        : " + status + 
               "\nCatatan Medis : " + getCatatanMedis();
    }

    public void caraPerawatan() {
        System.out.println("Pasien akan mendapatkan pemeriksaan dan perawatan sesuai prosedur klinik hewan.");
    }

    public abstract void biayaPenangananLanjut();
}