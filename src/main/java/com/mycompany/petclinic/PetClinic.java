package com.mycompany.petclinic;

import javafx.application.Application;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class PetClinic extends Application {

    private KlinikHewan klinikMyVet;
    private Stage primaryStage;
    private Scene sceneLogin;
    private Scene sceneDashboard;

    private Label lblPetugasAktif;
    private Label lblStatistik;
    private Label lblStatusBar;
    private TextArea taDaftarPasien;
    private TextField tfCari;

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
        primaryStage.setMinWidth(420);
        primaryStage.setMinHeight(320);
        primaryStage.centerOnScreen();

        primaryStage.setOnCloseRequest(event -> {
            klinikMyVet.simpanDataKeFile();
            System.out.println("Aplikasi ditutup. Data otomatis tersimpan.");
        });

        primaryStage.show();
    }

    private void inisialisasiDataAwal() {
        if (klinikMyVet.getJumlahPasien() == 0) {
            try {
                klinikMyVet.tambahPasien(new Mamalia("shasha", "anjing poodle", "betina", "flu ringan", 12, 4.5, "bulu kasar"));
                klinikMyVet.tambahPasien(new Reptil("dyo", "kura-kura darat", "jantan", "cakang sedikit retak", 24, 7.3, "terestrial"));
                klinikMyVet.tambahPasien(new Unggas("shone", "angsa putih", "jantan", "paruh tergores", 8, 2.4, "tidak bisa terbang"));
                klinikMyVet.tambahPasien(new Pisces("noe", "ikan arwana", "betina", "sirip terluka", 5, 0.9, "air tawar"));

                klinikMyVet.tambahOwner(new Owner("ow-1", "jennifer huh", "jennifer@unila.ac.id"));
                klinikMyVet.tambahOwner(new Owner("ow-2", "lee wonhee", "wonhee@unila.ac.id"));
                klinikMyVet.tambahOwner(new Owner("ow-3", "megan skiendiel", "megan@unila.ac.id"));
                klinikMyVet.tambahOwner(new Owner("ow-4", "yi hani", "hani@unila.ac.id"));

                klinikMyVet.simpanDataKeFile();
            } catch (Exception e) {}
        }
    }

    private Scene buatSceneLogin() {
        VBox rootLogin = new VBox(15);
        rootLogin.setPadding(new Insets(25));
        rootLogin.setAlignment(Pos.CENTER);
        rootLogin.setStyle("-fx-background-color: #f4f6f9;");

        Label lblJudul = new Label("PET CLINIC - MYVET");
        lblJudul.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #0f766e;");
        
        Label lblSubjudul = new Label("Silakan login menggunakan akun petugas (admin / 2487)");
        lblSubjudul.setStyle("-fx-font-size: 12px; -fx-text-fill: #555555;");

        GridPane gridForm = new GridPane();
        gridForm.setHgap(10);
        gridForm.setVgap(10);
        gridForm.setAlignment(Pos.CENTER);

        Label lblUser = new Label("Username:");
        TextField tfUsername = new TextField();
        tfUsername.setPromptText("Masukkan username...");
        tfUsername.setPrefWidth(210);

        Label lblPass = new Label("Password:");
        PasswordField pfPassword = new PasswordField();
        pfPassword.setPromptText("Masukkan password...");
        pfPassword.setPrefWidth(210);

        gridForm.add(lblUser, 0, 0);
        gridForm.add(tfUsername, 1, 0);
        gridForm.add(lblPass, 0, 1);
        gridForm.add(pfPassword, 1, 1);

        Label lblInfoLogin = new Label("Tips: Tekan Enter untuk masuk, atau ESC untuk reset form.");
        lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-text-fill: #666666;");

        Button btnLogin = new Button("Masuk");
        btnLogin.setStyle("-fx-background-color: #0d9488; -fx-text-fill: white; -fx-font-weight: bold;");
        btnLogin.setPrefWidth(100);

        Button btnReset = new Button("Reset");
        btnReset.setStyle("-fx-background-color: #e2e8f0; -fx-text-fill: #1e293b;");
        btnReset.setPrefWidth(100);

        HBox boxTombol = new HBox(10, btnLogin, btnReset);
        boxTombol.setAlignment(Pos.CENTER);

        rootLogin.getChildren().addAll(lblJudul, lblSubjudul, gridForm, boxTombol, lblInfoLogin);
        Scene scene = new Scene(rootLogin, 420, 300);

        Runnable aksiLogin = () -> {
            String user = tfUsername.getText().trim();
            String pass = pfPassword.getText();

            if (user.equalsIgnoreCase("admin") && pass.equals("2487")) {
                lblPetugasAktif.setText("Petugas: " + user);
                perbaruiTampilanPasien();
                lblStatusBar.setText("Berhasil login sebagai " + user + ".");

                primaryStage.setTitle("Pet Clinic Dashboard Utama");
                primaryStage.setScene(sceneDashboard);
                primaryStage.setResizable(true);
                primaryStage.setMinWidth(860);
                primaryStage.setMinHeight(560);
                primaryStage.centerOnScreen();

                tfUsername.clear();
                pfPassword.clear();
                lblInfoLogin.setText("Tips: Tekan Enter untuk masuk, atau ESC untuk reset form.");
                lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-text-fill: #666666;");
            } else {
                lblInfoLogin.setText("Login gagal! Gunakan username 'admin' dan password '2487'.");
                lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-text-fill: #dc2626;");
            }
        };

        btnLogin.setOnAction(event -> aksiLogin.run());
        pfPassword.setOnAction(event -> aksiLogin.run());
        btnReset.setOnAction(event -> {
            tfUsername.clear();
            pfPassword.clear();
            lblInfoLogin.setText("Form login telah dibersihkan.");
            lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-text-fill: #666666;");
        });

        btnLogin.setOnMouseEntered(event -> btnLogin.setStyle("-fx-background-color: #0f766e; -fx-text-fill: white; -fx-font-weight: bold;"));
        btnLogin.setOnMouseExited(event -> btnLogin.setStyle("-fx-background-color: #0d9488; -fx-text-fill: white; -fx-font-weight: bold;"));

        scene.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ESCAPE) {
                tfUsername.clear();
                pfPassword.clear();
                lblInfoLogin.setText("Shortcut [ESC] ditekan: Form direset.");
                lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-text-fill: #0284c7;");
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
        lblPetugasAktif.setStyle("-fx-text-fill: #e2e8f0; -fx-font-size: 13px;");

        Button btnLogout = new Button("Logout");
        btnLogout.setStyle("-fx-background-color: #ef4444; -fx-text-fill: white; -fx-font-weight: bold;");

        navbar.getChildren().addAll(lblAppTitle, spacer, lblPetugasAktif, btnLogout);
        rootDashboard.setTop(navbar);

        VBox sidebar = new VBox(12);
        sidebar.setPadding(new Insets(15));
        sidebar.setPrefWidth(210);
        sidebar.setStyle("-fx-background-color: #e9eef5; -fx-border-color: #cbd5e1; -fx-border-width: 0 1 0 0;");

        Label lblMenu = new Label("PANEL KONTROL");
        lblMenu.setStyle("-fx-font-weight: bold; -fx-text-fill: #0f766e;");

        lblStatistik = new Label();
        lblStatistik.setStyle("-fx-font-size: 12px; -fx-text-fill: #334155;");

        Button btnSimpanFile = new Button("Simpan Data (.dat)");
        btnSimpanFile.setMaxWidth(Double.MAX_VALUE);
        
        Button btnRefresh = new Button("Muat Ulang Daftar");
        btnRefresh.setMaxWidth(Double.MAX_VALUE);

        Label lblHintMouse = new Label("Tip: Klik ganda area daftar pasien untuk refresh cepat.");
        lblHintMouse.setWrapText(true);
        lblHintMouse.setStyle("-fx-font-size: 11px; -fx-text-fill: #64748b;");

        sidebar.getChildren().addAll(lblMenu, lblStatistik, btnSimpanFile, btnRefresh, lblHintMouse);
        rootDashboard.setLeft(sidebar);

        VBox kontenUtama = new VBox(12);
        kontenUtama.setPadding(new Insets(15));

        Label lblFormHeader = new Label("Tambah Pasien Baru");
        lblFormHeader.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #0f766e;");

        GridPane gridPasien = new GridPane();
        gridPasien.setHgap(10);
        gridPasien.setVgap(8);

        ComboBox<String> cbJenis = new ComboBox<>();
        cbJenis.getItems().addAll("Mamalia", "Reptil", "Unggas", "Pisces");
        cbJenis.setValue("Mamalia");
        cbJenis.setPrefWidth(220);

        TextField tfNama = new TextField();
        tfNama.setPromptText("Contoh: Shasha");
        tfNama.setPrefWidth(220);

        TextField tfSpesies = new TextField();
        tfSpesies.setPromptText("Contoh: Anjing Poodle");

        TextField tfGender = new TextField();
        tfGender.setPromptText("Contoh: Betina / Jantan");

        TextField tfKeluhan = new TextField();
        tfKeluhan.setPromptText("Contoh: Flu ringan");

        TextField tfUmur = new TextField();
        tfUmur.setPromptText("Contoh: 12 (bulan)");

        TextField tfBerat = new TextField();
        tfBerat.setPromptText("Contoh: 4.5 (kg)");

        Label lblKhusus = new Label("Tipe Bulu:");
        TextField tfKhusus = new TextField();
        tfKhusus.setPromptText("bulu halus / kasar / duri");

        Button btnTambah = new Button("Tambah Pasien");
        btnTambah.setStyle("-fx-background-color: #16a34a; -fx-text-fill: white; -fx-font-weight: bold;");

        gridPasien.add(new Label("Kategori Hewan:"), 0, 0);
        gridPasien.add(cbJenis, 1, 0);
        gridPasien.add(new Label("Nama Pasien:"), 0, 1);
        gridPasien.add(tfNama, 1, 1);
        gridPasien.add(new Label("Jenis Spesies:"), 0, 2);
        gridPasien.add(tfSpesies, 1, 2);
        gridPasien.add(new Label("Gender:"), 0, 3);
        gridPasien.add(tfGender, 1, 3);
        gridPasien.add(new Label("Keluhan Utama:"), 0, 4);
        gridPasien.add(tfKeluhan, 1, 4);
        gridPasien.add(new Label("Umur (Bulan):"), 0, 5);
        gridPasien.add(tfUmur, 1, 5);
        gridPasien.add(new Label("Berat (Kg):"), 0, 6);
        gridPasien.add(tfBerat, 1, 6);
        gridPasien.add(lblKhusus, 0, 7);
        gridPasien.add(tfKhusus, 1, 7);
        gridPasien.add(btnTambah, 1, 8);

        HBox barCari = new HBox(10);
        barCari.setAlignment(Pos.CENTER_LEFT);
        
        tfCari = new TextField();
        tfCari.setPromptText("Ketik nama pasien untuk filter...");
        HBox.setHgrow(tfCari, Priority.ALWAYS);
        barCari.getChildren().addAll(new Label("Cari Pasien:"), tfCari);

        taDaftarPasien = new TextArea();
        taDaftarPasien.setEditable(false);
        taDaftarPasien.setPrefRowCount(8);
        taDaftarPasien.setStyle("-fx-font-family: 'Monospaced'; -fx-font-size: 12px;");

        kontenUtama.getChildren().addAll(lblFormHeader, gridPasien, barCari, taDaftarPasien);

        ScrollPane scrollPane = new ScrollPane(kontenUtama);
        scrollPane.setFitToWidth(true);
        rootDashboard.setCenter(scrollPane);

        HBox statusBar = new HBox();
        statusBar.setPadding(new Insets(8, 15, 8, 15));
        statusBar.setStyle("-fx-background-color: #f1f5f9; -fx-border-color: #cbd5e1; -fx-border-width: 1 0 0 0;");

        lblStatusBar = new Label("Siap digunakan.");
        lblStatusBar.setStyle("-fx-font-size: 12px; -fx-text-fill: #334155;");
        statusBar.getChildren().add(lblStatusBar);

        rootDashboard.setBottom(statusBar);

        cbJenis.setOnAction(event -> {
            String kategori = cbJenis.getValue();
            if ("Mamalia".equals(kategori)) {
                lblKhusus.setText("Tipe Bulu:");
                tfKhusus.setPromptText("bulu halus / kasar / duri");
            } else if ("Reptil".equals(kategori)) {
                lblKhusus.setText("Tipe Habitat:");
                tfKhusus.setPromptText("terestrial / arboreal / akuatik");
            } else if ("Unggas".equals(kategori)) {
                lblKhusus.setText("Tipe Terbang:");
                tfKhusus.setPromptText("terbang tinggi / rendah / tidak bisa");
            } else {
                lblKhusus.setText("Tipe Air:");
                tfKhusus.setPromptText("air tawar / laut / payau");
            }
        });

        btnTambah.setOnAction(event -> {
            try {
                String kategori = cbJenis.getValue();
                String nama = tfNama.getText().trim();
                String spesies = tfSpesies.getText().trim();
                String gender = tfGender.getText().trim();
                String keluhan = tfKeluhan.getText().trim();
                int umur = Integer.parseInt(tfUmur.getText().trim());
                double berat = Double.parseDouble(tfBerat.getText().trim());
                String khusus = tfKhusus.getText().trim();

                if (nama.isEmpty() || spesies.isEmpty() || gender.isEmpty() || keluhan.isEmpty() || khusus.isEmpty()) {
                    lblStatusBar.setText("Gagal: Semua kolom wajib diisi secara lengkap!");
                    return;
                }

                if ("Mamalia".equals(kategori)) {
                    klinikMyVet.tambahPasien(new Mamalia(nama, spesies, gender, keluhan, umur, berat, khusus));
                } else if ("Reptil".equals(kategori)) {
                    klinikMyVet.tambahPasien(new Reptil(nama, spesies, gender, keluhan, umur, berat, khusus));
                } else if ("Unggas".equals(kategori)) {
                    klinikMyVet.tambahPasien(new Unggas(nama, spesies, gender, keluhan, umur, berat, khusus));
                } else {
                    klinikMyVet.tambahPasien(new Pisces(nama, spesies, gender, keluhan, umur, berat, khusus));
                }

                tfNama.clear();
                tfSpesies.clear();
                tfGender.clear();
                tfKeluhan.clear();
                tfUmur.clear();
                tfBerat.clear();
                tfKhusus.clear();
                perbaruiTampilanPasien();
                lblStatusBar.setText("Sukses: Pasien \"" + nama + "\" berhasil ditambahkan.");
            } catch (NumberFormatException e) {
                lblStatusBar.setText("Error: Umur (bilangan bulat) dan Berat (desimal) harus berupa angka!");
            } catch (Exception e) {
                lblStatusBar.setText("Error: " + e.getMessage());
            }
        });

        btnSimpanFile.setOnAction(event -> {
            klinikMyVet.simpanDataKeFile();
            lblStatusBar.setText("Data pasien & owner berhasil disimpan ke file.");
        });

        btnRefresh.setOnAction(event -> {
            tfCari.clear();
            perbaruiTampilanPasien();
            lblStatusBar.setText("Daftar pasien berhasil dimuat ulang.");
        });

        btnLogout.setOnAction(event -> {
            klinikMyVet.simpanDataKeFile();
            primaryStage.setTitle("Pet Clinic Login Petugas");
            primaryStage.setScene(sceneLogin);
            primaryStage.setResizable(false);
            primaryStage.setMinWidth(420);
            primaryStage.setMinHeight(320);
            primaryStage.setWidth(420);
            primaryStage.setHeight(330);
            primaryStage.centerOnScreen();
        });

        tfCari.setOnKeyReleased(event -> {
            String kataKunci = tfCari.getText().trim().toLowerCase();
            StringBuilder sb = new StringBuilder();
            int nomor = 1;
            for (Pasien p : klinikMyVet.getDaftarPasien()) {
                if (!kataKunci.isEmpty() && !p.getNama().toLowerCase().contains(kataKunci)) {
                    continue;
                }
                String infoKhusus = "";
                if (p instanceof Mamalia) {
                    infoKhusus = " | Tipe Bulu: " + ((Mamalia) p).getTipeBulu();
                } else if (p instanceof Reptil) {
                    infoKhusus = " | Tipe Habitat: " + ((Reptil) p).getTipeHabitat();
                } else if (p instanceof Unggas) {
                    infoKhusus = " | Tipe Terbang: " + ((Unggas) p).getTipeTerbang();
                } else if (p instanceof Pisces) {
                    infoKhusus = " | Tipe Air: " + ((Pisces) p).getTipeAir();
                }

                sb.append(nomor++).append(". Nama: ").append(p.getNama())
                  .append(" | Jenis: ").append(p.getJenis())
                  .append(" | Gender: ").append(p.getGender())
                  .append(" | Keluhan: ").append(p.getKeluhan())
                  .append(" | Umur: ").append(p.getUmur()).append(" bln")
                  .append(" | Berat: ").append(p.getBerat()).append(" kg")
                  .append(infoKhusus).append("\n");
            }
            taDaftarPasien.setText(sb.toString());
            lblStatusBar.setText("Filter pencarian aktif: \"" + kataKunci + "\"");
        });

        taDaftarPasien.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) {
                tfCari.clear();
                perbaruiTampilanPasien();
                lblStatusBar.setText("Double-click terdeteksi: Daftar pasien disegarkan.");
            }
        });

        return new Scene(rootDashboard, 860, 560);
    }

    private void perbaruiTampilanPasien() {
        StringBuilder sb = new StringBuilder();
        int nomor = 1;
        for (Pasien p : klinikMyVet.getDaftarPasien()) {
            String infoKhusus = "";
            if (p instanceof Mamalia) {
                infoKhusus = " | Tipe Bulu: " + ((Mamalia) p).getTipeBulu();
            } else if (p instanceof Reptil) {
                infoKhusus = " | Tipe Habitat: " + ((Reptil) p).getTipeHabitat();
            } else if (p instanceof Unggas) {
                infoKhusus = " | Tipe Terbang: " + ((Unggas) p).getTipeTerbang();
            } else if (p instanceof Pisces) {
                infoKhusus = " | Tipe Air: " + ((Pisces) p).getTipeAir();
            }

            sb.append(nomor++).append(". Nama: ").append(p.getNama())
              .append(" | Jenis: ").append(p.getJenis())
              .append(" | Gender: ").append(p.getGender())
              .append(" | Keluhan: ").append(p.getKeluhan())
              .append(" | Umur: ").append(p.getUmur()).append(" bln")
              .append(" | Berat: ").append(p.getBerat()).append(" kg")
              .append(infoKhusus).append("\n");
        }
        taDaftarPasien.setText(sb.toString());
        lblStatistik.setText(
            "Nama: " + klinikMyVet.getNamaKlinik() + "\n" +
            "Total Pasien : " + klinikMyVet.getJumlahPasien() + "\n" +
            "Total Owner  : " + klinikMyVet.getJumlahOwner()
        );
    }

    public static void main(String[] args) {
        launch(args);
    }
}