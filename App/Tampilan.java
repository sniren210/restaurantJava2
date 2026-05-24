/**
 * Menangani seluruh tampilan ke layar (Presentation Layer).
 * Tidak ada logika bisnis di sini — hanya mencetak.
 */
public class Tampilan {

    // =========================================================
    //  Konstanta Garis
    // =========================================================
    private static final String GARIS_TEBAL = "+========================================================+";
    private static final String GARIS_TIPIS = "+--------------------------------------------------------+";
    private static final String GARIS_DALAM = "|  -------------------------------------------------------  |";
    private static final String GARIS_EQUAL = "|  =======================================================  |";

    // =========================================================
    //  Sambutan
    // =========================================================
    public static void cetakSambutan() {
        System.out.println();
        System.out.println(GARIS_TEBAL);
        System.out.println("|       SELAMAT DATANG DI RESTORAN NUSANTARA            |");
        System.out.println("|        Jl. Merdeka No. 17, Bandung 40111              |");
        System.out.println("|             Telp: (022) 1234-5678                     |");
        System.out.println(GARIS_TEBAL);
    }

    // =========================================================
    //  Menu Utama
    // =========================================================
    public static void cetakMenuUtama() {
        System.out.println();
        System.out.println(GARIS_TEBAL);
        System.out.println("|                    MENU UTAMA                         |");
        System.out.println(GARIS_TIPIS);
        System.out.println("|  1. Pemesanan Pelanggan                                |");
        System.out.println("|  2. Manajemen Menu (Pemilik)                           |");
        System.out.println("|  0. Keluar Aplikasi                                    |");
        System.out.println(GARIS_TEBAL);
        System.out.print("Pilihan Anda: ");
    }

    // =========================================================
    //  Menu Manajemen
    // =========================================================
    public static void cetakMenuManajemen() {
        System.out.println();
        System.out.println(GARIS_TEBAL);
        System.out.println("|                 MANAJEMEN MENU RESTORAN               |");
        System.out.println(GARIS_TIPIS);
        System.out.println("|  1. Tambah Menu Baru                                   |");
        System.out.println("|  2. Ubah Harga Menu                                    |");
        System.out.println("|  3. Hapus Menu                                         |");
        System.out.println("|  0. Kembali ke Menu Utama                              |");
        System.out.println(GARIS_TEBAL);
        System.out.print("Pilihan Anda: ");
    }

    // =========================================================
    //  Daftar Menu Restoran
    // =========================================================

    /**
     * Mencetak daftar menu dikelompokkan per kategori.
     * Nomor urut bersifat global (1 s.d. jumlahMenu) untuk kemudahan input.
     */
    public static void cetakDaftarMenu(MenuRepository repo) {
        System.out.println();
        System.out.println(GARIS_TEBAL);
        System.out.println("|                    DAFTAR MENU                        |");
        System.out.println(GARIS_TEBAL);

        // --- Makanan ---
        System.out.println("|  *** MAKANAN ***                                       |");
        System.out.printf("|  %-4s %-26s %-18s  |%n", "No.", "Nama Menu", "Harga");
        System.out.println(GARIS_DALAM);

        int nomor = 1;
        for (int i = 0; i < repo.getJumlahMenu(); i++) {
            if (repo.getMenu(i).isMakanan()) {
                System.out.printf("|  %-4d %-26s Rp %,12.0f  |%n",
                        nomor, repo.getMenu(i).getNama(), repo.getMenu(i).getHarga());
            }
            nomor++;
        }

        System.out.println(GARIS_TIPIS);

        // --- Minuman ---
        System.out.println("|  *** MINUMAN ***                                       |");
        System.out.printf("|  %-4s %-26s %-18s  |%n", "No.", "Nama Menu", "Harga");
        System.out.println(GARIS_DALAM);

        nomor = 1;
        for (int i = 0; i < repo.getJumlahMenu(); i++) {
            if (repo.getMenu(i).isMinuman()) {
                System.out.printf("|  %-4d %-26s Rp %,12.0f  |%n",
                        nomor, repo.getMenu(i).getNama(), repo.getMenu(i).getHarga());
            }
            nomor++;
        }

        System.out.println(GARIS_TEBAL);
    }

