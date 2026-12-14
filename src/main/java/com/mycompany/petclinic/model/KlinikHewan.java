package com.mycompany.petclinic.model;

import java.io.*;
import java.time.LocalDate;
import java.util.*;

/**
 * Mengelola pasien {@link Pasien}, data pemilik {@link Owner}, aturan validasi
 * bisnis, transaksi perawatan, serta penyimpanan data persisten berbasis File I/O.
 *
 * @author Tim PetClinic MyVet
 * @version 2.0
 */
public class KlinikHewan {

    private static final String DEFAULT_FILE_DATABASE = "data_petclinic.dat";
    private static final String DEFAULT_FILE_LOG = TransaksiPerawatan.DEFAULT_FILE_LOG;
    private static final int KAPASITAS_RUANG_UTAMA = 6;
    private static final int PANJANG_MINIMAL_NAMA_KLINIK = 3;

    private String namaKlinik;
    private final String fileDatabase;
    private final String fileLog;
    private RuangPeriksa ruangPeriksaUtama;
    private HashMap<String, Owner> dataOwner;
    private ArrayList<Pasien> daftarPasien;

    /**
     * Membuat objek klinik baru menggunakan berkas penyimpanan bawaan.
     *
     * @param namaKlinik nama identitas klinik hewan
     */
    public KlinikHewan(String namaKlinik) {
        this(namaKlinik, DEFAULT_FILE_DATABASE, DEFAULT_FILE_LOG);
    }

    /**
     * Membuat objek klinik baru dengan jalur berkas database dan log khusus.
     *
     * @param namaKlinik nama identitas klinik hewan
     * @param fileDatabase nama atau jalur berkas serialisasi (.dat)
     * @param fileLog nama atau jalur berkas catatan log (.txt)
     */
    public KlinikHewan(String namaKlinik, String fileDatabase, String fileLog) {
        this.namaKlinik = namaKlinik;
        this.fileDatabase = fileDatabase;
        this.fileLog = fileLog;
        this.ruangPeriksaUtama = new RuangPeriksa("Ruang Periksa Utama", KAPASITAS_RUANG_UTAMA);
        this.daftarPasien = new ArrayList<>();
        this.dataOwner = new HashMap<>();
    }

    /**
     * Mengambil nama identitas klinik saat ini.
     *
     * @return nama klinik hewan
     */
    public String getNamaKlinik() {
        return this.namaKlinik;
    }

    /**
     * Memperbarui nama identitas klinik setelah melewati validasi panjang minimal.
     *
     * @param namaKlinik nama klinik baru
     * @throws IllegalArgumentException jika nama kosong atau kurang dari panjang minimal
     */
    public void setNamaKlinik(String namaKlinik) {
        if (namaKlinik == null || namaKlinik.trim().length() < PANJANG_MINIMAL_NAMA_KLINIK) {
            throw new IllegalArgumentException(
                    "Nama klinik minimal " + PANJANG_MINIMAL_NAMA_KLINIK + " karakter.");
        }
        this.namaKlinik = namaKlinik.trim();
    }

    /**
     * Membuka ruangan pemeriksaan utama pada klinik.
     */
    public void bukaKlinik() {
        System.out.println("\n*** Menginisialisasi sistem " + this.namaKlinik + " ***");
        this.ruangPeriksaUtama.bukaRuangan();
    }

    /**
     * Menambahkan pasien baru ke dalam daftar pasien klinik.
     *
     * @param p objek {@link Pasien} yang akan ditambahkan
     * @throws IllegalArgumentException jika objek pasien bernilai null
     */
    public void tambahPasien(Pasien p) {
        if (p == null) {
            throw new IllegalArgumentException("Objek pasien tidak boleh null.");
        }
        daftarPasien.add(p);
    }

