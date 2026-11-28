# Pertemuan 5: Program Billing Warnet (Versi 2: Member dan Menu)

Pengembangan billing warnet dari Pertemuan 4. Sekarang ada **status member** dengan harga lebih murah, **menu utama**, dan **info paket**. Seluruh logika masih berupa method `static` dalam satu class.

## Daftar File

| File | Class | Deskripsi |
|---|---|---|
| `Warnet.java` | `Warnet` | Billing warnet dengan menu, info paket, dan harga member |

## Daftar Paket dan Tarif

| No | Paket | Non-member | Member | Fasilitas |
|---|---|---|---|---|
| 1 | Reguler | Rp 4.000/jam | Rp 3.000/jam | PC standar, internet 20 Mbps |
| 2 | Gaming | Rp 8.000/jam | Rp 6.500/jam | PC gaming, internet 50 Mbps, headset |
| 3 | VIP | Rp 12.000/jam | Rp 10.000/jam | PC high-end, internet 100 Mbps, ruang AC privat, snack gratis |

Diskon **10%** untuk main **3 jam atau lebih**.

## Penjelasan Method

| Method | Fungsi |
|---|---|
| `getpaket(paket, member)` | Mengembalikan tarif sesuai paket dan status member (`switch` dengan `if` di dalamnya) |
| `namapaket(paket)` | Mengembalikan nama paket |
| `infopaket()` | Menampilkan daftar paket dan fasilitasnya |
| `hitungbiaya(jam, tarif)` | `jam x tarif` |
| `hitungdiskon(jam, biaya)` | Diskon 10% dengan `Math.round` jika jam >= 3 |
| `cetakstruk(...)` | Mencetak struk lengkap dengan status member |
| `billing(in, nama, member)` | Alur memilih paket dan durasi, lalu menghitung total |
| `transaksi(in)` | Membaca status pelanggan (1 = member, 2 = bukan) dan nama |
| `main` | Menu utama: info paket + billing, langsung billing, atau keluar |

Catatan teknis: setelah `nextInt()` dipanggil `in.nextLine()` untuk membuang karakter Enter yang tersisa sebelum membaca nama dengan `nextLine()`.

## Cara Menjalankan

```bash
javac Warnet.java
java Warnet
```

## Contoh Output

Input: menu 1, status member (1), nama Andi, paket 2, durasi 3 jam.

```
=== BILLING WARNET ===
1. Lihat info paket, lalu mulai billing
2. Langsung mulai billing
3. Keluar
Pilih menu :
1
...
-----STRUK------
Pelanggan : Andi
Status    : Member
Paket     : Gaming
Durasi    : 3 jam
Biaya     : Rp 19500
Diskon    : Rp 1950
Total     : Rp 17550
```
