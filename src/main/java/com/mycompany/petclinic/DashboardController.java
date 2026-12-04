package com.mycompany.petclinic;

import java.util.*;
import javafx.scene.input.*;
import javafx.scene.control.*;
import javafx.fxml.FXML;
import java.time.LocalDate;
import javafx.event.ActionEvent;
import javafx.scene.control.Alert.AlertType;

public class DashboardController {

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

    @FXML
    public void initialize() {
        cbGender.getItems().addAll("Jantan", "Betina");
        dpTanggalMasuk.setValue(LocalDate.now());
        dpTanggalPerawatan.setValue(LocalDate.now());
    }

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
            tfKhusus.setPromptText("bulu halus / kasar / duri");
        } else if (rbReptil.isSelected()) {
            lblKhusus.setText("Tipe Habitat:");
            tfKhusus.setPromptText("terestrial / arboreal / akuatik");
        } else if (rbUnggas.isSelected()) {
            lblKhusus.setText("Tipe Terbang:");
            tfKhusus.setPromptText("terbang tinggi / rendah / tidak bisa");
        } else {
            lblKhusus.setText("Tipe Air:");
            tfKhusus.setPromptText("air tawar / laut / payau");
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
        bersihkanErrorPasien();
        boolean isValid = true;

        String nama = tfNamaPasien.getText() != null ? tfNamaPasien.getText().trim() : "";
        String jenis = tfJenis.getText() != null ? tfJenis.getText().trim() : "";
        String gender = cbGender.getValue();
        String keluhan = tfKeluhan.getText() != null ? tfKeluhan.getText().trim() : "";
        String teksUmur = tfUmur.getText() != null ? tfUmur.getText().trim() : "";
        String teksBerat = tfBerat.getText() != null ? tfBerat.getText().trim() : "";
        LocalDate tanggalMasuk = dpTanggalMasuk.getValue();
        String teksKhusus = tfKhusus.getText() != null ? tfKhusus.getText().trim() : "";

        if (nama.isEmpty()) {
            setErrorField(tfNamaPasien, lblErrorNamaPasien, "Nama pasien wajib diisi.");
            isValid = false;
        }

        if (jenis.isEmpty()) {
            setErrorField(tfJenis, lblErrorJenis, "Jenis spesies wajib diisi.");
            isValid = false;
        }

        if (gender == null) {
            cbGender.setStyle("-fx-border-color: #dc2626;");
            lblErrorGender.setText("Silakan pilih gender pasien.");
            isValid = false;
        }

        if (keluhan.isEmpty()) {
            setErrorField(tfKeluhan, lblErrorKeluhan, "Keluhan utama wajib diisi.");
            isValid = false;
        }

        if (teksUmur.isEmpty()) {
            setErrorField(tfUmur, lblErrorUmur, "Umur wajib diisi.");
            isValid = false;
        }

        if (teksBerat.isEmpty()) {
            setErrorField(tfBerat, lblErrorBerat, "Berat wajib diisi.");
            isValid = false;
        }

        if (tanggalMasuk == null) {
            dpTanggalMasuk.setStyle("-fx-border-color: #dc2626;");
            lblErrorTanggal.setText("Tanggal masuk wajib dipilih.");
            isValid = false;
        } else if (tanggalMasuk.isAfter(LocalDate.now())) {
            dpTanggalMasuk.setStyle("-fx-border-color: #dc2626;");
            lblErrorTanggal.setText("Tanggal masuk tidak boleh melebihi hari ini.");
            isValid = false;
        }

        if (teksKhusus.isEmpty()) {
            setErrorField(tfKhusus, lblErrorKhusus, "Atribut khusus kelas hewan wajib diisi.");
            isValid = false;
        }

        if (!isValid) {
            lblStatusBar.setText("Data belum lengkap atau gagal dimasukkan!");
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Validasi Gagal",
                    "Data belum lengkap atau gagal dimasukkan",
                    "Periksa kembali kolom yang ditandai warna merah sebelum menyimpan.");
            return;
        }

        int umur = 0;
        double berat = 0.0;
        try {
            umur = Integer.parseInt(teksUmur);
            berat = Double.parseDouble(teksBerat);
        } catch (NumberFormatException e) {
            setErrorField(tfUmur, lblErrorUmur, "Umur & berat harus berupa angka valid.");
            lblStatusBar.setText("Data belum lengkap atau gagal dimasukkan!");
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Kesalahan Tipe Data",
                    "Data belum lengkap atau gagal dimasukkan",
                    "Kolom Umur harus berupa angka bulat dan Berat berupa angka numerik.");
            return;
        }

        try {
            Pasien pasienBaru;
            String kategoriKelas;

            if (rbMamalia.isSelected()) {
                pasienBaru = new Mamalia(nama, jenis, gender, keluhan, umur, berat, teksKhusus);
                kategoriKelas = "Mamalia";
            } else if (rbReptil.isSelected()) {
                pasienBaru = new Reptil(nama, jenis, gender, keluhan, umur, berat, teksKhusus);
                kategoriKelas = "Reptil";
            } else if (rbUnggas.isSelected()) {
                pasienBaru = new Unggas(nama, jenis, gender, keluhan, umur, berat, teksKhusus);
                kategoriKelas = "Unggas";
            } else {
                pasienBaru = new Pisces(nama, jenis, gender, keluhan, umur, berat, teksKhusus);
                kategoriKelas = "Pisces";
            }

            pasienBaru.setKategori(kategoriKelas);
            pasienBaru.setTanggalMasuk(tanggalMasuk);
            pasienBaru.setCatatanMedis(taCatatanMedis.getText().trim());
            pasienBaru.setSiapDirawat(chkSiapDirawat.isSelected());

            klinikMyVet.tambahPasien(pasienBaru);
            resetFormPasien();
            refreshSemuaTampilan();

            lblStatusBar.setText("Pasien \"" + nama + "\" berhasil didaftarkan.");
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Berhasil",
                    "Pasien berhasil ditambahkan ke " + klinikMyVet.getNamaKlinik() + ".");
        } catch (Exception e) {
            lblStatusBar.setText("Data belum lengkap atau gagal dimasukkan!");
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Kesalahan Sistem",
                    "Data belum lengkap atau gagal dimasukkan", e.getMessage());
        }
    }

    @FXML
    private void handleLiveSearch(KeyEvent event) {
        muatListPasien(tfCariPasien.getText());
        lblStatusBar.setText("Filter aktif: \"" + tfCariPasien.getText() + "\"");
    }

    @FXML
    private void handleKlikDaftarPasien(MouseEvent event) {
        int idxList = lvPasien.getSelectionModel().getSelectedIndex();
        if (idxList < 0 || idxList >= indeksTampil.size()) return;

        Pasien terpilih = klinikMyVet.getPasienInt(indeksTampil.get(idxList));

        if (event.getButton() == MouseButton.PRIMARY && event.getClickCount() == 2) {
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Detail Pasien",
                    terpilih.getNama(), terpilih.getDetailLengkap());
        } else if (event.getButton() == MouseButton.SECONDARY) {
            lblStatusBar.setText(String.format(
                    "Klik kanan pada '%s' di koordinat (%.0f, %.0f). Gunakan tombol di bawah untuk Tindakan/Hapus.",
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
                DialogHelper.tampilkanAlert(AlertType.WARNING, "Input Kosong", "Nama pencarian tidak boleh kosong.");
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
        try {
            int idxList = lvPasien.getSelectionModel().getSelectedIndex();
            if (idxList < 0) {
                throw new NullPointerException("Pilih terlebih dahulu satu pasien pada daftar sebelum memproses tindakan.");
            }
            Pasien terpilih = klinikMyVet.getPasienInt(indeksTampil.get(idxList));

            if (!(terpilih instanceof TindakanLanjut)) {
                DialogHelper.tampilkanAlert(AlertType.WARNING, "Tidak Didukung",
                        "Pasien \"" + terpilih.getNama() + "\" tidak menerapkan kontrak TindakanLanjut.");
                return;
            }

            List<String> pilihanTindakan = List.of("Vaksinasi", "Operasi", "Vaksinasi + Operasi");
            Optional<String> hasilPilihan = DialogHelper.tampilkanPilihan(
                    "Tindakan Medis Lanjutan", "Pasien: " + terpilih.getNama(),
                    "Pilih jenis tindakan lanjutan:", "Vaksinasi", pilihanTindakan);

            hasilPilihan.ifPresent(tindakan -> {
                TindakanLanjut medis = (TindakanLanjut) terpilih;
                if (tindakan.contains("Vaksinasi")) medis.prosesVaksinasi();
                if (tindakan.contains("Operasi")) medis.prosesOperasi();
                lblStatusBar.setText("Tindakan \"" + tindakan + "\" dijalankan untuk \"" + terpilih.getNama() + "\".");
                DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Tindakan Berhasil",
                        "Tindakan \"" + tindakan + "\" berhasil diterapkan pada pasien \"" + terpilih.getNama() + "\".");
            });
        } catch (NullPointerException e) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Belum Ada Pilihan", e.getMessage());
        }
    }

    @FXML
    private void handleHapusPasien(ActionEvent event) {
        int idxList = lvPasien.getSelectionModel().getSelectedIndex();
        if (idxList < 0) {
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
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Terhapus", "Data pasien berhasil dihapus.");
        }
    }

    @FXML
    private void handleAksiOwner(ActionEvent event) {
        Button sumber = (Button) event.getSource();
        if ("btnResetOwner".equals(sumber.getId())) {
            resetFormOwner();
            return;
        }

        bersihkanErrorOwner();
        boolean isValid = true;

        String id = tfIdOwner.getText().trim().toLowerCase();
        String nama = tfNamaOwner.getText().trim();
        String email = tfEmailOwner.getText().trim();

        if (id.isEmpty()) {
            setErrorField(tfIdOwner, lblErrorIdOwner, "ID Owner wajib diisi.");
            isValid = false;
        } else if (!id.matches("^ow-\\d+$")) {
            setErrorField(tfIdOwner, lblErrorIdOwner, "Format ID harus 'ow-' diikuti angka (cth: ow-5).");
            isValid = false;
        } else if (klinikMyVet.isIdOwnerTerdaftar(id)) {
            setErrorField(tfIdOwner, lblErrorIdOwner, "ID " + id + " sudah terdaftar (duplikasi ditolak).");
            isValid = false;
        }

        if (nama.isEmpty()) {
            setErrorField(tfNamaOwner, lblErrorNamaOwner, "Nama lengkap wajib diisi.");
            isValid = false;
        }

        if (!email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
            setErrorField(tfEmailOwner, lblErrorEmailOwner, "Format email tidak valid (cth: nama@unila.ac.id).");
            isValid = false;
        }

        if (!chkSetujuAturan.isSelected()) {
            lblErrorSetuju.setText("Wajib menyetujui prosedur perawatan klinik.");
            isValid = false;
        }

        if (!isValid) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Validasi Owner Gagal",
                    "Periksa kembali kolom ID Owner, Nama, Email, dan persetujuan prosedur.");
            return;
        }

        klinikMyVet.tambahOwner(new Owner(id, nama, email));
        resetFormOwner();
        refreshSemuaTampilan();
        lblStatusBar.setText("Owner baru terdaftar: " + nama + " (" + id + ")");
        DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Pendaftaran Sukses",
                "Owner " + nama + " berhasil didaftarkan ke HashMap klinik.");
    }

    @FXML
    private void handleProsesPerawatan(ActionEvent event) {
        String idOwner = tfIdOwnerTransaksi.getText().trim().toLowerCase();
        int idxPasien = cbPilihPasien.getSelectionModel().getSelectedIndex();
        LocalDate tglPerawatan = dpTanggalPerawatan.getValue();

        if (idOwner.isEmpty() || idxPasien < 0 || tglPerawatan == null) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Form Belum Lengkap",
                    "Lengkapi ID Owner, pilihan pasien, dan tanggal perawatan.");
            return;
        }

        Owner pemilik = klinikMyVet.getOwner(idOwner);
        if (pemilik == null) {
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Owner Tidak Ditemukan",
                    "ID Owner \"" + idOwner + "\" belum terdaftar. Daftarkan di tab Manajemen Owner terlebih dahulu.");
            return;
        }

        Pasien pasien = klinikMyVet.getPasienInt(idxPasien);
        if (!pasien.isSiapDirawat()) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Pasien Belum Siap",
                    "Pasien \"" + pasien.getNama() + "\" berstatus sedang observasi / tidak tersedia.");
            return;
        }

        String struk = TransaksiPerawatan.prosesPerawatanGUI(pemilik, pasien, tglPerawatan);
        taLogTransaksi.setText(klinikMyVet.bacaLogPerawatanTeks());
        lblStatusBar.setText("Transaksi perawatan dicatat untuk pasien " + pasien.getNama() + ".");
        DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Struk Perawatan",
                "Transaksi Berhasil", struk);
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
            if (namaBaru.trim().length() < 3) {
                DialogHelper.tampilkanAlert(AlertType.WARNING, "Nama Terlalu Pendek",
                        "Nama klinik minimal 3 karakter.");
            } else {
                klinikMyVet.setNamaKlinik(namaBaru.trim());
                lblJudulKlinik.setText(klinikMyVet.getNamaKlinik().toUpperCase());
                lblStatusBar.setText("Nama klinik diubah menjadi: " + namaBaru.trim());
            }
        });
    }

    @FXML
    public void handleSimpanData() {
        klinikMyVet.simpanDataKeFile();
        lblStatusBar.setText("Data klinik berhasil disimpan ke data_petclinic.dat.");
        DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Penyimpanan Berhasil",
                "Seluruh data pasien dan owner telah diserialisasi ke data_petclinic.dat.");
    }

    @FXML
    private void handleLogout(ActionEvent event) {
        boolean setuju = DialogHelper.tampilkanKonfirmasi(
                "Konfirmasi Logout", "Keluar dari Dashboard",
                "Data akan disimpan otomatis sebelum kembali ke halaman Login. Lanjutkan?");
        if (setuju && onLogoutCallback != null) {
            klinikMyVet.simpanDataKeFile();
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
            cbPilihPasien.getItems().add(p.getNama() + " (" + p.getKategori() + " - " + p.getJenis() + ")");
        }

        taLogTransaksi.setText(klinikMyVet.bacaLogPerawatanTeks());
        lblStatistik.setText("Pasien: " + klinikMyVet.getJumlahPasien()
                + " | Owner: " + klinikMyVet.getJumlahOwner());
    }

    private void muatListPasien(String filter) {
        lvPasien.getItems().clear();
        indeksTampil.clear();

        String kunci = (filter == null) ? "" : filter.trim().toLowerCase();
        ArrayList<Pasien> semua = klinikMyVet.getDaftarPasien();

        for (int i = 0; i < semua.size(); i++) {
            Pasien p = semua.get(i);
            if (kunci.isEmpty() || p.getNama().toLowerCase().contains(kunci)) {
                lvPasien.getItems().add((indeksTampil.size() + 1) + ". " + p.getInfoTeks()
                        + " [" + p.getKategori() + "]");
                indeksTampil.add(i);
            }
        }
    }

    private void setErrorField(TextField field, Label labelError, String pesan) {
        field.setStyle("-fx-border-color: #dc2626;");
        labelError.setText(pesan);
    }

    private void bersihkanErrorPasien() {
        tfNamaPasien.setStyle("");
        lblErrorNamaPasien.setText("");
        tfJenis.setStyle("");
        lblErrorJenis.setText("");
        cbGender.setStyle("");
        lblErrorGender.setText("");
        tfKeluhan.setStyle("");
        lblErrorKeluhan.setText("");
        tfUmur.setStyle("");
        lblErrorUmur.setText("");
        tfBerat.setStyle("");
        lblErrorBerat.setText("");
        dpTanggalMasuk.setStyle("");
        lblErrorTanggal.setText("");
        tfKhusus.setStyle("");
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