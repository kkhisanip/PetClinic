package com.mycompany.petclinic.controller;

import java.util.function.Consumer;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

/**
 * Mengatur interaksi halaman login petugas pada {@code LoginView.fxml}
 * dan meneruskan status autentikasi ke lapisan aplikasi utama.
 *
 * @author Tim PetClinic MyVet
 * @version 2.0
 */
public class LoginController {

    private static final String USERNAME_PETUGAS = "admin";
    private static final String PASSWORD_PETUGAS = "2487";
    private static final String STYLE_BTN_NORMAL =
            "-fx-background-color: #0d9488; -fx-text-fill: white; -fx-font-weight: bold;";
    private static final String STYLE_BTN_HOVER =
            "-fx-background-color: #0f766e; -fx-text-fill: white; -fx-font-weight: bold;";
    private static final String STYLE_INFO_DEFAULT =
            "-fx-font-size: 11px; -fx-text-fill: #666666;";
    private static final String STYLE_INFO_ERROR =
            "-fx-font-size: 11px; -fx-text-fill: #dc2626;";
    private static final String STYLE_INFO_SHORTCUT =
            "-fx-font-size: 11px; -fx-text-fill: #0284c7;";

    @FXML private TextField tfUsername;
    @FXML private PasswordField pfPassword;
    @FXML private Button btnLogin;
    @FXML private Label lblInfoLogin;

    private Consumer<String> onLoginSuccess;

    /**
     * Menginisialisasi efek hover pada tombol masuk setelah komponen FXML dimuat.
     */
    @FXML
    public void initialize() {
        btnLogin.setOnMouseEntered(event -> btnLogin.setStyle(STYLE_BTN_HOVER));
        btnLogin.setOnMouseExited(event -> btnLogin.setStyle(STYLE_BTN_NORMAL));
    }

    /**
     * Mendaftarkan callback yang dijalankan ketika kredensial login valid.
     *
     * @param onLoginSuccess callback penerima nama username petugas aktif
     */
    public void setOnLoginSuccess(Consumer<String> onLoginSuccess) {
        this.onLoginSuccess = onLoginSuccess;
    }

    /**
     * Memvalidasi kredensial petugas dan memicu perpindahan ke dashboard.
     */
    @FXML
    private void handleLogin() {
        String user = tfUsername.getText().trim();
        String pass = pfPassword.getText();

        if (user.equalsIgnoreCase(USERNAME_PETUGAS) && pass.equals(PASSWORD_PETUGAS)) {
            bersihkanField("Tips: Tekan Enter untuk masuk, atau ESC untuk reset form.", STYLE_INFO_DEFAULT);
            if (onLoginSuccess != null) {
                onLoginSuccess.accept(user);
            }
        } else {
            lblInfoLogin.setText("Login gagal! Gunakan username 'admin' dan password '2487'.");
            lblInfoLogin.setStyle(STYLE_INFO_ERROR);
        }
    }

    /**
     * Membersihkan input form login melalui tombol reset.
     */
    @FXML
    private void handleReset() {
        bersihkanField("Form login telah dibersihkan.", STYLE_INFO_DEFAULT);
    }

    /**
     * Membersihkan input form login ketika shortcut ESC ditekan.
     */
    public void handleShortcutReset() {
        bersihkanField("Shortcut [ESC] ditekan: Form direset.", STYLE_INFO_SHORTCUT);
    }

    private void bersihkanField(String pesanInfo, String styleInfo) {
        tfUsername.clear();
        pfPassword.clear();
        lblInfoLogin.setText(pesanInfo);
        lblInfoLogin.setStyle(styleInfo);
    }
}