import java.util.Scanner;

/**
 * Menangani seluruh input dari pengguna (Controller Layer).
 * Bertanggung jawab: membaca, memvalidasi, dan mendelegasikan ke layer lain.
 *
 * Menggunakan berbagai struktur pengulangan sesuai ketentuan tugas:
 *   - while   : loop utama menu dan input pesanan
 *   - for     : menampilkan daftar menu
 *   - do-while: memaksa input valid sebelum lanjut
 */
public class InputHandler {

    // =========================================================
    //  Atribut
    // =========================================================
    private final Scanner        scanner;
    private final MenuRepository repo;
    private final KalkulatorHarga kalkulator;

    // =========================================================
    //  Constructor
    // =========================================================
    public InputHandler(Scanner scanner, MenuRepository repo, KalkulatorHarga kalkulator) {
        this.scanner    = scanner;
        this.repo       = repo;
        this.kalkulator = kalkulator;
    }

    // =========================================================
    //  Menu Utama
    // =========================================================

    /** Menjalankan loop menu utama hingga pengguna memilih keluar. */
    public void jalankanMenuUtama() {
        Tampilan.cetakSambutan();

        boolean jalan = true;
        while (jalan) {
            Tampilan.cetakMenuUtama();
            String pilihan = scanner.nextLine().trim();

            switch (pilihan) {
                case "1":
                    alurPemesanan();
                    break;
                case "2":
                    alurManajemenMenu();
                    break;
                case "0":
                    System.out.println("\n  Terima kasih! Sampai jumpa kembali.");
                    jalan = false;
                    break;
                default:
                    Tampilan.cetakError("Pilihan tidak valid. Masukkan 0, 1, atau 2.");
            }
        }
    }

    // =========================================================
    //  Alur Pemesanan Pelanggan
    // =========================================================

    /** Mengelola seluruh alur pemesanan: tampil menu → input → struk. */
    private void alurPemesanan() {
        Tampilan.cetakDaftarMenu(repo);

        System.out.println();
        System.out.println("+========================================================+");
        System.out.println("|                    INPUT PESANAN                       |");
        System.out.println("|  Ketik nama menu lalu tekan Enter untuk memesan.       |");
        System.out.println("|  Ketik 'selesai' untuk menyelesaikan pemesanan.        |");
        System.out.println("+========================================================+");

        Pesanan pesanan = new Pesanan();

        // while loop — terus terima input sampai 'selesai'
        boolean pesan = true;
        while (pesan) {
            System.out.print("\nNama menu (atau 'selesai'): ");
            String inputNama = scanner.nextLine().trim();

            if (inputNama.equalsIgnoreCase("selesai")) {
                pesan = false;
                continue;
            }

            // Validasi: nama menu harus ada di daftar
            Menu menu = repo.cariByNama(inputNama);
            if (menu == null) {
                Tampilan.cetakError("Menu '" + inputNama + "' tidak ditemukan. Coba lagi.");
                continue;   // kembali ke awal while, minta input ulang
            }

            // Jumlah — do-while agar minimal 1 kali ditanya
            int jumlah = 0;
            do {
                System.out.print("Jumlah porsi: ");
                String inputJumlah = scanner.nextLine().trim();
                try {
                    jumlah = Integer.parseInt(inputJumlah);
                    if (jumlah <= 0) {
                        Tampilan.cetakError("Jumlah harus lebih dari 0.");
                        jumlah = 0; // reset agar loop ulang
                    }
                } catch (NumberFormatException e) {
                    Tampilan.cetakError("Jumlah harus berupa angka.");
                }
            } while (jumlah <= 0);

            pesanan.tambahItem(menu, jumlah);
            Tampilan.cetakOK(menu.getNama() + " x" + jumlah + " ditambahkan ke pesanan.");
        }

        // Hitung dan cetak struk
        kalkulator.hitung(pesanan);
        Tampilan.cetakStruk(pesanan, kalkulator);
    }

    // =========================================================
    //  Alur Manajemen Menu (Pemilik)
    // =========================================================

    /** Mengelola loop menu manajemen. */
    private void alurManajemenMenu() {
        boolean jalan = true;
        while (jalan) {
            Tampilan.cetakMenuManajemen();
            String pilihan = scanner.nextLine().trim();

            switch (pilihan) {
                case "1":
                    tambahMenu();
                    break;
                case "2":
                    ubahHargaMenu();
                    break;
                case "3":
                    hapusMenu();
                    break;
                case "0":
                    jalan = false;
                    break;
                default:
                    Tampilan.cetakError("Pilihan tidak valid. Masukkan 0, 1, 2, atau 3.");
            }
        }
    }

    // =========================================================
    //  Tambah Menu Baru
    // =========================================================

