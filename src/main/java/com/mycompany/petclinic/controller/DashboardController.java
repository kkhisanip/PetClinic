package com.mycompany.petclinic.controller;

import com.mycompany.petclinic.model.*;
import com.mycompany.petclinic.view.DialogHelper;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;

/**
 * Mengoordinasikan interaksi pengguna pada {@code DashboardView.fxml} dengan
 * model {@link KlinikHewan} serta menyinkronkan tampilan daftar, form, dan log.
 *
 * @author Tim PetClinic MyVet
 * @version 2.0
 */
public class DashboardController {

    private static final String STYLE_ERROR_BORDER = "-fx-border-color: #dc2626;";
    private static final int PANJANG_MINIMAL_NAMA_PASIEN = 1;
    private static final int PANJANG_MINIMAL_NAMA_OWNER = 2;
    private static final List<String> DAFTAR_GENDER = List.of("Jantan", "Betina");
    private static final List<String> PILIHAN_TINDAKAN = List.of("Vaksinasi", "Operasi");

    private KlinikHewan klinikMyVet;
    private Runnable onLogoutCallback;
    private final List<Integer> indeksTampil = new ArrayList<>();

    @FXML private Label lblJudulKlinik;
    @FXML private Label lblPetugasAktif;
    @FXML private Label lblStatusBar;
    @FXML private Label lblStatistik;

    @FXML private ToggleGroup tgJenisPasien;
    @FXML private RadioButton rbMamalia;
    @FXML private RadioButton rbReptil;
    @FXML private RadioButton rbUnggas;
    @FXML private RadioButton rbPisces;

    @FXML private TextField tfNamaPasien;
    @FXML private Label lblErrorNamaPasien;
    @FXML private TextField tfJenis;
    @FXML private Label lblErrorJenis;
    @FXML private ComboBox<String> cbGender;
    @FXML private Label lblErrorGender;
    @FXML private TextField tfKeluhan;
    @FXML private Label lblErrorKeluhan;
    @FXML private TextField tfUmur;
    @FXML private Label lblErrorUmur;
    @FXML private TextField tfBerat;
    @FXML private Label lblErrorBerat;
    @FXML private DatePicker dpTanggalMasuk;
    @FXML private Label lblErrorTanggal;
    @FXML private Label lblKhusus;
    @FXML private TextField tfKhusus;
    @FXML private Label lblErrorKhusus;
    @FXML private TextArea taCatatanMedis;
    @FXML private CheckBox chkSiapDirawat;

    @FXML private TextField tfCariPasien;
    @FXML private ListView<String> lvPasien;

    @FXML private TextField tfIdOwner;
    @FXML private Label lblErrorIdOwner;
    @FXML private TextField tfNamaOwner;
    @FXML private Label lblErrorNamaOwner;
    @FXML private TextField tfEmailOwner;
    @FXML private Label lblErrorEmailOwner;
    @FXML private CheckBox chkSetujuAturan;
    @FXML private Label lblErrorSetuju;
    @FXML private ListView<String> lvOwner;

    @FXML private TextField tfIdOwnerTransaksi;
    @FXML private ComboBox<String> cbPilihPasien;
    @FXML private DatePicker dpTanggalPerawatan;
    @FXML private TextArea taLogTransaksi;

    /**
     * Menginisialisasi nilai awal ComboBox gender dan tanggal default pada form.
     */
    @FXML
    public void initialize() {
        cbGender.getItems().addAll(DAFTAR_GENDER);
        dpTanggalMasuk.setValue(LocalDate.now());
        dpTanggalPerawatan.setValue(LocalDate.now());
        handlePilihJenis(null);
    }

    /**
     * Menyuntikkan objek model {@link KlinikHewan}, nama petugas aktif, dan aksi logout.
     *
     * @param klinik instance model {@link KlinikHewan} yang dibagikan aplikasi
     * @param namaPetugas nama petugas yang sedang login
     * @param onLogout callback untuk kembali ke layar login
     */
    public void initData(KlinikHewan klinik, String namaPetugas, Runnable onLogout) {
        this.klinikMyVet = klinik;
        this.onLogoutCallback = onLogout;
        lblJudulKlinik.setText(klinikMyVet.getNamaKlinik().toUpperCase());
        lblPetugasAktif.setText("Petugas: " + namaPetugas);
        refreshSemuaTampilan();
    }