    /**
     * Mendaftarkan pemilik hewan baru ke dalam penyimpanan owner setelah mengecek keunikan ID.
     *
     * @param o objek {@link Owner} baru
     * @throws IllegalArgumentException jika objek null atau ID owner sudah terdaftar
     */
    public void tambahOwner(Owner o) {
        if (o == null) {
            throw new IllegalArgumentException("Objek owner tidak boleh null.");
        }
        String keyId = o.getIdOwner().trim().toLowerCase();
        if (dataOwner.containsKey(keyId)) {
            throw new IllegalArgumentException(
                    "ID " + keyId + " sudah terdaftar (duplikasi ditolak).");
        }
        dataOwner.put(keyId, o);
    }

    /**
     * Memeriksa apakah ID owner tertentu sudah terdaftar di sistem.
     *
     * @param idOwner ID owner yang diperiksa
     * @return {@code true} jika terdaftar, {@code false} jika belum atau null
     */
    public boolean isIdOwnerTerdaftar(String idOwner) {
        if (idOwner == null) {
            return false;
        }
        return dataOwner.containsKey(idOwner.trim().toLowerCase());
    }

    /**
     * Mengambil daftar pasien dalam bentuk list read-only untuk menjaga enkapsulasi.
     *
     * @return daftar pasien yang tidak dapat diubah langsung dari luar
     */
    public List<Pasien> getDaftarPasien() {
        return Collections.unmodifiableList(this.daftarPasien);
    }

    /**
     * Mengambil daftar owner dalam bentuk list read-only untuk menjaga enkapsulasi.
     *
     * @return daftar owner yang tidak dapat diubah langsung dari luar
     */
    public List<Owner> getDaftarOwner() {
        return Collections.unmodifiableList(new ArrayList<>(this.dataOwner.values()));
    }

    /**
     * Mengambil jumlah owner yang terdaftar.
     *
     * @return total owner terdaftar
     */
    public int getJumlahOwner() {
        return dataOwner.size();
    }

    /**
     * Menghapus data pasien berdasarkan indeks pada daftar.
     *
     * @param index indeks pasien yang akan dihapus
     * @throws IndexOutOfBoundsException jika indeks di luar rentang daftar
     */
    public void hapusPasien(int index) {
        if (index < 0 || index >= daftarPasien.size()) {
            throw new IndexOutOfBoundsException("Indeks pasien tidak valid.");
        }
        daftarPasien.remove(index);
        Pasien.totalPasienBerhasilDibuat = daftarPasien.size();
    }

    /**
     * Mencari objek pasien berdasarkan kecocokan nama (case-insensitive).
     *
     * @param nama nama pasien yang dicari
     * @return objek {@link Pasien} yang ditemukan
     * @throws PasienTidakDitemukanException jika nama kosong atau pasien tidak ditemukan
     */
    public Pasien cariPasienObjek(String nama) throws PasienTidakDitemukanException {
        if (nama == null || nama.isBlank()) {
            throw new PasienTidakDitemukanException("Nama pencarian tidak boleh kosong.");
        }
        for (Pasien p : daftarPasien) {
            if (p.getNama().equalsIgnoreCase(nama.trim())) {
                return p;
            }
        }
        throw new PasienTidakDitemukanException(
                "Pasien dengan nama '" + nama + "' tidak terdaftar di sistem.");
    }

    /**
     * Mengambil data owner berdasarkan ID owner.
     *
     * @param idOwner ID owner yang dicari
     * @return objek {@link Owner} atau {@code null} jika tidak ditemukan
     */
    public Owner getOwner(String idOwner) {
        if (idOwner == null) {
            return null;
        }
        return dataOwner.get(idOwner.trim().toLowerCase());
    }

    /**
     * Mengambil objek pasien berdasarkan indeks pada daftar.
     *
     * @param index indeks pasien pada daftar
     * @return objek {@link Pasien} pada indeks tersebut
     * @throws IndexOutOfBoundsException jika indeks di luar rentang daftar
     */
    public Pasien getPasienInt(int index) {
        if (index < 0 || index >= daftarPasien.size()) {
            throw new IndexOutOfBoundsException("Indeks pasien tidak valid.");
        }
        return daftarPasien.get(index);
    }

