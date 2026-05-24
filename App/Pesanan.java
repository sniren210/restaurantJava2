/**
 * Menyimpan keseluruhan pesanan pelanggan (tidak terbatas jumlah item).
 * Jika pelanggan memesan menu yang sama dua kali, jumlahnya digabung.
 *
 * Menggunakan array dinamis sesuai ketentuan tugas.
 */
public class Pesanan {

    // =========================================================
    //  State Internal
    // =========================================================
    private ItemPesanan[] items;
    private int           jumlahItem;

    // =========================================================
    //  Constructor
    // =========================================================
    public Pesanan() {
        items      = new ItemPesanan[10];
        jumlahItem = 0;
    }

    // =========================================================
    //  Public API
    // =========================================================

    /**
     * Menambahkan menu ke pesanan.
     * Jika menu sudah ada, jumlahnya ditambah (bukan duplikat baris).
     */
    public void tambahItem(Menu menu, int jumlah) {
        // Cek apakah menu sudah ada di pesanan
        for (int i = 0; i < jumlahItem; i++) {
            if (items[i].getMenu().getNama().equalsIgnoreCase(menu.getNama())) {
                items[i].tambahJumlah(jumlah);
                return;
            }
        }
        // Menu belum ada — tambah baris baru
        if (jumlahItem >= items.length) {
            perbesar();
        }
        items[jumlahItem] = new ItemPesanan(menu, jumlah);
        jumlahItem++;
    }

    /** Apakah pesanan kosong. */
    public boolean isEmpty() { return jumlahItem == 0; }

    /** Jumlah baris item yang berbeda dalam pesanan. */
    public int getJumlahItem() { return jumlahItem; }

    /** Mengambil item pada indeks tertentu. */
    public ItemPesanan getItem(int idx) { return items[idx]; }

    // =========================================================
    //  Private Helper
    // =========================================================
    private void perbesar() {
        ItemPesanan[] baru = new ItemPesanan[items.length * 2];
        for (int i = 0; i < items.length; i++) {
            baru[i] = items[i];
        }
        items = baru;
    }
}
