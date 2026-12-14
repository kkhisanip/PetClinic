package com.mycompany.petclinic.model;

import java.io.Serializable;

public class RuangPeriksa implements Serializable {
    private static final long serialVersionUID = 1L;
    private String namaRuangan;
    private int kapasitasMejaPeriksa;

    public RuangPeriksa(String namaRuangan, int kapasitasMejaPeriksa) {
        this.namaRuangan = namaRuangan;
        this.kapasitasMejaPeriksa = kapasitasMejaPeriksa;
    }

    public void bukaRuangan() {
        System.out.println("-> " + this.namaRuangan + " dibuka. Kapasitas: "
                + this.kapasitasMejaPeriksa + " meja pemeriksaan.");
    }
}