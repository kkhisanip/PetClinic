package com.mycompany.petclinic;

import java.io.Serializable;

public class Owner implements Serializable {
    private static final long serialVersionUID = 1L;
    private String idOwner;
    private String nama;

    public Owner(String idOwner, String nama) {
        this.idOwner = idOwner;
        this.nama = nama;
    }

    public String getIdOwner() {
        return this.idOwner;
    }

    public String getNama() {
        return this.nama;
    }
}