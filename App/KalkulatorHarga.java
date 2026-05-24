/**
 * Menangani seluruh logika perhitungan harga.
 *
 * Aturan Bisnis:
 *   - Pajak            : 10% dari subtotal setelah diskon
 *   - Biaya Pelayanan  : Rp 20.000 (flat)
 *   - Diskon 10%       : aktif jika subtotal > Rp 100.000
 *   - Promo B1G1       : aktif jika subtotal > Rp 50.000 DAN ada minuman,
 *                        TIDAK berlaku bersamaan dengan diskon 10%
 *                        (minuman termurah yang dipesan digratiskan)
 */
public class KalkulatorHarga {

    // =========================================================
    //  Konstanta Bisnis
    // =========================================================
    public static final double TARIF_PAJAK           = 0.10;
    public static final double BIAYA_PELAYANAN       = 20_000;
    public static final double TARIF_DISKON          = 0.10;
    public static final double AMBANG_DISKON         = 100_000;
    public static final double AMBANG_PROMO_B1G1     = 50_000;

    // =========================================================
    //  Hasil Perhitungan
    // =========================================================
    private double subtotal;
    private boolean diskonAktif;
    private boolean promoAktif;
    private double  nilaiDiskon;
    private double  nilaiPromo;
    private String  namaMenuPromo;
    private double  subtotalSetelahDiskon;
    private double  biayaPajak;
    private double  grandTotal;

    // =========================================================
    //  Kalkulasi Utama
    // =========================================================

    /**
     * Menghitung semua komponen harga berdasarkan pesanan.
     * Panggil method ini sebelum mengakses getter hasil.
     */
    public void hitung(Pesanan pesanan) {
        // 1. Subtotal
        subtotal = 0;
        for (int i = 0; i < pesanan.getJumlahItem(); i++) {
            subtotal += pesanan.getItem(i).getTotalHarga();
        }

        // 2. Diskon & Promo (struktur keputusan if-else if)
        if (subtotal > AMBANG_DISKON) {
            diskonAktif = true;
            promoAktif  = false;
        } else if (subtotal > AMBANG_PROMO_B1G1 && adaMinuman(pesanan)) {
            diskonAktif = false;
            promoAktif  = true;
        } else {
            diskonAktif = false;
            promoAktif  = false;
        }

        // 3. Nilai diskon / promo
        nilaiDiskon = diskonAktif ? subtotal * TARIF_DISKON : 0;

        if (promoAktif) {
            cariMinumanTermurah(pesanan);   // isi nilaiPromo & namaMenuPromo
        } else {
            nilaiPromo    = 0;
            namaMenuPromo = "";
        }

        // 4. Pajak & Grand Total
        subtotalSetelahDiskon = subtotal - nilaiDiskon - nilaiPromo;
        biayaPajak            = subtotalSetelahDiskon * TARIF_PAJAK;
        grandTotal            = subtotalSetelahDiskon + biayaPajak + BIAYA_PELAYANAN;
    }

    // =========================================================
    //  Getter Hasil
    // =========================================================
    public double  getSubtotal()              { return subtotal; }
    public boolean isDiskonAktif()            { return diskonAktif; }
    public boolean isPromoAktif()             { return promoAktif; }
    public double  getNilaiDiskon()           { return nilaiDiskon; }
    public double  getNilaiPromo()            { return nilaiPromo; }
    public String  getNamaMenuPromo()         { return namaMenuPromo; }
    public double  getSubtotalSetelahDiskon() { return subtotalSetelahDiskon; }
    public double  getBiayaPajak()            { return biayaPajak; }
    public double  getGrandTotal()            { return grandTotal; }

    // =========================================================
    //  Private Helper
    // =========================================================

    /** Mengecek apakah ada minuman dalam pesanan. */
    private boolean adaMinuman(Pesanan pesanan) {
        for (int i = 0; i < pesanan.getJumlahItem(); i++) {
            if (pesanan.getItem(i).getMenu().isMinuman()) return true;
        }
        return false;
    }

    /**
     * Mencari minuman termurah dalam pesanan (untuk promo B1G1).
     * Mengisi nilaiPromo dan namaMenuPromo.
     */
    private void cariMinumanTermurah(Pesanan pesanan) {
        double hargaMin  = Double.MAX_VALUE;
        String namaMin   = "";

        for (int i = 0; i < pesanan.getJumlahItem(); i++) {
            ItemPesanan item = pesanan.getItem(i);
            if (item.getMenu().isMinuman()) {
                double harga = item.getMenu().getHarga();
                if (harga < hargaMin) {
                    hargaMin = harga;
                    namaMin  = item.getMenu().getNama();
                }
            }
        }

        nilaiPromo    = (hargaMin == Double.MAX_VALUE) ? 0 : hargaMin;
        namaMenuPromo = namaMin;
    }
}
