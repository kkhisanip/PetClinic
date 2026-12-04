package com.mycompany.petclinic;

import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class KlinikHewan {
    private String namaKlinik;
    private RuangPeriksa ruangPeriksaUtama;
    private ArrayList<Pasien> daftarPasien;
    private HashMap<String, Owner> dataOwner;

    public KlinikHewan(String namaKlinik) {
        this.namaKlinik = namaKlinik;
        this.ruangPeriksaUtama = new RuangPeriksa("Ruang Periksa Utama", 6);
        this.daftarPasien = new ArrayList<>();
        this.dataOwner = new HashMap<>();
    }

    public String getNamaKlinik() {
        return this.namaKlinik;
    }

    public void setNamaKlinik(String namaKlinik) {
        this.namaKlinik = namaKlinik;
    }

    public void bukaKlinik() {
        System.out.println("\n*** Menginisialisasi sistem " + this.namaKlinik + " ***");
        this.ruangPeriksaUtama.bukaRuangan();
    }

    public void tambahPasien(Pasien p) {
        daftarPasien.add(p);
    }

    public void tambahOwner(Owner o) {
        dataOwner.put(o.getIdOwner(), o);
    }

    public boolean isIdOwnerTerdaftar(String idOwner) {
        return dataOwner.containsKey(idOwner);
    }

    public ArrayList<Pasien> getDaftarPasien() {
        return this.daftarPasien;
    }

    public ArrayList<Owner> getDaftarOwner() {
        return new ArrayList<>(this.dataOwner.values());
    }

    public int getJumlahOwner() {
        return dataOwner.size();
    }

    public void hapusPasien(int index) {
        if (index < 0 || index >= daftarPasien.size()) {
            throw new IndexOutOfBoundsException("Indeks pasien tidak valid.");
        }
        daftarPasien.remove(index);
        Pasien.totalPasienBerhasilDibuat = daftarPasien.size();
    }

    public void lihatSemuaPasien() {
        if (daftarPasien.isEmpty()) {
            System.out.println("Belum ada pasien yang tersimpan");
        } else {
            for (int i = 0; i < daftarPasien.size(); i++) {
                System.out.print((i + 1) + ". ");
                daftarPasien.get(i).tampilkanInfo();
                System.out.println();
                daftarPasien.get(i).caraPerawatan();
                daftarPasien.get(i).biayaPenangananLanjut();
                System.out.println();
            }
        }
    }

    public void cariPasien(String nama) throws PasienTidakDitemukanException {
        System.out.println("Mencari pasien dengan Nama: " + nama);
        boolean ditemukan = false;
        for (int i = 0; i < daftarPasien.size(); i++) {
            if (daftarPasien.get(i).getNama().equalsIgnoreCase(nama)) {
                System.out.print("- Ditemukan: ");
                daftarPasien.get(i).tampilkanInfo();
                System.out.println();
                ditemukan = true;
            }
        }
        if (!ditemukan) {
            throw new PasienTidakDitemukanException("Gagal: Pasien dengan nama '" 
                    + nama + "' tidak ditemukan di sistem");
        }
    }

    public Pasien cariPasienObjek(String nama) throws PasienTidakDitemukanException {
        for (Pasien p : daftarPasien) {
            if (p.getNama().equalsIgnoreCase(nama.trim())) {
                return p;
            }
        }
        throw new PasienTidakDitemukanException(
                "Pasien dengan nama '" + nama + "' tidak terdaftar di sistem.");
    }
    
    public void lihatSemuaOwner() {
        System.out.println("Total Owner Terdaftar: " + dataOwner.size());
        for (Owner o : dataOwner.values()) {
            System.out.println("- ID: " + o.getIdOwner() + " | Nama: " + o.getNama());
        }
    }

    public void cariOwner(String idOwner) {
        if (dataOwner.containsKey(idOwner)) {
            System.out.println("Ditemukan! Nama Owner: " + dataOwner.get(idOwner).getNama());
        } else {
            System.out.println("Owner dengan ID tersebut tidak terdaftar");
        }
    }

    public Owner getOwner(String idOwner) {
        return dataOwner.get(idOwner);
    }

    public Pasien getPasienInt(int index) {
        return daftarPasien.get(index);
    }

    public int getJumlahPasien() {
        return daftarPasien.size();
    }

    public void simpanDataKeFile() {
        try {
            FileOutputStream fileKeluar = new FileOutputStream("data_petclinic.dat");
            ObjectOutputStream mesinPembeku = new ObjectOutputStream(fileKeluar);
            mesinPembeku.writeObject(this.daftarPasien);
            mesinPembeku.writeObject(this.dataOwner);
            mesinPembeku.close();
            System.out.println("-> [SYSTEM LOG] Seluruh data berhasil disimpan (Serialization) ke dalam Harddisk.");
        } catch (Exception e) {
            System.out.println("-> [SYSTEM ERROR] Gagal menyimpan data: " + e.getMessage());
        }
    }

    public void muatDataDariFile() {
        try {
            File cekFile = new File("data_petclinic.dat");
            if (!cekFile.exists()) return;
            FileInputStream fileMasuk = new FileInputStream(cekFile);
            ObjectInputStream mesinPembangkit = new ObjectInputStream(fileMasuk);
            this.daftarPasien = (ArrayList<Pasien>) mesinPembangkit.readObject();
            this.dataOwner = (HashMap<String, Owner>) mesinPembangkit.readObject();
            mesinPembangkit.close();
            System.out.println("-> [SYSTEM LOG] Data sistem berhasil dimuat ulang dari penyimpanan.");
        } catch (Exception e) {
            System.out.println("-> [SYSTEM ERROR] Gagal memuat data: " + e.getMessage());
        }
    }

    public void bacaLogTransaksi() {
        System.out.println("\n-- Riwayat Log Transaksi Perawatan --");
        try {
            File fileLog = new File("log_transaksi.txt");
            if (!fileLog.exists()) {
                System.out.println("Belum ada log transaksi klinik.");
                return;
            }
            Scanner mesinBaca = new Scanner(fileLog);
            while (mesinBaca.hasNextLine()) {
                System.out.println(mesinBaca.nextLine());
            }
            mesinBaca.close();
        } catch (FileNotFoundException e) {
            System.out.println("Gagal membuka file log.");
        }
    }

    public String bacaLogPerawatanTeks() {
        File fileLog = new File("log_transaksi.txt");
        if (!fileLog.exists()) {
            return "Belum ada catatan transaksi pada log_transaksi.txt.";
        }
        StringBuilder sb = new StringBuilder();
        try (Scanner mesinBaca = new Scanner(fileLog)) {
            while (mesinBaca.hasNextLine()) {
                sb.append(mesinBaca.nextLine()).append("\n");
            }
        } catch (FileNotFoundException e) {
            return "Gagal membaca file log: " + e.getMessage();
        }
        return sb.toString();
    }
}