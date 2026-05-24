import java.util.Scanner;

/**
 * Entry point aplikasi Restoran Nusantara — Tugas Praktik 2.
 *
 * Alur utama:
 *   1. Inisialisasi semua komponen
 *   2. Serahkan kendali ke InputHandler untuk menjalankan menu utama
 *
 * Struktur file:
 *   Menu.java           -> Model: satu item menu
 *   MenuRepository.java -> Data Layer: CRUD data menu (menggunakan Array)
 *   ItemPesanan.java    -> Model: satu baris pesanan (menu + jumlah)
 *   Pesanan.java        -> Model: kumpulan item pesanan pelanggan
 *   KalkulatorHarga.java-> Business Logic: hitung harga, pajak, diskon
 *   Tampilan.java       -> Presentation: semua output ke layar
 *   InputHandler.java   -> Controller: loop menu, validasi input, navigasi
 *   Main.java           -> Entry Point: mengorkestrasi komponen
 */
public class Main {

    public static void main(String[] args) {
        Scanner        scanner    = new Scanner(System.in);
        MenuRepository repo       = new MenuRepository();
        KalkulatorHarga kalkulator = new KalkulatorHarga();
        InputHandler   handler    = new InputHandler(scanner, repo, kalkulator);

        handler.jalankanMenuUtama();

        scanner.close();
    }
}
