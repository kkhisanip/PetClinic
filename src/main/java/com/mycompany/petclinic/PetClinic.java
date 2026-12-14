package com.mycompany.petclinic;

import com.mycompany.petclinic.controller.DashboardController;
import com.mycompany.petclinic.controller.LoginController;
import com.mycompany.petclinic.model.KlinikHewan;
import com.mycompany.petclinic.model.Mamalia;
import com.mycompany.petclinic.model.Owner;
import com.mycompany.petclinic.model.Pisces;
import com.mycompany.petclinic.model.Reptil;
import com.mycompany.petclinic.model.Unggas;
import com.mycompany.petclinic.view.DialogHelper;
import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

/**
 * Kelas utama aplikasi JavaFX {@code PetClinic} yang menginisialisasi data awal,
 * memuat tampilan FXML, serta mengelola navigasi antara halaman login dan dashboard.
 *
 * @author Tim PetClinic MyVet
 * @version 2.0
 */
public class PetClinic extends Application {

    private static final String JUDUL_APLIKASI = "PetClinic - MyVet (JavaFX FXML)";
    private static final String NAMA_KLINIK_DEFAULT = "Klinik Hewan MyVet";
    private static final String PATH_LOGIN_FXML = "/fxml/LoginView.fxml";
    private static final String PATH_DASHBOARD_FXML = "/fxml/DashboardView.fxml";
    private static final int LEBAR_LOGIN = 420;
    private static final int TINGGI_LOGIN = 300;
    private static final int LEBAR_DASHBOARD = 980;
    private static final int TINGGI_DASHBOARD = 680;

    private Stage primaryStage;
    private KlinikHewan klinikMyVet;

    /**
     * Menginisialisasi objek model klinik, memuat data tersimpan bila ada,
     * atau mengisi data bawaan pada sesi pertama.
     */
    @Override
    public void init() {
        klinikMyVet = new KlinikHewan(NAMA_KLINIK_DEFAULT);
        try {
            klinikMyVet.muatDataDariFile();
            if (klinikMyVet.getDaftarPasien().isEmpty() && klinikMyVet.getDaftarOwner().isEmpty()) {
                isiDataAwal();
            }
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Peringatan saat memuat data awal: " + e.getMessage());
            isiDataAwal();
        }
        klinikMyVet.bukaKlinik();
    }

    /**
     * Menampilkan jendela utama dan mengarahkan pengguna ke halaman login.
     *
     * @param stage stage utama aplikasi JavaFX
     */
    @Override
    public void start(Stage stage) {
        this.primaryStage = stage;
        this.primaryStage.setTitle(JUDUL_APLIKASI);
        tampilkanHalamanLogin();
        this.primaryStage.show();
    }

    private void tampilkanHalamanLogin() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(PATH_LOGIN_FXML));
            Parent root = loader.load();

            LoginController controller = loader.getController();
            controller.setOnLoginSuccess(this::tampilkanHalamanDashboard);

            Scene scene = new Scene(root, LEBAR_LOGIN, TINGGI_LOGIN);
            scene.addEventFilter(KeyEvent.KEY_PRESSED, event -> {
                if (event.getCode() == KeyCode.ESCAPE) {
                    controller.handleShortcutReset();
                }
            });

            primaryStage.setScene(scene);
            primaryStage.centerOnScreen();
        } catch (IOException e) {
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Kesalahan FXML",
                    "Gagal memuat halaman LoginView.fxml", e.getMessage());
        }
    }

    private void tampilkanHalamanDashboard(String namaPetugas) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(PATH_DASHBOARD_FXML));
            Parent root = loader.load();

            DashboardController controller = loader.getController();
            controller.initData(klinikMyVet, namaPetugas, this::tampilkanHalamanLogin);

            Scene scene = new Scene(root, LEBAR_DASHBOARD, TINGGI_DASHBOARD);
            KeyCombination saveShortcut = new KeyCodeCombination(KeyCode.S, KeyCombination.CONTROL_DOWN);
            scene.getAccelerators().put(saveShortcut, controller::handleSimpanData);

            primaryStage.setScene(scene);
            primaryStage.centerOnScreen();
        } catch (IOException e) {
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Kesalahan FXML",
                    "Gagal memuat halaman DashboardView.fxml", e.getMessage());
        }
    }

    private void isiDataAwal() {
        klinikMyVet.tambahOwner(new Owner("ow-1", "lee wonhee", "wonhyungi@gmail.com"));
        klinikMyVet.tambahOwner(new Owner("ow-2", "megan skiendiel", "mgnl@gmail.com"));
        klinikMyVet.tambahOwner(new Owner("ow-3", "yihani shaw", "hanie@gmail.com"));

        Mamalia m1 = new Mamalia("Mochi", "Kucing Persia", "Betina", "Nafsu makan turun", 14, 3.8, "bulu halus");
        m1.setKategori("Mamalia");

        Reptil r1 = new Reptil("Iguana Hijau", "Iguana", "Jantan", "Kulit kering", 24, 1.9, "arboreal");
        r1.setKategori("Reptil");

        Unggas u1 = new Unggas("Kiko", "Burung Parkit", "Jantan", "Sayap lemas", 9, 0.2, "terbang pendek");
        u1.setKategori("Unggas");

        Pisces p1 = new Pisces("Nemo", "Ikan Koi", "Betina", "Berenang miring", 10, 0.8, "air tawar");
        p1.setKategori("Pisces");

        klinikMyVet.tambahPasien(m1);
        klinikMyVet.tambahPasien(r1);
        klinikMyVet.tambahPasien(u1);
        klinikMyVet.tambahPasien(p1);
    }

    /**
     * Titik masuk standar aplikasi JavaFX.
     *
     * @param args argumen baris perintah
     */
    public static void main(String[] args) {
        launch(args);
    }
}