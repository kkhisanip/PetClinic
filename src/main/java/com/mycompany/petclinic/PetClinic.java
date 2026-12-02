//package com.mycompany.petclinic;
//
//import java.util.InputMismatchException;
//import java.util.Scanner;
//
//public class PetClinic {
//
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//        KlinikHewan klinikMyVet = new KlinikHewan("Pet Clinic - MyVet");
//
//        klinikMyVet.bukaKlinik();
//        klinikMyVet.muatDataDariFile();
//
//        if (klinikMyVet.getJumlahPasien() == 0) {
//            try {
//                klinikMyVet.tambahPasien(new Mamalia("shasha", "anjing poodle", "betina", "flu ringan", 12, 4.5, "bulu tunggal"));
//                klinikMyVet.tambahPasien(new Reptil("dyo", "kura-kura darat", "jantan", "cakang sedikit retak", 24, 7.3, "terestrial"));
//                klinikMyVet.tambahPasien(new Unggas("shone", "angsa putih", "jantan", "paruh tergores", 8, 2.4, "tidak bisa terbang"));
//                klinikMyVet.tambahPasien(new Pisces("noe", "ikan arwana", "betina", "sirip terluka", 5, 0.9, "air tawar"));
//
//                klinikMyVet.tambahOwner(new Owner("ow-1", "jennifer huh"));
//                klinikMyVet.tambahOwner(new Owner("ow-2", "lee wonhee"));
//                klinikMyVet.tambahOwner(new Owner("ow-3", "megan skiendiel"));
//                klinikMyVet.tambahOwner(new Owner("ow-4", "yihani"));
//            } catch (Exception e) {
//                System.out.println("Gagal inisialisasi data awal: " + e.getMessage());
//            }
//        }
//
//        boolean isRunning = true;
//
//        System.out.println("=====================================");
//        System.out.println(" Selamat Datang di Pet Clinic - MyVet ");
//        System.out.println("=====================================");
//
//        while (isRunning) {
//            System.out.println("\nMenu Utama:");
//            System.out.println("1. Tambah Pasien");
//            System.out.println("2. Lihat Daftar Pasien");
//            System.out.println("3. Cari Pasien (Custom Exception)");
//            System.out.println("4. Manajemen Owner");
//            System.out.println("5. Simulasi Perawatan (Demo Association)");
//            System.out.println("6. Baca File Log Transaksi (Demo File I/O Teks)");
//            System.out.println("7. Simpan & Keluar");
//            System.out.print("Pilih: ");
//
//            try {
//                int pilihan = scanner.nextInt();
//                scanner.nextLine();
//
//                switch (pilihan) {
//                    case 1 -> {
//                        System.out.println("\n-- Pilih Kategori Hewan --");
//                        System.out.println("1. Mamalia");
//                        System.out.println("2. Reptil");
//                        System.out.println("3. Unggas");
//                        System.out.println("4. Pisces");
//                        System.out.print("Pilih: ");
//                        int kategori = scanner.nextInt();
//                        scanner.nextLine();
//
//                        System.out.print("Masukkan Nama Hewan: ");
//                        String nama = scanner.nextLine();
//                        System.out.print("Masukkan Jenis Hewan: ");
//                        String jenis = scanner.nextLine();
//                        System.out.print("Masukkan Gender Hewan: ");
//                        String gender = scanner.nextLine();
//                        System.out.print("Masukkan Keluhan Hewan: ");
//                        String keluhan = scanner.nextLine();
//                        System.out.print("Masukkan Umur Hewan: ");
//                        int umur = scanner.nextInt();
//                        System.out.print("Masukkan Berat Hewan: ");
//                        double berat = scanner.nextDouble();
//                        scanner.nextLine();
//
//                        if (kategori == 1) {
//                            System.out.print("Masukkan Tipe Bulu: ");
//                            klinikMyVet.tambahPasien(new Mamalia(nama, jenis, gender, keluhan, umur, berat, scanner.nextLine()));
//                        } else if (kategori == 2) {
//                            System.out.print("Masukkan Tipe Habitat: ");
//                            klinikMyVet.tambahPasien(new Reptil(nama, jenis, gender, keluhan, umur, berat, scanner.nextLine()));
//                        } else if (kategori == 3) {
//                            System.out.print("Masukkan Tipe Terbang: ");
//                            klinikMyVet.tambahPasien(new Unggas(nama, jenis, gender, keluhan, umur, berat, scanner.nextLine()));
//                        } else if (kategori == 4) {
//                            System.out.print("Masukkan Tipe Air: ");
//                            klinikMyVet.tambahPasien(new Pisces(nama, jenis, gender, keluhan, umur, berat, scanner.nextLine()));
//                        } else {
//                            System.out.println("Kategori hewan tidak valid");
//                        }
//                        System.out.println("Sukses, pasien berhasil ditambahkan (Total Pasien: " + klinikMyVet.getJumlahPasien() + ")");
//                    }
//
//                    case 2 -> {
//                        System.out.println("\n-- Daftar Pasien di Pet Clinic - MyVet --");
//                        klinikMyVet.lihatSemuaPasien();
//                    }
//
//                    case 3 -> {
//                        System.out.println("\n-- Fitur Cari Pasien (Custom Exception) --");
//                        System.out.print("Masukkan Nama Pasien yang dicari: ");
//                        String kataKunci = scanner.nextLine();
//
//                        try {
//                            klinikMyVet.cariPasien(kataKunci);
//                        } catch (PasienTidakDitemukanException e) {
//                            System.out.println("Peringatan: " + e.getMessage());
//                        }
//                    }
//
//                    case 4 -> {
//                        System.out.println("\n-- Manajemen Owner --");
//                        System.out.println("1. Tambah Owner");
//                        System.out.println("2. Cari Owner");
//                        System.out.println("3. Lihat Semua");
//                        System.out.print("Pilih: ");
//                        int menuOwner = scanner.nextInt();
//                        scanner.nextLine();
//
//                        if (menuOwner == 1) {
//                            System.out.print("Masukkan ID Owner: ");
//                            String id = scanner.nextLine();
//                            System.out.print("Masukkan Nama Owner: ");
//                            String nama = scanner.nextLine();
//                            klinikMyVet.tambahOwner(new Owner(id, nama));
//                            System.out.println("Berhasil menambahkan owner");
//                        } else if (menuOwner == 2) {
//                            System.out.print("ID Owner yg dicari: ");
//                            klinikMyVet.cariOwner(scanner.nextLine());
//                        } else if (menuOwner == 3) {
//                            klinikMyVet.lihatSemuaOwner();
//                        } else {
//                            System.out.println("Pilihan tidak valid");
//                        }
//                    }
//
//                    case 5 -> {
//                        System.out.println("\n-- Simulasi Perawatan (Asosiasi) --");
//                        System.out.print("Masukkan ID Owner Pemilik: ");
//                        String inputId = scanner.nextLine();
//                        Owner owner = klinikMyVet.getOwner(inputId);
//
//                        if (owner == null) {
//                            System.out.println("Gagal: Owner belum terdaftar");
//                        } else if (klinikMyVet.getJumlahPasien() == 0) {
//                            System.out.println("Gagal: Belum ada pasien hewan di klinik");
//                        } else {
//                            klinikMyVet.lihatSemuaPasien();
//                            System.out.print("Pilih (1-" + klinikMyVet.getJumlahPasien() + "): ");
//                            int noPasien = scanner.nextInt() - 1;
//                            scanner.nextLine();
//
//                            if (noPasien >= 0 && noPasien < klinikMyVet.getJumlahPasien()) {
//                                Pasien pasienTerpilih = klinikMyVet.getPasienInt(noPasien);
//                                TransaksiPerawatan.prosesPerawatan(owner, pasienTerpilih);
//                            } else {
//                                System.out.println("Nomor pasien tidak valid");
//                            }
//                        }
//                    }
//
//                    case 6 -> {
//                        klinikMyVet.bacaLogTransaksi();
//                    }
//
//                    case 7 -> {
//                        System.out.println("Menyimpan sesi ke database internal...");
//                        klinikMyVet.simpanDataKeFile();
//                        System.out.println("Terima kasih telah menggunakan Pet Clinic - MyVet");
//                        isRunning = false;
//                    }
//
//                    default -> System.out.println("Pilihan tidak valid, silahkan tekan angka 1-7");
//                }
//
//            } catch (InputMismatchException e) {
//                System.out.println("\n[ERROR INPUT] Input harus berupa angka valid");
//                scanner.nextLine();
//            } catch (Exception e) {
//                System.out.println("\n[ERROR SISTEM] Terjadi kesalahan: " + e.getMessage());
//            } finally {
//                System.out.println("-> Siklus menu sistem berjalan normal\n");
//            }
//        }
//
//        scanner.close();
//    }
//}


