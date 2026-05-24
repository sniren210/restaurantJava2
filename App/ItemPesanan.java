/**
 * Merepresentasikan satu baris dalam pesanan pelanggan:
 * menu yang dipilih beserta jumlah porsinya.
 */
public class ItemPesanan {

    // =========================================================
    //  Atribut
    // =========================================================
    private final Menu menu;
    private int        jumlah;

    // =========================================================
    //  Constructor
    // =========================================================
    public ItemPesanan(Menu menu, int jumlah) {
        this.menu   = menu;
        this.jumlah = jumlah;
    }

    // =========================================================
    //  Getter & Setter
    // =========================================================
    public Menu   getMenu()               { return menu; }
    public int    getJumlah()             { return jumlah; }
    public void   tambahJumlah(int n)     { this.jumlah += n; }

    /** Total harga untuk item ini (harga × jumlah). */
    public double getTotalHarga() {
        return menu.getHarga() * jumlah;
    }
}
