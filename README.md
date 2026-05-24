# Tugas Praktik 2 — Aplikasi Restoran Nusantara

## Struktur File

```
TP2/
├── Menu.java             <- Model: atribut satu item menu
├── MenuRepository.java   <- Data Layer: CRUD menu dengan Array dinamis
├── ItemPesanan.java      <- Model: satu baris pesanan (menu + jumlah)
├── Pesanan.java          <- Model: kumpulan item pesanan pelanggan
├── KalkulatorHarga.java  <- Business Logic: hitung harga, diskon, pajak
├── Tampilan.java         <- Presentation: semua output ke layar
├── InputHandler.java     <- Controller: loop menu, validasi, navigasi
└── Main.java             <- Entry Point: mengorkestrasi komponen
```

## Fitur Lengkap

### Menu Utama
```
1. Pemesanan Pelanggan
2. Manajemen Menu (Pemilik)
0. Keluar
```

### Pemesanan Pelanggan
- Input nama menu → validasi → input jumlah → loop sampai 'selesai'
- Menu tidak ditemukan: sistem meminta input ulang (tidak keluar)
- Pesanan menu yang sama digabung jumlahnya

### Aturan Harga
| Kondisi | Aksi |
|---------|------|
| Subtotal > Rp 100.000 | Diskon 10% |
| Rp 50.000 < Subtotal ≤ Rp 100.000 + ada minuman | Minuman termurah gratis (B1G1) |
| Diskon 10% aktif | Promo B1G1 tidak berlaku |
| Selalu | Pajak 10% + Biaya Pelayanan Rp 20.000 |

### Manajemen Menu (Pemilik)
- **Tambah**: input nama → harga → kategori, bisa tambah beberapa sekaligus
- **Ubah Harga**: pilih nomor → input harga baru → konfirmasi 'Ya'/'Tidak'
- **Hapus**: pilih nomor → konfirmasi 'Ya'/'Tidak'
- Input tidak valid → sistem meminta ulang (tidak crash)

---

## Skenario Uji

### Skenario 1 — Diskon 10%
```
Nasi Padang = 3     → Rp 75.000
Ayam Bakar Madu = 2 → Rp 70.000
Jus Alpukat = 1     → Rp 12.000
Subtotal            = Rp 157.000 → Diskon 10% aktif
```

### Skenario 2 — Promo B1G1
```
Ayam Bakar Madu = 2 → Rp 70.000
Kopi Susu = 1       → Rp 15.000
Subtotal            = Rp 85.000 → Kopi Susu GRATIS
```

### Skenario 3 — Tidak Ada Diskon
```
Mie Ayam Bakso = 1  → Rp 18.000
Es Teh Manis = 1    → Rp  5.000
Subtotal            = Rp 23.000 → Tidak ada diskon
```

### Skenario 4 — Manajemen Menu
```
Tambah 3 menu baru → tampil daftar terbaru
Ubah harga menu no.11 → konfirmasi 'Ya' → harga berubah
Hapus menu no.13 → konfirmasi 'Ya' → menu hilang
```
