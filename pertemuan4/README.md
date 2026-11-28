# Pertemuan 4: Program Billing Warnet (Versi 1)

Program kasir **billing warnet** sederhana yang menggabungkan materi Week 2 sampai Week 4: tipe data dan `Math`, percabangan (`switch`, `if else`), serta method dengan parameter dan return value.

## Daftar File

| File | Class | Deskripsi |
|---|---|---|
| `warnet.java` | `warnet` (package `pertemuan4`) | Menghitung biaya main warnet dan mencetak struk |

## Materi yang Diterapkan

| Week | Materi | Penerapan di program |
|---|---|---|
| 2 | Class declaration, tipe data, Math method | `Math.round()` untuk membulatkan diskon |
| 3 | `switch`, `if else` | Memilih tarif paket, menentukan diskon dan validasi input |
| 4 | Method, parameter, return value | `getTarif`, `hitungBiaya`, `hitungDiskon`, `cetakStruk` |

## Daftar Paket dan Aturan

| No | Paket | Tarif per jam |
|---|---|---|
| 1 | Reguler | Rp 4.000 |
| 2 | Gaming | Rp 6.000 |
| 3 | VVIP | Rp 12.000 |

Diskon **10%** diberikan jika durasi main **3 jam atau lebih**.

## Penjelasan Method

| Method | Fungsi |
|---|---|
| `getTarif(int paket)` | Mengembalikan tarif per jam sesuai paket, atau 0 jika paket tidak valid |
| `hitungBiaya(int jam, int tarif)` | Mengembalikan `jam x tarif` |
| `hitungDiskon(int jam, int biaya)` | Mengembalikan 10% dari biaya jika jam >= 3, selain itu 0 |
| `cetakStruk(...)` | Mencetak struk dengan `printf` |

Alur `main`: tampilkan menu paket, baca nama, paket, dan durasi, hitung tarif, biaya, diskon, total (`biaya - diskon`), lalu cetak struk. Jika paket tidak valid atau jam <= 0, tampil "Input tidak valid!".

## Cara Menjalankan

File memakai `package pertemuan4;`, jadi jalankan dari folder induk (root repo):

```bash
javac pertemuan4/warnet.java
java pertemuan4.warnet
```

## Contoh Output

```
=== BILLING WARNET ===
1. Reguler (Rp 4000/jam)
2. Gaming (Rp 6000/jam)
3. VVIP (Rp 12000/jam)
Nama pelanggan : Andi
Pilih paket    : 2
Durasi (jam)   : 3

--- STRUK ---
Pelanggan : Andi
Durasi    : 3 jam
Biaya     : Rp 18000
Diskon    : Rp 1800
TOTAL     : Rp 16200
```
