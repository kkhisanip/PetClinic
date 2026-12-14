package com.mycompany.petclinic.model;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;

public class TransaksiPerawatan {
    public static final String DEFAULT_FILE_LOG = "log_transaksi.txt";

    public static void prosesPerawatan(Owner owner, Pasien pasien) throws IOException {
        catatTransaksi(owner, pasien, LocalDate.now(), DEFAULT_FILE_LOG);
    }

    public static String prosesPerawatanGUI(Owner owner, Pasien pasien, LocalDate tanggalPerawatan) throws IOException {
        return catatTransaksi(owner, pasien, tanggalPerawatan, DEFAULT_FILE_LOG);
    }

    public static String catatTransaksi(Owner owner, Pasien pasien, LocalDate tanggalPerawatan, String pathLog) throws IOException {
        StringBuilder struk = new StringBuilder();
        struk.append("Pemilik : ").append(owner.getNama()).append(" (").append(owner.getIdOwner()).append(")\n");
        struk.append("Pasien  : ").append(pasien.getNama()).append(" (").append(pasien.getJenis()).append(")\n");
        struk.append("Tanggal : ").append(tanggalPerawatan).append("\n");
        struk.append("Status  : Berhasil dicatat di sistem.\n");

        pasien.caraPerawatan();
        pasien.biayaPenangananLanjut();

        if (pasien instanceof TindakanLanjut) {
            ((TindakanLanjut) pasien).prosesVaksinasi();
            ((TindakanLanjut) pasien).prosesOperasi();
            struk.append("Catatan : Pasien mendapat tindakan medis lanjutan (Vaksinasi/Operasi).");
        } else {
            struk.append("Catatan : Pasien mendapat pemeriksaan dan perawatan standar klinik.");
        }

        try (FileWriter pipaTulis = new FileWriter(pathLog, true)) {
            String log = "[" + tanggalPerawatan + "] Pemilik: " + owner.getNama()
                    + " (" + owner.getIdOwner() + ") | Pasien: " + pasien.getNama()
                    + " (" + pasien.getJenis() + ")\n";
            pipaTulis.write(log);
        }

        return struk.toString();
    }
}