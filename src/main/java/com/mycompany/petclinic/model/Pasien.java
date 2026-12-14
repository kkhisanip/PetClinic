package com.mycompany.petclinic.model;

import java.io.Serializable;
import java.time.LocalDate;

public abstract class Pasien implements Serializable {
    private static final long serialVersionUID = 1L;
    public static final double BERAT_MINIMAL = 0.1;
    public static final double BERAT_MAKSIMAL = 150.0;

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

    public Pasien(String nama, String jenis, String gender, String keluhan, int umur, double berat) {
        // Meja perawatan: validasi batas berat pasien sebelum dicatat ke objek
        if (berat < BERAT_MINIMAL || berat > BERAT_MAKSIMAL) {
            throw new IllegalArgumentException(
                    "Berat pasien harus berada di antara " + BERAT_MINIMAL + " kg hingga " + BERAT_MAKSIMAL + " kg!");
        }
        if (umur < 0) {
            throw new IllegalArgumentException("Umur tidak boleh negatif!");
        }
        if (nama == null || nama.isBlank()) {
            throw new IllegalArgumentException("Nama pasien tidak boleh kosong.");
        }
        if (jenis == null || jenis.isBlank()) {
            throw new IllegalArgumentException("Jenis spesies tidak boleh kosong.");
        }

        this.nama = nama.trim();
        this.jenis = jenis.trim();
        this.gender = (gender == null || gender.isBlank()) ? "-" : gender.trim();
        this.keluhan = (keluhan == null || keluhan.isBlank()) ? "-" : keluhan.trim();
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
        if (berat >= BERAT_MINIMAL && berat <= BERAT_MAKSIMAL) {
            this.berat = berat;
        } else {
            throw new IllegalArgumentException(
                    "Berat pasien harus berada di antara " + BERAT_MINIMAL + " kg hingga " + BERAT_MAKSIMAL + " kg!");
        }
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
        return getInfoTeks()
                + "\nKategori      : " + getKategori()
                + "\nTanggal Masuk : " + tgl
                + "\nStatus        : " + status
                + "\nCatatan Medis : " + getCatatanMedis();
    }

    public void caraPerawatan() {
        System.out.println("Pasien akan mendapatkan pemeriksaan dan perawatan sesuai prosedur klinik hewan.");
    }

    public abstract void biayaPenangananLanjut();
}