    @FXML
    private void handlePilihJenis(ActionEvent event) {
        if (rbMamalia.isSelected()) {
            lblKhusus.setText("Tipe Bulu:");
            tfKhusus.setPromptText("bulu halus / bulu kasar / bulu berduri");
        } else if (rbReptil.isSelected()) {
            lblKhusus.setText("Tipe Habitat:");
            tfKhusus.setPromptText("terestrial / akuatik / arboreal");
        } else if (rbUnggas.isSelected()) {
            lblKhusus.setText("Tipe Terbang:");
            tfKhusus.setPromptText("terbang jauh / terbang pendek / tidak bisa terbang");
        } else {
            lblKhusus.setText("Tipe Air:");
            tfKhusus.setPromptText("air laut / air tawar / air payau");
        }
        lblErrorKhusus.setText("");
        tfKhusus.setStyle("");
    }

    @FXML
    private void handleAksiPasien(ActionEvent event) {
        Button sumber = (Button) event.getSource();
        if ("btnTambahPasien".equals(sumber.getId())) {
            prosesTambahPasien();
        } else if ("btnResetPasien".equals(sumber.getId())) {
            resetFormPasien();
            lblStatusBar.setText("Form pendaftaran pasien dibersihkan.");
        }
    }

    @FXML
    private void handleKeyFormPasien(KeyEvent event) {
        if (event.getCode() == KeyCode.ENTER) {
            prosesTambahPasien();
        }
    }

