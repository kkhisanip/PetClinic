package com.mycompany.petclinic.model;

public class Unggas extends Pasien implements TindakanLanjut {
    private static final long serialVersionUID = 1L;
    private String tipeTerbang;

    public Unggas(String nama, String jenis, String gender, String keluhan, int umur, double berat, String tipeTerbang) {
        super(nama, jenis, gender, keluhan, umur, berat);
        if (tipeTerbang == null || tipeTerbang.isBlank()) {
            throw new IllegalArgumentException("Tipe terbang unggas tidak boleh kosong.");
        }
        this.tipeTerbang = tipeTerbang.trim();
    }

    public String getTipeTerbang() { return this.tipeTerbang; }
    public void setTipeTerbang(String tipeTerbang) { this.tipeTerbang = tipeTerbang; }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.printf(" | Tipe Terbang: %-15s", this.tipeTerbang);
    }

    @Override
    public void caraPerawatan() {
        System.out.println("Hewan unggas -> Penanganan pada pasien disesuaikan dengan keluhan yang diajukan dan diagnosis dokter");
    }

    @Override
    public void biayaPenangananLanjut() {
        System.out.println("Biaya -> Tindakan vaksin: Rp 60.000 || Tindakan operasi: Rp 100.000 - Rp 250.000");
    }

    @Override
    public void prosesVaksinasi() {
        System.out.println("VAKSIN -> vaksin newcastle disease untuk hewan unggas");
    }

    @Override
    public void prosesOperasi() {
        System.out.println("OPERASI -> operasi pada hewan unggas dilakukan berdasarkan diagnosis");
    }

    @Override
    public String getInfoTeks() {
        return super.getInfoTeks() + " | Tipe Terbang: " + this.tipeTerbang;
    }
}