    /**
     * Mencetak daftar menu dengan nomor urut global (untuk manajemen menu).
     * Nomor ini digunakan saat pemilik memilih item yang akan diubah/hapus.
     */
    public static void cetakDaftarMenuBernomor(MenuRepository repo) {
        System.out.println();
        System.out.println(GARIS_TEBAL);
        System.out.println("|              DAFTAR MENU (Nomor Global)                |");
        System.out.println(GARIS_TEBAL);

        // --- Makanan ---
        System.out.println("|  *** MAKANAN ***                                       |");
        System.out.printf("|  %-4s %-26s %-18s  |%n", "No.", "Nama Menu", "Harga");
        System.out.println(GARIS_DALAM);
        for (int i = 0; i < repo.getJumlahMenu(); i++) {
            if (repo.getMenu(i).isMakanan()) {
                System.out.printf("|  %-4d %-26s Rp %,12.0f  |%n",
                        i + 1, repo.getMenu(i).getNama(), repo.getMenu(i).getHarga());
            }
        }

        System.out.println(GARIS_TIPIS);

        // --- Minuman ---
        System.out.println("|  *** MINUMAN ***                                       |");
        System.out.printf("|  %-4s %-26s %-18s  |%n", "No.", "Nama Menu", "Harga");
        System.out.println(GARIS_DALAM);
        for (int i = 0; i < repo.getJumlahMenu(); i++) {
            if (repo.getMenu(i).isMinuman()) {
                System.out.printf("|  %-4d %-26s Rp %,12.0f  |%n",
                        i + 1, repo.getMenu(i).getNama(), repo.getMenu(i).getHarga());
            }
        }

        System.out.println(GARIS_TEBAL);
    }

    // =========================================================
    //  Struk Pesanan
    // =========================================================

    /** Mencetak struk pesanan lengkap. */
    public static void cetakStruk(Pesanan pesanan, KalkulatorHarga kalkulator) {
        if (pesanan.isEmpty()) {
            System.out.println("\n  [INFO] Tidak ada pesanan. Kembali ke menu utama.");
            return;
        }

        // Header
        System.out.println();
        System.out.println(GARIS_TEBAL);
        System.out.println("|              RESTORAN NUSANTARA                        |");
        System.out.println("|        Jl. Merdeka No. 17, Bandung 40111              |");
        System.out.println("|             Telp: (022) 1234-5678                     |");
        System.out.println(GARIS_TIPIS);
        System.out.println("|                    STRUK PESANAN                      |");
        System.out.println(GARIS_TIPIS);
        System.out.printf("|  %-22s %5s %10s %11s  |%n", "Item", "Qty", "Harga", "Total");
        System.out.println(GARIS_DALAM);

        // Detail item (for loop)
        for (int i = 0; i < pesanan.getJumlahItem(); i++) {
            ItemPesanan item = pesanan.getItem(i);
            System.out.printf("|  %-22s %5d %,10.0f %,11.0f  |%n",
                    item.getMenu().getNama(),
                    item.getJumlah(),
                    item.getMenu().getHarga(),
                    item.getTotalHarga());
        }

        // Subtotal
        System.out.println(GARIS_DALAM);
        System.out.printf("|  %-42s Rp %,9.0f  |%n", "Subtotal", kalkulator.getSubtotal());

        // Diskon 10%
        if (kalkulator.isDiskonAktif()) {
            System.out.println("|                                                        |");
            System.out.println("|  ** SELAMAT! Anda mendapat DISKON 10%!            **  |");
            System.out.println("|     (Total pesanan melebihi Rp 100.000)               |");
            System.out.printf("|  %-42s Rp %,9.0f  |%n", "Diskon 10%", -kalkulator.getNilaiDiskon());
        }

        // Promo B1G1
        if (kalkulator.isPromoAktif()) {
            System.out.println("|                                                        |");
            System.out.println("|  ** PROMO: Beli 1 Gratis 1 untuk Minuman!         **  |");
            System.out.printf("|     %-51s  |%n", "(" + kalkulator.getNamaMenuPromo() + " GRATIS!)");
            System.out.printf("|  %-42s Rp %,9.0f  |%n", "Promo Minuman Gratis", -kalkulator.getNilaiPromo());
        }

        // Pajak & Pelayanan
        System.out.println(GARIS_DALAM);
        System.out.printf("|  %-42s Rp %,9.0f  |%n",
                "Subtotal setelah diskon", kalkulator.getSubtotalSetelahDiskon());
        System.out.printf("|  %-42s Rp %,9.0f  |%n", "Pajak (10%)", kalkulator.getBiayaPajak());
        System.out.printf("|  %-42s Rp %,9.0f  |%n", "Biaya Pelayanan (flat)", KalkulatorHarga.BIAYA_PELAYANAN);
        System.out.println(GARIS_EQUAL);
        System.out.printf("|  %-42s Rp %,9.0f  |%n", "TOTAL YANG HARUS DIBAYAR", kalkulator.getGrandTotal());
        System.out.println(GARIS_TEBAL);
        System.out.println("|      Terima kasih telah berkunjung ke restoran kami!   |");
        System.out.println("|          Selamat menikmati hidangan Anda.              |");
        System.out.println(GARIS_TEBAL);
    }

    // =========================================================
    //  Pesan Status
    // =========================================================
    public static void cetakOK(String pesan)    { System.out.println("  [OK]    " + pesan); }
    public static void cetakError(String pesan) { System.out.println("  [ERROR] " + pesan); }
    public static void cetakInfo(String pesan)  { System.out.println("  [INFO]  " + pesan); }
}
