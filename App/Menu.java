/**
 * Merepresentasikan satu item menu di restoran.
 * Menyimpan nama, harga, dan kategori (Makanan / Minuman).
 */
public class Menu {

    // =========================================================
    //  Konstanta Kategori
    // =========================================================
    public static final String KATEGORI_MAKANAN = "Makanan";
    public static final String KATEGORI_MINUMAN = "Minuman";

    // =========================================================
    //  Atribut
    // =========================================================
    private String nama;
    private double harga;
    private String kategori;

    // =========================================================
    //  Constructor
    // =========================================================
    public Menu(String nama, double harga, String kategori) {
        this.nama     = nama;
        this.harga    = harga;
        this.kategori = kategori;
    }

    // =========================================================
    //  Getter & Setter
    // =========================================================
    public String getNama()     { return nama; }
    public double getHarga()    { return harga; }
    public String getKategori() { return kategori; }

    public void setNama(String nama)       { this.nama = nama; }
    public void setHarga(double harga)     { this.harga = harga; }
    public void setKategori(String k)      { this.kategori = k; }

    // =========================================================
    //  Helper
    // =========================================================
    public boolean isMakanan() { return KATEGORI_MAKANAN.equals(kategori); }
    public boolean isMinuman() { return KATEGORI_MINUMAN.equals(kategori); }

    @Override
    public String toString() {
        return String.format("%-26s Rp %,9.0f  [%s]", nama, harga, kategori);
    }
}