    /**
     * Mengambil jumlah pasien terdaftar.
     *
     * @return jumlah pasien
     */
    public int getJumlahPasien() {
        return dataOwner.size();
    }

    /**
     * Memvalidasi aturan bisnis perawatan dan mencatat struk serta log transaksi ke berkas teks.
     *
     * @param idOwner ID owner terdaftar
     * @param indexPasien indeks pasien yang dirawat
     * @param tanggalPerawatan tanggal pelaksanaan perawatan
     * @return ringkasan struk perawatan
     * @throws IOException jika gagal menulis ke berkas log transaksi
     * @throws IllegalArgumentException jika input kosong atau owner belum terdaftar
     * @throws IllegalStateException jika pasien belum siap dirawat
     */
    public String prosesPerawatan(String idOwner, int indexPasien, LocalDate tanggalPerawatan) throws IOException {
        if (idOwner == null || idOwner.isBlank() || tanggalPerawatan == null) {
            throw new IllegalArgumentException("ID owner dan tanggal perawatan wajib diisi.");
        }
        Owner pemilik = getOwner(idOwner);
        if (pemilik == null) {
            throw new IllegalArgumentException(
                    "ID Owner \"" + idOwner + "\" belum terdaftar. Daftarkan di tab Manajemen Owner terlebih dahulu.");
        }
        Pasien item = getPasienInt(indexPasien);
        if (!item.isSiapDirawat()) {
            throw new IllegalStateException(
                    "Pasien \"" + item.getNama() + "\" berstatus sedang observasi / tidak tersedia.");
        }
        return TransaksiPerawatan.catatTransaksi(pemilik, item, tanggalPerawatan, fileLog);
    }

    /**
     * Menyimpan koleksi pasien dan data owner ke berkas serialisasi (.dat).
     *
     * @throws IOException jika terjadi kesalahan saat menulis berkas
     */
    public void simpanDataKeFile() throws IOException {
        try (ObjectOutputStream mesinPembeku = new ObjectOutputStream(new FileOutputStream(fileDatabase))) {
            mesinPembeku.writeObject(this.daftarPasien);
            mesinPembeku.writeObject(this.dataOwner);
        }
    }

    /**
     * Memuat kembali koleksi pasien dan data owner dari berkas serialisasi (.dat).
     *
     * @throws IOException jika terjadi kesalahan saat membaca berkas
     * @throws ClassNotFoundException jika definisi kelas objek tidak ditemukan saat deserialisasi
     */
    @SuppressWarnings("unchecked")
    public void muatDataDariFile() throws IOException, ClassNotFoundException {
        File cekFile = new File(fileDatabase);
        if (!cekFile.exists()) {
            return;
        }
        try (ObjectInputStream mesinPembangkit = new ObjectInputStream(new FileInputStream(cekFile))) {
            this.daftarPasien = (ArrayList<Pasien>) mesinPembangkit.readObject();
            this.dataOwner = (HashMap<String, Owner>) mesinPembangkit.readObject();
            Pasien.totalPasienBerhasilDibuat = this.daftarPasien.size();
        }
    }

    /**
     * Membaca seluruh isi berkas log transaksi perawatan sebagai teks.
     *
     * @return isi log transaksi atau pesan informasi bila berkas belum ada
     */
    public String bacaLogPerawatanTeks() {
        File fileLogBerkas = new File(fileLog);
        if (!fileLogBerkas.exists()) {
            return "Belum ada catatan transaksi pada " + fileLog + ".";
        }
        StringBuilder sb = new StringBuilder();
        try (Scanner mesinBaca = new Scanner(fileLogBerkas)) {
            while (mesinBaca.hasNextLine()) {
                sb.append(mesinBaca.nextLine()).append("\n");
            }
        } catch (FileNotFoundException e) {
            return "Gagal membaca file log: " + e.getMessage();
        }
        return sb.toString();
    }
}