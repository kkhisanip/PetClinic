package com.mycompany.petclinic.test;

import com.mycompany.petclinic.model.*;
import java.io.File;
import java.time.LocalDate;
import java.util.List;

public class ModelTest {

    public static void main(String[] args) {
        System.out.println("=== MENJALANKAN UNIT & INTEGRATION TEST PETCLINIC ===");

        // TC-01 (Positive): Pembuatan objek Mamalia valid
        try {
            Mamalia pasien = new Mamalia("M", "Kucing Persia", "Betina", "Flu ringan", 14, 3.8, "bulu halus");
            assert "M".equals(pasien.getNama()) : "Nama pasien tidak sesuai";
            assert 3.8 == pasien.getBerat() : "Berat pasien tidak sesuai";
            System.out.println("[PASS] TC-01: Pembuatan objek Mamalia valid.");
        } catch (Throwable e) {
            System.out.println("[FAIL] TC-01: " + e.getMessage());
        }

        // TC-02 (Negative): Menolak berat di luar rentang 0.1 - 150.0 kg
        try {
            new Mamalia("Pasien Berat", "Kuda", "Jantan", "Luka", 24, 150.5, "bulu kasar");
            System.out.println("[FAIL] TC-02: Seharusnya melempar IllegalArgumentException.");
        } catch (IllegalArgumentException e) {
            System.out.println("[PASS] TC-02: Validasi batas berat pasien berhasil menolak input tidak valid.");
        }

        // TC-03 (Negative): Menolak tipe bulu kosong tanpa pesan salah konteks
        try {
            new Mamalia("Milo", "Kucing Domestik", "Jantan", "Batuk", 12, 4.0, "   ");
            System.out.println("[FAIL] TC-03: Seharusnya menolak tipe bulu kosong.");
        } catch (IllegalArgumentException e) {
            assert !e.getMessage().toLowerCase().contains("air") : "Pesan error masih salah konteks!";
            System.out.println("[PASS] TC-03: Validasi tipe bulu Mamalia tepat -> " + e.getMessage());
        }

        // TC-04 (Negative & Encapsulation): Daftar pasien read-only
        try {
            KlinikHewan model = new KlinikHewan("Uji Enkapsulasi", "test_db.dat", "test_log.txt");
            model.tambahPasien(new Pisces("Nemo", "Ikan Koi", "Betina", "Berenang miring", 10, 0.8, "air laut"));
            List<Pasien> readOnly = model.getDaftarPasien();
            readOnly.clear();
            System.out.println("[FAIL] TC-04: Seharusnya melempar UnsupportedOperationException.");
        } catch (UnsupportedOperationException e) {
            System.out.println("[PASS] TC-04: Enkapsulasi unmodifiableList berhasil ditegakkan.");
        } catch (Throwable e) {
            System.out.println("[FAIL] TC-04: " + e.getMessage());
        }

        // TC-05 (Negative): Penolakan duplikasi ID Owner di Model
        try {
            KlinikHewan model = new KlinikHewan("Uji Owner", "test_db.dat", "test_log.txt");
            model.tambahOwner(new Owner("ow-1", "lee wonhee", "wonhyungi@gmail.com"));
            model.tambahOwner(new Owner("ow-1", "jennifer huh", "jennifer@gmail.com"));
            System.out.println("[FAIL] TC-05: Seharusnya menolak duplikasi ID Owner.");
        } catch (IllegalArgumentException e) {
            System.out.println("[PASS] TC-05: Duplikasi ID Owner ditolak di Model.");
        }

        // TC-06 (Integration): Persistensi File I/O (.dat dan .txt)
        String fileDbUji = "test_petclinic.dat";
        String fileLogUji = "test_log.txt";
        try {
            KlinikHewan modelSimpan = new KlinikHewan("Uji I/O", fileDbUji, fileLogUji);
            modelSimpan.tambahPasien(new Unggas("Kiko", "Burung Parkit", "Jantan", "Sayap lemas", 9, 0.2, "tidak bisa terbang"));
            modelSimpan.tambahOwner(new Owner("ow-2", "megan skiendiel", "mgnl@gmail.com"));
            modelSimpan.prosesPerawatan("ow-2", 0, LocalDate.now());
            modelSimpan.simpanDataKeFile();

            KlinikHewan modelMuat = new KlinikHewan("Uji I/O", fileDbUji, fileLogUji);
            modelMuat.muatDataDariFile();

            Pasien ditemukan = modelMuat.cariPasienObjek("Kiko");
            assert ditemukan != null : "Pasien gagal dimuat";
            assert modelMuat.getJumlahOwner() == 1 : "Owner gagal dimuat";
            assert modelMuat.bacaLogPerawatanTeks().contains("ow-2") : "Log transaksi tidak tercatat";
            System.out.println("[PASS] TC-06: Integrasi File I/O (.dat & .txt) berhasil.");
        } catch (Throwable e) {
            System.out.println("[FAIL] TC-06: " + e.getMessage());
        } finally {
            new File(fileDbUji).delete();
            new File(fileLogUji).delete();
        }
    }
}