    private void prosesTambahPasien() {
        if (!validasiInputPasien()) {
            return;
        }
        try {
            Pasien pasienBaru = buatPasienDariForm();
            String namaTersimpan = pasienBaru.getNama();
            klinikMyVet.tambahPasien(pasienBaru);
            resetFormPasien();
            refreshSemuaTampilan();
            lblStatusBar.setText("Pasien \"" + namaTersimpan + "\" berhasil ditambahkan.");
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Berhasil",
                    "Pasien berhasil ditambahkan ke " + klinikMyVet.getNamaKlinik() + ".");
        } catch (NumberFormatException e) {
            setErrorField(tfBerat, lblErrorBerat, "Pastikan umur berupa angka bulat dan berat berupa angka desimal.");
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Kesalahan Tipe Data",
                    "NumberFormatException Terdeteksi",
                    "Kolom Umur harus berupa angka bulat dan Berat harus berupa angka (contoh: 4.5).");
        } catch (IllegalArgumentException e) {
            setErrorField(tfBerat, lblErrorBerat, e.getMessage());
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Aturan Bisnis Dilanggar",
                    "Data Pasien Tidak Memenuhi Ketentuan", e.getMessage());
        }
    }

    private boolean validasiInputPasien() {
        bersihkanErrorPasien();
        boolean isValid = true;

        String nama = tfNamaPasien.getText().trim();
        if (nama.isEmpty() || nama.length() < PANJANG_MINIMAL_NAMA_PASIEN) {
            setErrorField(tfNamaPasien, lblErrorNamaPasien,
                    "Nama pasien minimal " + PANJANG_MINIMAL_NAMA_PASIEN + " karakter.");
            isValid = false;
        }

        if (tfJenis.getText().trim().isEmpty()) {
            setErrorField(tfJenis, lblErrorJenis, "Jenis spesies wajib diisi.");
            isValid = false;
        }

        if (cbGender.getValue() == null) {
            cbGender.setStyle(STYLE_ERROR_BORDER);
            lblErrorGender.setText("Silakan pilih gender pasien.");
            isValid = false;
        }

        if (tfKeluhan.getText().trim().isEmpty()) {
            setErrorField(tfKeluhan, lblErrorKeluhan, "Keluhan utama wajib diisi.");
            isValid = false;
        }

        if (tfUmur.getText().trim().isEmpty()) {
            setErrorField(tfUmur, lblErrorUmur, "Umur pasien wajib diisi.");
            isValid = false;
        }

        if (tfBerat.getText().trim().isEmpty()) {
            setErrorField(tfBerat, lblErrorBerat, "Berat pasien wajib diisi.");
            isValid = false;
        }

        LocalDate tanggalMasuk = dpTanggalMasuk.getValue();
        if (tanggalMasuk == null) {
            dpTanggalMasuk.setStyle(STYLE_ERROR_BORDER);
            lblErrorTanggal.setText("Tanggal masuk wajib dipilih.");
            isValid = false;
        } else if (tanggalMasuk.isAfter(LocalDate.now())) {
            dpTanggalMasuk.setStyle(STYLE_ERROR_BORDER);
            lblErrorTanggal.setText("Tanggal masuk tidak boleh melebihi hari ini.");
            isValid = false;
        }

        if (tfKhusus.getText().trim().isEmpty()) {
            setErrorField(tfKhusus, lblErrorKhusus, "Atribut khusus wajib diisi.");
            isValid = false;
        }

        if (!isValid) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Validasi Gagal",
                    "Data Pasien Belum Lengkap",
                    "Periksa kembali kolom yang ditandai warna merah sebelum menyimpan.");
        }
        return isValid;
    }

    private Pasien buatPasienDariForm() {
        String nama = tfNamaPasien.getText().trim();
        String jenis = tfJenis.getText().trim();
        String gender = cbGender.getValue();
        String keluhan = tfKeluhan.getText().trim();
        int umur = Integer.parseInt(tfUmur.getText().trim());
        double berat = Double.parseDouble(tfBerat.getText().trim().replace(',', '.'));
        String khusus = tfKhusus.getText().trim();

        Pasien pasienBaru;
        if (rbMamalia.isSelected()) {
            pasienBaru = new Mamalia(nama, jenis, gender, keluhan, umur, berat, khusus);
            pasienBaru.setKategori("Mamalia");
        } else if (rbReptil.isSelected()) {
            pasienBaru = new Reptil(nama, jenis, gender, keluhan, umur, berat, khusus);
            pasienBaru.setKategori("Reptil");
        } else if (rbUnggas.isSelected()) {
            pasienBaru = new Unggas(nama, jenis, gender, keluhan, umur, berat, khusus);
            pasienBaru.setKategori("Unggas");
        } else {
            pasienBaru = new Pisces(nama, jenis, gender, keluhan, umur, berat, khusus);
            pasienBaru.setKategori("Pisces");
        }

        pasienBaru.setTanggalMasuk(dpTanggalMasuk.getValue());
        pasienBaru.setCatatanMedis(taCatatanMedis.getText().trim());
        pasienBaru.setSiapDirawat(chkSiapDirawat.isSelected());
        return pasienBaru;
    }

    @FXML
    private void handleLiveSearch(KeyEvent event) {
        muatListPasien(tfCariPasien.getText());
        lblStatusBar.setText("Filter aktif: \"" + tfCariPasien.getText() + "\"");
    }

    @FXML
    private void handleKlikDaftarPasien(MouseEvent event) {
        int idxList = lvPasien.getSelectionModel().getSelectedIndex();
        if (idxList < 0 || idxList >= indeksTampil.size()) {
            return;
        }
        Pasien terpilih = klinikMyVet.getPasienInt(indeksTampil.get(idxList));
        if (event.getButton() == MouseButton.PRIMARY && event.getClickCount() == 2) {
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Detail Pasien",
                    terpilih.getNama(), terpilih.getDetailLengkap());
        } else if (event.getButton() == MouseButton.SECONDARY) {
            lblStatusBar.setText(String.format(
                    "Klik kanan pada '%s' di koordinat (%.0f, %.0f) | Gunakan tombol di bawah untuk Tindakan/Hapus.",
                    terpilih.getNama(), event.getX(), event.getY()));
        }
    }

    @FXML
    private void handleCariExact(ActionEvent event) {
        Optional<String> hasil = DialogHelper.tampilkanInputTeks(
                "Cari Pasien (Exact)", "Pencarian Nama Tepat",
                "Masukkan nama lengkap pasien:", "");
        hasil.ifPresent(namaCari -> {
            if (namaCari.trim().isEmpty()) {
                DialogHelper.tampilkanAlert(AlertType.WARNING, "Input Kosong",
                        "Nama pencarian tidak boleh kosong.");
                return;
            }
            try {
                Pasien ditemukan = klinikMyVet.cariPasienObjek(namaCari);
                DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Pasien Ditemukan",
                        ditemukan.getNama(), ditemukan.getDetailLengkap());
            } catch (PasienTidakDitemukanException e) {
                DialogHelper.tampilkanAlert(AlertType.WARNING, "Tidak Ditemukan",
                        "Custom Exception Tertangkap", e.getMessage());
            }
        });
    }

    @FXML
    private void handleTindakanLanjut(ActionEvent event) {
        int idxList = lvPasien.getSelectionModel().getSelectedIndex();
        if (idxList < 0 || idxList >= indeksTampil.size()) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Belum Ada Pilihan",
                    "Pilih terlebih dahulu satu pasien pada daftar sebelum memproses tindakan.");
            return;
        }
        int idxAsli = indeksTampil.get(idxList);
        Pasien terpilih = klinikMyVet.getPasienInt(idxAsli);
        if (!(terpilih instanceof TindakanLanjut)) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Tidak Didukung",
                    "Pasien \"" + terpilih.getNama() + "\" tidak mendukung tindakan lanjutan.");
            return;
        }
        TindakanLanjut tindakan = (TindakanLanjut) terpilih;
        Optional<String> pilihan = DialogHelper.tampilkanPilihan(
                "Proses Tindakan Lanjut", "Tindakan untuk: " + terpilih.getNama(),
                "Pilih tindakan medis:", PILIHAN_TINDAKAN.get(0), PILIHAN_TINDAKAN);
        pilihan.ifPresent(aksi -> {
            if ("Vaksinasi".equals(aksi)) {
                tindakan.prosesVaksinasi();
            } else {
                tindakan.prosesOperasi();
            }
            lblStatusBar.setText("Tindakan " + aksi + " diproses untuk " + terpilih.getNama() + ".");
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Tindakan Diproses",
                    "Tindakan " + aksi + " telah dijalankan untuk pasien \"" + terpilih.getNama() + "\".");
        });
    }

    @FXML
    private void handleHapusPasien(ActionEvent event) {
        int idxList = lvPasien.getSelectionModel().getSelectedIndex();
        if (idxList < 0 || idxList >= indeksTampil.size()) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Belum Dipilih",
                    "Pilih pasien yang ingin dihapus dari daftar terlebih dahulu.");
            return;
        }
        int idxAsli = indeksTampil.get(idxList);
        Pasien target = klinikMyVet.getPasienInt(idxAsli);
        boolean setuju = DialogHelper.tampilkanKonfirmasi(
                "Konfirmasi Penghapusan",
                "Hapus Pasien: " + target.getNama(),
                "Apakah Anda yakin ingin menghapus data pasien ini secara permanen?");
        if (setuju) {
            klinikMyVet.hapusPasien(idxAsli);
            refreshSemuaTampilan();
            lblStatusBar.setText("Pasien \"" + target.getNama() + "\" telah dihapus.");
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Terhapus",
                    "Data pasien berhasil dihapus.");
        }
    }

    @FXML
    private void handleAksiOwner(ActionEvent event) {
        Button sumber = (Button) event.getSource();
        if ("btnResetOwner".equals(sumber.getId())) {
            resetFormOwner();
            return;
        }
        prosesDaftarOwner();
    }

    private void prosesDaftarOwner() {
        if (!validasiFormOwner()) {
            return;
        }
        String idOwner = tfIdOwner.getText().trim();
        String nama = tfNamaOwner.getText().trim();
        String email = tfEmailOwner.getText().trim();

        try {
            klinikMyVet.tambahOwner(new Owner(idOwner, nama, email));
            resetFormOwner();
            refreshSemuaTampilan();
            lblStatusBar.setText("Owner baru terdaftar: " + nama + " (" + idOwner.toLowerCase() + ")");
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Pendaftaran Sukses",
                    "Owner " + nama + " berhasil didaftarkan ke HashMap klinik.");
        } catch (IllegalArgumentException e) {
            setErrorField(tfIdOwner, lblErrorIdOwner, e.getMessage());
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Pendaftaran Ditolak", e.getMessage());
        }
    }

    private boolean validasiFormOwner() {
        bersihkanErrorOwner();
        boolean isValid = true;

        String idOwner = tfIdOwner.getText().trim();
        String nama = tfNamaOwner.getText().trim();
        String email = tfEmailOwner.getText().trim();

        if (idOwner.isEmpty()) {
            setErrorField(tfIdOwner, lblErrorIdOwner, "ID Owner wajib diisi.");
            isValid = false;
        } else if (!idOwner.toLowerCase().matches(Owner.POLA_ID)) {
            setErrorField(tfIdOwner, lblErrorIdOwner, "Format ID harus 'ow-' diikuti angka (cth: ow-5).");
            isValid = false;
        }

        if (nama.isEmpty()) {
            setErrorField(tfNamaOwner, lblErrorNamaOwner, "Nama lengkap wajib diisi.");
            isValid = false;
        } else if (nama.length() < PANJANG_MINIMAL_NAMA_OWNER) {
            setErrorField(tfNamaOwner, lblErrorNamaOwner,
                    "Nama minimal " + PANJANG_MINIMAL_NAMA_OWNER + " karakter.");
            isValid = false;
        }

        if (!email.matches(Owner.POLA_EMAIL)) {
            setErrorField(tfEmailOwner, lblErrorEmailOwner,
                    "Format email tidak valid (cth: nama@gmail.com).");
            isValid = false;
        }

        if (!chkSetujuAturan.isSelected()) {
            lblErrorSetuju.setText("Wajib menyetujui prosedur perawatan klinik.");
            isValid = false;
        }

        if (!isValid) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Validasi Owner Gagal",
                    "Periksa kembali kolom ID Owner, Nama, Email, dan persetujuan aturan.");
        }
        return isValid;
    }

    @FXML
    private void handleProsesPerawatan(ActionEvent event) {
        String idOwner = tfIdOwnerTransaksi.getText().trim();
        int idxPasien = cbPilihPasien.getSelectionModel().getSelectedIndex();
        LocalDate tglPerawatan = dpTanggalPerawatan.getValue();

        if (idOwner.isEmpty() || idxPasien < 0 || tglPerawatan == null) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Form Belum Lengkap",
                    "Lengkapi ID Owner, pilihan pasien, dan tanggal perawatan.");
            return;
        }

        try {
            String struk = klinikMyVet.prosesPerawatan(idOwner, idxPasien, tglPerawatan);
            taLogTransaksi.setText(klinikMyVet.bacaLogPerawatanTeks());
            lblStatusBar.setText("Transaksi perawatan dicatat untuk ID Owner " + idOwner + ".");
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Struk Perawatan",
                    "Transaksi Berhasil", struk);
        } catch (IllegalArgumentException | IllegalStateException e) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Perawatan Ditolak", e.getMessage());
        } catch (IOException e) {
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Gagal Mencatat Log",
                    "Gagal menulis log transaksi: " + e.getMessage());
        }
    }

    @FXML
    private void handleMuatLog(ActionEvent event) {
        taLogTransaksi.setText(klinikMyVet.bacaLogPerawatanTeks());
        lblStatusBar.setText("File log_transaksi.txt berhasil dimuat ulang.");
    }

    @FXML
    private void handleUbahNamaKlinik(ActionEvent event) {
        Optional<String> hasil = DialogHelper.tampilkanInputTeks(
                "Ubah Nama Klinik", "Pembaruan Identitas Sistem",
                "Masukkan nama klinik baru:", klinikMyVet.getNamaKlinik());
        hasil.ifPresent(namaBaru -> {
            try {
                klinikMyVet.setNamaKlinik(namaBaru);
                lblJudulKlinik.setText(klinikMyVet.getNamaKlinik().toUpperCase());
                lblStatusBar.setText("Nama klinik diubah menjadi: " + klinikMyVet.getNamaKlinik());
            } catch (IllegalArgumentException e) {
                DialogHelper.tampilkanAlert(AlertType.WARNING, "Nama Tidak Valid", e.getMessage());
            }
        });
    }

    @FXML
    public void handleSimpanData() {
        try {
            klinikMyVet.simpanDataKeFile();
            lblStatusBar.setText("Data klinik berhasil disimpan ke data_petclinic.dat.");
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Penyimpanan Berhasil",
                    "Seluruh data pasien dan owner telah diserialisasi ke data_petclinic.dat.");
        } catch (IOException e) {
            lblStatusBar.setText("Gagal menyimpan data: " + e.getMessage());
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Gagal Menyimpan",
                    "Terjadi kesalahan saat menulis data_petclinic.dat: " + e.getMessage());
        }
    }

    @FXML
    private void handleLogout(ActionEvent event) {
        boolean setuju = DialogHelper.tampilkanKonfirmasi(
                "Konfirmasi Logout", "Keluar dari Dashboard",
                "Data akan disimpan otomatis sebelum kembali ke halaman Login. Lanjutkan?");
        if (setuju && onLogoutCallback != null) {
            try {
                klinikMyVet.simpanDataKeFile();
            } catch (IOException e) {
                DialogHelper.tampilkanAlert(AlertType.ERROR, "Peringatan Simpan Data",
                        "Gagal menyimpan otomatis saat logout: " + e.getMessage());
            }
            onLogoutCallback.run();
        }
    }

    private void refreshSemuaTampilan() {
        muatListPasien(tfCariPasien.getText());
        lvOwner.getItems().clear();
        for (Owner o : klinikMyVet.getDaftarOwner()) {
            lvOwner.getItems().add(o.getIdOwner() + " - " + o.getNama() + " (" + o.getEmail() + ")");
        }
        cbPilihPasien.getItems().clear();
        for (Pasien p : klinikMyVet.getDaftarPasien()) {
            cbPilihPasien.getItems().add(p.getNama() + " (" + p.getKategori() + ")");
        }
        taLogTransaksi.setText(klinikMyVet.bacaLogPerawatanTeks());
        lblStatistik.setText("Pasien: " + klinikMyVet.getJumlahPasien()
                + " | Owner: " + klinikMyVet.getJumlahOwner());
    }

    private void muatListPasien(String filter) {
        lvPasien.getItems().clear();
        indeksTampil.clear();
        String kunci = (filter == null) ? "" : filter.trim().toLowerCase();
        List<Pasien> semua = klinikMyVet.getDaftarPasien();
        for (int i = 0; i < semua.size(); i++) {
            Pasien p = semua.get(i);
            if (kunci.isEmpty() || p.getNama().toLowerCase().contains(kunci)) {
                lvPasien.getItems().add((indeksTampil.size() + 1) + ". "
                        + p.getInfoTeks() + " [" + p.getKategori() + "]");
                indeksTampil.add(i);
            }
        }
    }

    private void setErrorField(TextField field, Label labelError, String pesan) {
        field.setStyle(STYLE_ERROR_BORDER);
        labelError.setText(pesan);
    }

    private void bersihkanErrorPasien() {
        tfNamaPasien.setStyle("");
        tfJenis.setStyle("");
        cbGender.setStyle("");
        tfKeluhan.setStyle("");
        tfUmur.setStyle("");
        tfBerat.setStyle("");
        dpTanggalMasuk.setStyle("");
        tfKhusus.setStyle("");

        lblErrorNamaPasien.setText("");
        lblErrorJenis.setText("");
        lblErrorGender.setText("");
        lblErrorKeluhan.setText("");
        lblErrorUmur.setText("");
        lblErrorBerat.setText("");
        lblErrorTanggal.setText("");
        lblErrorKhusus.setText("");
    }

    private void resetFormPasien() {
        bersihkanErrorPasien();
        tfNamaPasien.clear();
        tfJenis.clear();
        cbGender.setValue(null);
        tfKeluhan.clear();
        tfUmur.clear();
        tfBerat.clear();
        dpTanggalMasuk.setValue(LocalDate.now());
        tfKhusus.clear();
        taCatatanMedis.clear();
        chkSiapDirawat.setSelected(true);
        rbMamalia.setSelected(true);
        handlePilihJenis(null);
    }

    private void bersihkanErrorOwner() {
        tfIdOwner.setStyle("");
        lblErrorIdOwner.setText("");
        tfNamaOwner.setStyle("");
        lblErrorNamaOwner.setText("");
        tfEmailOwner.setStyle("");
        lblErrorEmailOwner.setText("");
        lblErrorSetuju.setText("");
    }

    private void resetFormOwner() {
        bersihkanErrorOwner();
        tfIdOwner.clear();
        tfNamaOwner.clear();
        tfEmailOwner.clear();
        chkSetujuAturan.setSelected(false);
    }
}