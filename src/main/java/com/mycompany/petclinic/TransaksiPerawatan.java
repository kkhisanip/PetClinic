package com.mycompany.petclinic;

import java.io.FileWriter;
import java.io.IOException;

public class TransaksiPerawatan {
    public static void prosesPerawatan(Owner owner, Pasien pasien) {
        System.out.println("\n=================================");
        System.out.println("Pemilik  : " + owner.getNama() + " (" + owner.getIdOwner() + ")");
        System.out.println("Pasien   : " + pasien.getNama() + " (" + pasien.getJenis() + ")");
        System.out.println("Status   : Berhasil dicatat di sistem");

        pasien.caraPerawatan();
        pasien.biayaPenangananLanjut();

        if (pasien instanceof TindakanLanjut) {
            ((TindakanLanjut) pasien).prosesVaksinasi();
            ((TindakanLanjut) pasien).prosesOperasi();
        }
        
        System.out.println("=================================");

        try (FileWriter pipaTulis = new FileWriter("log_transaksi.txt", true)) {
            String log = "Pemilik: " + owner.getNama() + " | Pasien: " + pasien.getNama() + " (" + pasien.getJenis() + ")\n";
            pipaTulis.write(log);
        } catch (IOException e) {
            System.out.println("Peringatan: Gagal menulis log transaksi ke file. " + e.getMessage());
        }
    }
}