package com.mycompany.petclinic;

import javafx.application.Application;
import javafx.geometry.*; 
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class PetClinic extends Application {

    private Stage primaryStage;
    private Scene sceneLogin;
    private Scene sceneDashboard;

    private KlinikHewan klinikMyVet;

    private Label lblPetugasAktif;
    private Label lblStatistik;
    private Label lblStatusBawah;

    private TextArea taDaftarPasien;
    private TextField tfCari;
    private PasswordField pfPassword;
    private ComboBox<String> cbKategori;

    @Override
    public void start(Stage stage) {
        this.primaryStage = stage;

        klinikMyVet = new KlinikHewan("Pet Clinic - MyVet");
        klinikMyVet.bukaKlinik();
        klinikMyVet.muatDataDariFile();
        inisialisasiDataAwal();

        sceneLogin = buatSceneLogin();
        sceneDashboard = buatSceneDashboard();

        primaryStage.setTitle("Pet Clinic Login Petugas");
        primaryStage.setScene(sceneLogin);
        primaryStage.setResizable(false);
        primaryStage.setMinWidth(450);
        primaryStage.setMinHeight(300);
        primaryStage.centerOnScreen();

        primaryStage.setOnCloseRequest(event -> {
            klinikMyVet.simpanDataKeFile();
        });

        primaryStage.show();
    }

    private void inisialisasiDataAwal() {
        if (klinikMyVet.getJumlahPasien() != 4) {
            klinikMyVet = new KlinikHewan("Pet Clinic - MyVet");
            klinikMyVet.bukaKlinik();
            try {
                klinikMyVet.tambahPasien(new Mamalia("shasha", "anjing poodle", "betina", "flu ringan", 12, 4.5, "bulu tunggal"));
                klinikMyVet.tambahPasien(new Reptil("dyo", "kura-kura darat", "jantan", "cakang sedikit retak", 24, 7.3, "terestrial"));
                klinikMyVet.tambahPasien(new Unggas("shone", "angsa putih", "jantan", "paruh tergores", 8, 2.4, "tidak bisa terbang"));
                klinikMyVet.tambahPasien(new Pisces("noe", "ikan arwana", "betina", "sirip terluka", 5, 0.9, "air tawar"));

                klinikMyVet.tambahOwner(new Owner("ow-1", "jennifer huh"));
                klinikMyVet.tambahOwner(new Owner("ow-2", "lee wonhee"));
                klinikMyVet.tambahOwner(new Owner("ow-3", "megan skiendiel"));
                klinikMyVet.tambahOwner(new Owner("ow-4", "yi hani"));

                klinikMyVet.simpanDataKeFile();
            } catch (Exception e) {}
        }
    }

    private Scene buatSceneLogin() {
        VBox rootLogin = new VBox(15);
        rootLogin.setPadding(new Insets(25));
        rootLogin.setAlignment(Pos.CENTER);
        rootLogin.setStyle("-fx-background-color: #f8fafc;");

        Label lblJudul = new Label("PET CLINIC - MYVET");
        lblJudul.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #0f766e;");

        GridPane gridForm = new GridPane();
        gridForm.setHgap(12);
        gridForm.setVgap(12);
        gridForm.setAlignment(Pos.CENTER);

        TextField tfUsername = new TextField();
        tfUsername.setPromptText("Masukkan username...");
        tfUsername.setPrefWidth(220);

        pfPassword = new PasswordField();
        pfPassword.setPromptText("Masukkan password...");
        pfPassword.setPrefWidth(220);

        gridForm.add(new Label("Username:"), 0, 0);
        gridForm.add(tfUsername, 1, 0);
        gridForm.add(new Label("Password:"), 0, 1);
        gridForm.add(pfPassword, 1, 1);

        Button btnLogin = new Button("Masuk");
        btnLogin.setPrefWidth(100);
        btnLogin.setStyle("-fx-background-color: #0d9488; -fx-text-fill: white; -fx-font-weight: bold;");

        Button btnReset = new Button("Reset");
        btnReset.setPrefWidth(100);
        btnReset.setStyle("-fx-background-color: #e2e8f0; -fx-text-fill: #1e293b;");

        HBox boxTombol = new HBox(12, btnLogin, btnReset);
        boxTombol.setAlignment(Pos.CENTER);

        rootLogin.getChildren().addAll(lblJudul, gridForm, boxTombol);
        Scene scene = new Scene(rootLogin, 450, 300);

        Runnable aksiLogin = () -> {
            if (tfUsername.getText().trim().equalsIgnoreCase("admin") && pfPassword.getText().equals("2487")) {
                lblPetugasAktif.setText("Petugas: admin");
                lblStatusBawah.setText("Berhasil login sebagai admin.");
                muatTeksPasienKeTextArea("");
                primaryStage.setTitle("PetClinic - Dashboard Utama");
                primaryStage.setScene(sceneDashboard);
                primaryStage.setResizable(true);
                primaryStage.setMinWidth(950);
                primaryStage.setMinHeight(650);
                primaryStage.centerOnScreen();
            } else {
                lblJudul.setText("LOGIN GAGAL!");
                lblJudul.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #dc2626;");
            }
        };

        btnLogin.setOnAction(e -> aksiLogin.run());
        pfPassword.setOnAction(e -> aksiLogin.run());

        btnReset.setOnAction(e -> {
            tfUsername.clear();
            pfPassword.clear();
            lblJudul.setText("PET CLINIC - MYVET");
            lblJudul.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #0f766e;");
        });

        scene.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.ESCAPE) {
                tfUsername.clear();
                pfPassword.clear();
            }
        });

        return scene;
    }

    private Scene buatSceneDashboard() {
        BorderPane rootDashboard = new BorderPane();

        HBox navbar = new HBox(15);
        navbar.setPadding(new Insets(12, 20, 12, 20));
        navbar.setAlignment(Pos.CENTER_LEFT);
        navbar.setStyle("-fx-background-color: #0f766e;");
        Label lblAppTitle = new Label("PET CLINIC - MYVET");
        lblAppTitle.setStyle("-fx-text-fill: white; -fx-font-size: 16px; -fx-font-weight: bold;");
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        lblPetugasAktif = new Label("Petugas: -");
        lblPetugasAktif.setStyle("-fx-text-fill: #e2e8f0;");
        Button btnLogout = new Button("Logout");
        btnLogout.setStyle("-fx-background-color: #ef4444; -fx-text-fill: white; -fx-font-weight: bold;");
        navbar.getChildren().addAll(lblAppTitle, spacer, lblPetugasAktif, btnLogout);
        rootDashboard.setTop(navbar);

        VBox sidebar = new VBox(12);
        sidebar.setPadding(new Insets(18));
        sidebar.setPrefWidth(220);
        sidebar.setStyle("-fx-background-color: #e2e8f0;");

        Label lblPanelJudul = new Label("PANEL KONTROL");
        lblPanelJudul.setStyle("-fx-font-weight: bold; -fx-text-fill: #0f172a;");

        lblStatistik = new Label();
        lblStatistik.setStyle("-fx-text-fill: #334155;");

        Button btnSimpanFile = new Button("Simpan Data (.dat)");
        btnSimpanFile.setMaxWidth(Double.MAX_VALUE);

        Button btnMuatUlang = new Button("Muat Ulang Daftar");
        btnMuatUlang.setMaxWidth(Double.MAX_VALUE);

        Label lblTipsSidebar = new Label("Tip: Klik ganda area daftar pasien\nuntuk refresh cepat.");
        lblTipsSidebar.setStyle("-fx-font-size: 11px; -fx-text-fill: #475569;");

        sidebar.getChildren().addAll(lblPanelJudul, lblStatistik, btnSimpanFile, btnMuatUlang, lblTipsSidebar);
        rootDashboard.setLeft(sidebar);

        VBox kontenUtama = new VBox(12);
        kontenUtama.setPadding(new Insets(18));
        kontenUtama.setStyle("-fx-background-color: #f8fafc;");

        Label lblFormJudul = new Label("Tambah Pasien Baru");
        lblFormJudul.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #0f172a;");

        GridPane gridPasien = new GridPane();
        gridPasien.setHgap(15);
        gridPasien.setVgap(8);

        cbKategori = new ComboBox<>();
        cbKategori.getItems().addAll("Mamalia", "Reptil", "Unggas", "Pisces");
        cbKategori.setValue("Mamalia");
        cbKategori.setPrefWidth(250);

        TextField tfNama = new TextField();
        tfNama.setPromptText("Contoh: Shasha");
        tfNama.setPrefWidth(250);

        TextField tfJenis = new TextField();
        tfJenis.setPromptText("Contoh: Anjing Poodle");

        TextField tfGender = new TextField();
        tfGender.setPromptText("Contoh: Betina / Jantan");

        TextField tfKeluhan = new TextField();
        tfKeluhan.setPromptText("Contoh: Flu ringan");

        TextField tfUmur = new TextField();
        tfUmur.setPromptText("Contoh: 12 (bulan)");

        TextField tfBerat = new TextField();
        tfBerat.setPromptText("Contoh: 4.5 (kg)");

        Label lblTipeKhusus = new Label("Tipe Bulu:");
        TextField tfTipeKhusus = new TextField();
        tfTipeKhusus.setPromptText("bulu halus / kasar / duri");

        cbKategori.setOnAction(e -> {
            String kat = cbKategori.getValue();
            if ("Mamalia".equals(kat)) {
                lblTipeKhusus.setText("Tipe Bulu:");
                tfTipeKhusus.setPromptText("bulu halus / kasar / duri");
            } else if ("Reptil".equals(kat)) {
                lblTipeKhusus.setText("Tipe Habitat:");
                tfTipeKhurusPromptText(tfTipeKhusus, "terestrial / arboreal / akuatik");
            } else if ("Unggas".equals(kat)) {
                lblTipeKhusus.setText("Tipe Terbang:");
                tfTipeKhusus.setPromptText("terbang tinggi / rendah / tidak bisa");
            } else if ("Pisces".equals(kat)) {
                lblTipeKhusus.setText("Tipe Air:");
                tfTipeKhusus.setPromptText("air tawar / laut / payau");
            }
        });

        Button btnTambahPasien = new Button("Tambah Pasien");
        btnTambahPasien.setStyle("-fx-background-color: #16a34a; -fx-text-fill: white; -fx-font-weight: bold;");

        gridPasien.add(new Label("Kategori Hewan:"), 0, 0);
        gridPasien.add(cbKategori, 1, 0);
        gridPasien.add(new Label("Nama:"), 0, 1);
        gridPasien.add(tfNama, 1, 1);
        gridPasien.add(new Label("Jenis:"), 0, 2);
        gridPasien.add(tfJenis, 1, 2);
        gridPasien.add(new Label("Gender:"), 0, 3);
        gridPasien.add(tfGender, 1, 3);
        gridPasien.add(new Label("Keluhan:"), 0, 4);
        gridPasien.add(tfKeluhan, 1, 4);
        gridPasien.add(new Label("Umur:"), 0, 5);
        gridPasien.add(tfUmur, 1, 5);
        gridPasien.add(new Label("Berat:"), 0, 6);
        gridPasien.add(tfBerat, 1, 6);
        gridPasien.add(lblTipeKhusus, 0, 7);
        gridPasien.add(tfTipeKhusus, 1, 7);
        gridPasien.add(btnTambahPasien, 1, 8);

        tfCari = new TextField();
        tfCari.setPromptText("Ketik nama pasien untuk Live Search...");
        HBox.setHgrow(tfCari, Priority.ALWAYS);
        HBox barCari = new HBox(10, new Label("Cari Pasien:"), tfCari);
        barCari.setAlignment(Pos.CENTER_LEFT);

        taDaftarPasien = new TextArea();
        taDaftarPasien.setEditable(false);
        taDaftarPasien.setPrefRowCount(8);
        taDaftarPasien.setStyle("-fx-font-family: 'Monospaced'; -fx-font-size: 12px;");
        VBox.setVgrow(taDaftarPasien, Priority.ALWAYS);

        kontenUtama.getChildren().addAll(lblFormJudul, gridPasien, barCari, taDaftarPasien);
        rootDashboard.setCenter(kontenUtama);

        HBox statusBar = new HBox();
        statusBar.setPadding(new Insets(6, 15, 6, 15));
        statusBar.setStyle("-fx-background-color: #e2e8f0; -fx-border-color: #cbd5e1; -fx-border-width: 1 0 0 0;");
        lblStatusBawah = new Label("Siap.");
        lblStatusBawah.setStyle("-fx-font-size: 11px; -fx-text-fill: #334155;");
        statusBar.getChildren().add(lblStatusBawah);
        rootDashboard.setBottom(statusBar);

        btnTambahPasien.setOnAction(e -> {
            try {
                int kat = cbKategori.getSelectionModel().getSelectedIndex() + 1;
                Pasien p;
                if (kat == 1) p = new Mamalia(tfNama.getText(), tfJenis.getText(), tfGender.getText(), tfKeluhan.getText(), Integer.parseInt(tfUmur.getText()), Double.parseDouble(tfBerat.getText()), tfTipeKhusus.getText());
                else if (kat == 2) p = new Reptil(tfNama.getText(), tfJenis.getText(), tfGender.getText(), tfKeluhan.getText(), Integer.parseInt(tfUmur.getText()), Double.parseDouble(tfBerat.getText()), tfTipeKhusus.getText());
                else if (kat == 3) p = new Unggas(tfNama.getText(), tfJenis.getText(), tfGender.getText(), tfKeluhan.getText(), Integer.parseInt(tfUmur.getText()), Double.parseDouble(tfBerat.getText()), tfTipeKhusus.getText());
                else p = new Pisces(tfNama.getText(), tfJenis.getText(), tfGender.getText(), tfKeluhan.getText(), Integer.parseInt(tfUmur.getText()), Double.parseDouble(tfBerat.getText()), tfTipeKhusus.getText());

                klinikMyVet.tambahPasien(p);
                muatTeksPasienKeTextArea(tfCari.getText());
                lblStatusBawah.setText("Berhasil menambahkan pasien baru: " + p.getNama());

                tfNama.clear(); tfJenis.clear(); tfGender.clear(); tfKeluhan.clear(); tfUmur.clear(); tfBerat.clear(); tfTipeKhusus.clear();
            } catch (Exception ex) {
                lblStatusBawah.setText("Gagal menambah pasien: pastikan umur & berat berupa angka!");
            }
        });

        tfCari.setOnKeyReleased(e -> {
            muatTeksPasienKeTextArea(tfCari.getText());
        });

        taDaftarPasien.setOnMouseClicked(e -> {
            if (e.getClickCount() == 2) {
                tfCari.clear();
                muatTeksPasienKeTextArea("");
                lblStatusBawah.setText("Daftar pasien berhasil dimuat ulang.");
            }
        });

        btnMuatUlang.setOnAction(e -> {
            tfCari.clear();
            muatTeksPasienKeTextArea("");
            lblStatusBawah.setText("Daftar pasien berhasil dimuat ulang.");
        });

        btnSimpanFile.setOnAction(e -> {
            klinikMyVet.simpanDataKeFile();
            lblStatusBawah.setText("Data klinik berhasil disimpan ke file (.dat).");
        });

        btnLogout.setOnAction(e -> {
            primaryStage.setTitle("Pet Clinic Login Petugas");
            primaryStage.setScene(sceneLogin);
            primaryStage.setResizable(false);
            primaryStage.setMinWidth(450);
            primaryStage.setMinHeight(300);
            primaryStage.centerOnScreen();
        });

        return new Scene(rootDashboard, 950, 650);
    }

    // Helper kecil untuk prompt text reptil
    private void tfTipeKhurusPromptText(TextField tf, String text) {
        tf.setPromptText(text);
    }

    private void muatTeksPasienKeTextArea(String filterNama) {
        StringBuilder sb = new StringBuilder();
        String kataKunci = filterNama == null ? "" : filterNama.trim().toLowerCase();
        int nomor = 1;

        for (int i = 0; i < klinikMyVet.getJumlahPasien(); i++) {
            Pasien p = klinikMyVet.getPasienInt(i);
            if (!kataKunci.isEmpty() && !p.getNama().toLowerCase().contains(kataKunci)) {
                continue;
            }

            sb.append(nomor++).append(". Nama: ").append(p.getNama())
              .append(" | Jenis: ").append(p.getJenis())
              .append(" | Gender: ").append(p.getGender())
              .append(" | Keluhan: ").append(p.getKeluhan())
              .append(" | Umur: ").append(p.getUmur()).append(" bln")
              .append(" | Berat: ").append(p.getBerat()).append(" kg");

            if (p instanceof Mamalia) {
                sb.append(" | Tipe Bulu: ").append(((Mamalia) p).getTipeBulu()).append("\n");
            } else if (p instanceof Reptil) {
                sb.append(" | Tipe Habitat: ").append(((Reptil) p).getTipeHabitat()).append("\n");
            } else if (p instanceof Unggas) {
                sb.append(" | Tipe Terbang: ").append(((Unggas) p).getTipeTerbang()).append("\n");
            } else if (p instanceof Pisces) {
                sb.append(" | Tipe Air: ").append(((Pisces) p).getTipeAir()).append("\n");
            }
        }
        taDaftarPasien.setText(sb.toString());
        lblStatistik.setText("Nama: Pet Clinic - MyVet\nTotal Pasien : " + klinikMyVet.getJumlahPasien() + "\nTotal Owner : 4");
    }

    public static void main(String[] args) {
        launch(args);
    }
}