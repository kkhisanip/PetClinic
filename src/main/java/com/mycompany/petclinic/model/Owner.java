package com.mycompany.petclinic.model;

import java.io.Serializable;

public class Owner implements Serializable {
    private static final long serialVersionUID = 1L;
    public static final String POLA_ID = "^ow-\\d+$";
    public static final String POLA_EMAIL = "^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$";
    private static final int PANJANG_MINIMAL_NAMA = 2;

    private String idOwner;
    private String nama;
    private String email;

    public Owner(String idOwner, String nama) {
        validasiIdDanNama(idOwner, nama);
        this.idOwner = idOwner.trim().toLowerCase();
        this.nama = nama.trim();
        this.email = "-";
    }

    public Owner(String idOwner, String nama, String email) {
        validasiIdDanNama(idOwner, nama);
        if (email == null || !email.trim().matches(POLA_EMAIL)) {
            throw new IllegalArgumentException("Format email tidak valid (cth: nama@gmail.com).");
        }
        this.idOwner = idOwner.trim().toLowerCase();
        this.nama = nama.trim();
        this.email = email.trim();
    }

    private void validasiIdDanNama(String idOwner, String nama) {
        if (idOwner == null || !idOwner.trim().toLowerCase().matches(POLA_ID)) {
            throw new IllegalArgumentException("Format ID harus 'ow-' diikuti angka (cth: ow-5).");
        }
        if (nama == null || nama.trim().length() < PANJANG_MINIMAL_NAMA) {
            throw new IllegalArgumentException("Nama lengkap minimal " + PANJANG_MINIMAL_NAMA + " karakter.");
        }
    }

    public String getIdOwner() {
        return this.idOwner;
    }

    public String getNama() {
        return this.nama;
    }

    public String getEmail() {
        return (email == null || email.isBlank()) ? "-" : email;
    }
}