    /**
     * Memungkinkan pemilik menambahkan beberapa menu baru sekaligus.
     * Menggunakan do-while untuk memastikan setidaknya satu menu ditambah.
     */
    private void tambahMenu() {
        System.out.println("\n--- Tambah Menu Baru ---");
        System.out.println("  (Ketik 'selesai' pada Nama Menu untuk berhenti menambah)");

        boolean lanjut = true;
        // do-while — minimal 1 kali meminta input menu baru
        do {
            // Input nama
            String nama;
            while (true) {
                System.out.print("Nama menu baru: ");
                nama = scanner.nextLine().trim();
                if (nama.equalsIgnoreCase("selesai")) {
                    lanjut = false;
                    break;
                }
                if (nama.isEmpty()) {
                    Tampilan.cetakError("Nama tidak boleh kosong.");
                    continue;
                }
                if (repo.cariByNama(nama) != null) {
                    Tampilan.cetakError("Menu '" + nama + "' sudah ada dalam daftar.");
                    continue;
                }
                break;
            }

            if (!lanjut) break;

            // Input harga (do-while agar selalu valid)
            double harga = 0;
            do {
                System.out.print("Harga (Rp): ");
                try {
                    harga = Double.parseDouble(scanner.nextLine().trim());
                    if (harga <= 0) {
                        Tampilan.cetakError("Harga harus lebih dari 0.");
                        harga = 0;
                    }
                } catch (NumberFormatException e) {
                    Tampilan.cetakError("Harga harus berupa angka.");
                }
            } while (harga <= 0);

            // Input kategori
            String kategori = "";
            while (true) {
                System.out.print("Kategori (Makanan / Minuman): ");
                kategori = scanner.nextLine().trim();
                if (kategori.equalsIgnoreCase(Menu.KATEGORI_MAKANAN) ||
                    kategori.equalsIgnoreCase(Menu.KATEGORI_MINUMAN)) {
                    // Normalisasi huruf kapital
                    kategori = kategori.substring(0, 1).toUpperCase()
                             + kategori.substring(1).toLowerCase();
                    break;
                }
                Tampilan.cetakError("Kategori harus 'Makanan' atau 'Minuman'.");
            }

            repo.tambah(new Menu(nama, harga, kategori));
            Tampilan.cetakOK("Menu '" + nama + "' berhasil ditambahkan.");

        } while (lanjut);

        Tampilan.cetakDaftarMenu(repo);
    }

    // =========================================================
    //  Ubah Harga Menu
    // =========================================================

    private void ubahHargaMenu() {
        System.out.println("\n--- Ubah Harga Menu ---");
        Tampilan.cetakDaftarMenuBernomor(repo);

        // Pilih nomor menu
        int nomor = pilihNomorMenu("ubah harganya");
        if (nomor == -1) return;

        int idx = nomor - 1;
        Menu menu = repo.getMenu(idx);

        System.out.printf("  Menu    : %s%n", menu.getNama());
        System.out.printf("  Harga   : Rp %,.0f%n", menu.getHarga());

        // Input harga baru
        double hargaBaru = 0;
        do {
            System.out.print("Harga baru (Rp): ");
            try {
                hargaBaru = Double.parseDouble(scanner.nextLine().trim());
                if (hargaBaru <= 0) {
                    Tampilan.cetakError("Harga harus lebih dari 0.");
                    hargaBaru = 0;
                }
            } catch (NumberFormatException e) {
                Tampilan.cetakError("Harga harus berupa angka.");
            }
        } while (hargaBaru <= 0);

        // Konfirmasi
        System.out.printf("%n  Ubah harga '%s' dari Rp %,.0f menjadi Rp %,.0f?%n",
                menu.getNama(), menu.getHarga(), hargaBaru);
        if (konfirmasi()) {
            repo.ubahHarga(idx, hargaBaru);
            Tampilan.cetakOK("Harga berhasil diubah.");
            Tampilan.cetakDaftarMenu(repo);
        } else {
            Tampilan.cetakInfo("Perubahan dibatalkan. Harga tetap tidak berubah.");
        }
    }

    // =========================================================
    //  Hapus Menu
    // =========================================================

    private void hapusMenu() {
        System.out.println("\n--- Hapus Menu ---");
        Tampilan.cetakDaftarMenuBernomor(repo);

        int nomor = pilihNomorMenu("dihapus");
        if (nomor == -1) return;

        int idx = nomor - 1;
        Menu menu = repo.getMenu(idx);

        // Konfirmasi
        System.out.printf("%n  Apakah Anda yakin ingin menghapus menu '%s'?%n", menu.getNama());
        if (konfirmasi()) {
            repo.hapus(idx);
            Tampilan.cetakOK("Menu '" + menu.getNama() + "' berhasil dihapus.");
            Tampilan.cetakDaftarMenu(repo);
        } else {
            Tampilan.cetakInfo("Penghapusan dibatalkan. Daftar menu tidak berubah.");
        }
    }

    // =========================================================
    //  Helper: Pilih Nomor Menu & Konfirmasi
    // =========================================================

    /**
     * Meminta pemilik memilih nomor menu dari daftar (validasi loop).
     * @param aksi Kata kerja untuk pesan (misal "dihapus", "ubah harganya")
     * @return Nomor (1-based), atau -1 jika input tidak valid setelah ditolak
     */
    private int pilihNomorMenu(String aksi) {
        int nomor = 0;
        while (true) {
            System.out.printf("Masukkan nomor menu yang akan %s (1-%d): ", aksi, repo.getJumlahMenu());
            String input = scanner.nextLine().trim();
            try {
                nomor = Integer.parseInt(input);
                if (nomor >= 1 && nomor <= repo.getJumlahMenu()) {
                    return nomor;
                }
                Tampilan.cetakError("Nomor harus antara 1 dan " + repo.getJumlahMenu() + ".");
            } catch (NumberFormatException e) {
                Tampilan.cetakError("Input harus berupa angka.");
            }
        }
    }

    /**
     * Meminta konfirmasi 'Ya' atau 'Tidak' dari pengguna.
     * Loop terus sampai input valid.
     * @return true jika 'Ya', false jika selain itu
     */
    private boolean konfirmasi() {
        while (true) {
            System.out.print("  Ketik 'Ya' untuk konfirmasi, atau tekan Enter untuk batal: ");
            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("Ya")) return true;
            if (input.isEmpty() || input.equalsIgnoreCase("Tidak")) return false;
            Tampilan.cetakError("Input tidak valid. Ketik 'Ya' atau biarkan kosong untuk batal.");
        }
    }
}
