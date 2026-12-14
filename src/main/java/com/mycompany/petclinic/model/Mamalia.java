package com.mycompany.petclinic.model;

public class Mamalia extends Pasien implements TindakanLanjut {
    private static final long serialVersionUID = 1L;
    private String tipeBulu;

    public Mamalia(String nama, String jenis, String gender, String keluhan, int umur, double berat, String tipeBulu) {
        super(nama, jenis, gender, keluhan, umur, berat);
        if (tipeBulu == null || tipeBulu.isBlank()) {
            throw new IllegalArgumentException("Tipe bulu mamalia tidak boleh kosong.");
        }
        this.tipeBulu = tipeBulu.trim();
    }

    public String getTipeBulu() { return this.tipeBulu; }
    public void setTipeBulu(String tipeBulu) { this.tipeBulu = tipeBulu; }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.printf(" | Tipe Bulu: %-15s", this.tipeBulu);
    }

    @Override
    public void caraPerawatan() {
        System.out.println("Hewan mamalia -> Penanganan pada pasien disesuaikan dengan keluhan yang diajukan dan diagnosis dokter");
    }

    @Override
    public void biayaPenangananLanjut() {
        System.out.println("Biaya -> Tindakan vaksin: Rp 75.000 || Tindakan operasi: Rp 150.000 - Rp 300.000");
    }

    @Override
    public void prosesVaksinasi() {
        System.out.println("VAKSIN -> vaksin rabies untuk hewan mamalia");
    }

    @Override
    public void prosesOperasi() {
        System.out.println("OPERASI -> operasi pada hewan mamalia dilakukan berdasarkan diagnosis");
    }

    @Override
    public String getInfoTeks() {
        return super.getInfoTeks() + " | Tipe Bulu: " + this.tipeBulu;
    }
}