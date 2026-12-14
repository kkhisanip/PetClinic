# PetClinic - Aplikasi Manajemen Klinik Hewan (JavaFX MVC)

Aplikasi desktop berbasis JavaFX untuk mengelola data pasien hewan (`Mamalia`, `Reptil`, `Unggas`, `Pisces`), registrasi pemilik (`Owner`), serta pencatatan transaksi perawatan dengan penerapan prinsip 
**Separation of Concerns (SoC)**, arsitektur **Model-View-Controller (MVC)**, dan penyimpanan persisten berbasis **File I/O** (`data_petclinic.dat` dan `log_transaksi.txt`).

## Arsitektur Paket (MVC)

* `com.mycompany.petclinic`: 
Bootstrapper aplikasi (`Launcher` dan `PetClinic`) untuk inisialisasi data awal, pemuatan tampilan FXML, *dependency injection* ke controller, serta pendaftaran *shortcut* (`Ctrl+S` dan `ESC`).
* `com.mycompany.petclinic.model`: 
Entitas domain (`Pasien`, `Mamalia`, `Reptil`, `Unggas`, `Pisces`, `Owner`, `RuangPeriksa`), antarmuka (`TindakanLanjut`), *custom exception* (`PasienTidakDitemukanException`), layanan transaksi (`TransaksiPerawatan`), serta pengelola data dan File I/O (`KlinikHewan`).
* `com.mycompany.petclinic.view`: 
Utilitas dialog UI (`DialogHelper`) serta tata letak deklaratif FXML pada `src/main/resources/fxml/` (`LoginView.fxml` dan `DashboardView.fxml`).
* `com.mycompany.petclinic.controller`: 
Pengendali interaksi pengguna, validasi form, dan sinkronisasi tampilan (`LoginController` dan `DashboardController`).
* `com.mycompany.petclinic.test`: 
Pengujian unit dan integrasi lapisan model (`ModelTest`) tanpa menjalankan antarmuka grafis.

## Aturan & Validasi Utama

* **Rentang Berat Pasien**: `0.1 kg` hingga `150.0 kg` pada konstruktor/validasi `Pasien`.
* **Format ID Owner**: Mengikuti pola `ow-<angka>` (contoh: `ow-1`, `ow-5`) dan bersifat unik di sistem.
* **Persistensi Data**: Serialisasi objek ke berkas `.dat` dan pencatatan riwayat transaksi ke berkas teks `.txt`.

## Prasyarat Sistem

* Java Development Kit (JDK) 21 atau sesuai konfigurasi `pom.xml`
* JavaFX 21 (dikelola melalui Maven)
* Apache Maven / IDE (NetBeans, IntelliJ IDEA, atau VS Code)

## Cara Menjalankan Aplikasi & Pengujian

1. Jalankan aplikasi JavaFX menggunakan Maven:

   ```bash
   mvn clean javafx:run