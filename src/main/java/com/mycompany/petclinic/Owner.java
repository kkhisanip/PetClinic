package com.mycompany.petclinic;

import java.io.Serializable;

public class Owner implements Serializable {
    private static final long serialVersionUID = 1L;
    private String idOwner;
    private String nama;
    private String email;

    public Owner(String idOwner, String nama) {
        this(idOwner, nama, "-");
    }

    public Owner(String idOwner, String nama, String email) {
        this.idOwner = idOwner;
        this.nama = nama;
        this.email = email;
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