/**
 * Menyimpan dan mengelola seluruh data menu restoran.
 * Mendukung operasi: tampil, cari, tambah, ubah harga, hapus.
 *
 * Menggunakan array dinamis (di-resize saat perlu) sesuai
 * ketentuan tugas "Pergunakan Array dalam mengelola menu restoran".
 */
public class MenuRepository {

    // =========================================================
    //  Konstanta
    // =========================================================
    private static final int KAPASITAS_AWAL = 20;

    // =========================================================
    //  State Internal
    // =========================================================
    private Menu[] daftarMenu;
    private int    jumlahMenu;

    // =========================================================
    //  Constructor — Data awal restoran
    // =========================================================
    public MenuRepository() {
        daftarMenu = new Menu[KAPASITAS_AWAL];
        jumlahMenu = 0;

        // --- Makanan (minimal 4) ---
        tambah(new Menu("Nasi Padang",         25_000, Menu.KATEGORI_MAKANAN));
        tambah(new Menu("Nasi Goreng Spesial", 22_000, Menu.KATEGORI_MAKANAN));
        tambah(new Menu("Mie Ayam Bakso",      18_000, Menu.KATEGORI_MAKANAN));
        tambah(new Menu("Ayam Bakar Madu",     35_000, Menu.KATEGORI_MAKANAN));
        tambah(new Menu("Gado-Gado",           15_000, Menu.KATEGORI_MAKANAN));

        // --- Minuman (minimal 4) ---
        tambah(new Menu("Es Teh Manis",         5_000, Menu.KATEGORI_MINUMAN));
        tambah(new Menu("Jus Alpukat",         12_000, Menu.KATEGORI_MINUMAN));
        tambah(new Menu("Es Jeruk",             7_000, Menu.KATEGORI_MINUMAN));
        tambah(new Menu("Kopi Susu",           15_000, Menu.KATEGORI_MINUMAN));
        tambah(new Menu("Milkshake Coklat",    18_000, Menu.KATEGORI_MINUMAN));
    }

    // =========================================================
    //  Read
    // =========================================================

    /** Mengembalikan jumlah menu yang tersedia. */
    public int getJumlahMenu() { return jumlahMenu; }

    /** Mengembalikan menu pada indeks tertentu (0-based). */
    public Menu getMenu(int idx) { return daftarMenu[idx]; }

    /**
     * Mencari menu berdasarkan nama (case-insensitive).
     * @return Menu yang cocok, atau null jika tidak ditemukan
     */
    public Menu cariByNama(String nama) {
        for (int i = 0; i < jumlahMenu; i++) {
            if (daftarMenu[i].getNama().equalsIgnoreCase(nama)) {
                return daftarMenu[i];
            }
        }
        return null;
    }

    /**
     * Mencari indeks menu berdasarkan nama (case-insensitive).
     * @return Indeks (0-based), atau -1 jika tidak ditemukan
     */
    public int cariIndeksByNama(String nama) {
        for (int i = 0; i < jumlahMenu; i++) {
            if (daftarMenu[i].getNama().equalsIgnoreCase(nama)) return i;
        }
        return -1;
    }

    // =========================================================
    //  Create
    // =========================================================

    /**
     * Menambahkan menu baru ke daftar.
     * Array akan diperbesar jika kapasitas penuh.
     */
    public void tambah(Menu menu) {
        if (jumlahMenu >= daftarMenu.length) {
            perbesar();
        }
        daftarMenu[jumlahMenu] = menu;
        jumlahMenu++;
    }

    // =========================================================
    //  Update
    // =========================================================

    /**
     * Mengubah harga menu pada indeks tertentu.
     * @param idx       Indeks menu (0-based)
     * @param hargaBaru Harga baru
     */
    public void ubahHarga(int idx, double hargaBaru) {
        daftarMenu[idx].setHarga(hargaBaru);
    }

    // =========================================================
    //  Delete
    // =========================================================

    /**
     * Menghapus menu pada indeks tertentu dengan menggeser elemen.
     * @param idx Indeks menu (0-based)
     */
    public void hapus(int idx) {
        for (int i = idx; i < jumlahMenu - 1; i++) {
            daftarMenu[i] = daftarMenu[i + 1];
        }
        daftarMenu[jumlahMenu - 1] = null;
        jumlahMenu--;
    }

    // =========================================================
    //  Private Helper
    // =========================================================

    /** Menggandakan kapasitas array saat penuh. */
    private void perbesar() {
        Menu[] baru = new Menu[daftarMenu.length * 2];
        for (int i = 0; i < daftarMenu.length; i++) {
            baru[i] = daftarMenu[i];
        }
        daftarMenu = baru;
    }
}
