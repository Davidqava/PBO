# Pertemuan 6: Billing Warnet dengan OOP (Encapsulation, Constructor, dan Poin Member)

Billing warnet ditulis ulang dengan **Object Oriented Programming**. Logika dipecah menjadi class `Pelanggan` dan `Transaksi` dengan atribut `private`, getter/setter, serta **constructor overloading**. Ditambah **sistem poin member**.

## Daftar File

| File | Class | Peran |
|---|---|---|
| `Main.java` | `Main` | Program utama: menu, input, dan alur transaksi |
| `Pelanggan.java` | `Pelanggan` | Data pelanggan: nama, status member, paket, poin, tarif |
| `Transaksi.java` | `Transaksi` | Perhitungan biaya, diskon, poin, dan struk |
| `Billing.java` | `Billing` | Versi alternatif alur transaksi (`infoPaket()` dan `transaksi()`) |

Semua file berada di `package pertemuan6;`.

## Konsep yang Digunakan

| Konsep | Penerapan |
|---|---|
| Encapsulation | Atribut `private`, diakses lewat getter (`getNama()`, `getPoin()`) dan setter (`setPaket()`, `setJam()`) |
| Validasi di setter | `setPaket` hanya menerima 1 sampai 3, `setJam` hanya menerima nilai positif |
| Constructor overloading | `Pelanggan(nama, member, poin)` dan `Pelanggan(nama, member)`; `Transaksi(pelanggan)` dan `Transaksi(pelanggan, jam)` |
| `this(...)` | Satu constructor memanggil constructor lain di class yang sama |
| Relasi antar object | `Transaksi` menyimpan objek `Pelanggan` |

## Aturan Billing

**Tarif per jam** (dihitung di `Pelanggan.getTarif`):

| Paket | Non-member | Member |
|---|---|---|
| Reguler | Rp 4.000 | Rp 3.000 |
| Gaming | Rp 8.000 | Rp 6.500 |
| VIP | Rp 12.000 | Rp 10.000 |

**Diskon:**
- 10% jika main 3 jam atau lebih
- Member mendapat tambahan 1% untuk setiap 10 poin, maksimal 20%
- Member mendapat 1 poin untuk setiap jam main

## Penjelasan Class

### `Pelanggan`
Menyimpan `nama`, `member` (1 = member, 2 = bukan), `paket`, dan `poin`. Method penting: `getTarif(nomor)`, `getNamaPaket(nomor)`, `getStatus()`, `getPersenPoin()` (`poin / 10`, dibatasi 20), dan `tambahPoin()` (hanya untuk member).

### `Transaksi`
Menerima `Pelanggan` dan `jam`. Method penting: `getBiaya()`, `getPersenDiskon()`, `getDiskon()`, `getPoinDidapat()`, dan `cetakStruk()`.

### `Main`
Menampilkan menu, membaca status, nama, poin awal (untuk member), paket, dan durasi, lalu membuat objek `Pelanggan` dan `Transaksi`. Setelah struk dicetak, poin member bertambah.

### `Billing`
Berisi `infoPaket()` dan `transaksi()` yang menunjukkan pemakaian constructor `Pelanggan(nama, member)` serta `Transaksi(pelanggan)` yang diikuti `setJam()`. Class ini tidak dipanggil oleh `Main`, sehingga alur yang berjalan ada di `Main`.

## Cara Menjalankan

Jalankan dari folder induk (root repo):

```bash
javac pertemuan6/*.java
java pertemuan6.Main
```

## Contoh Output

Input: menu 1, member (1), nama Andi, poin saat ini 25, paket 2 (Gaming), durasi 3 jam.

```
-----STRUK------
Pelanggan : Andi
Status    : Member
Paket     : Gaming
Durasi    : 3 jam
Biaya     : Rp 19500
Diskon    : Rp 2340 (12%)
Total     : Rp 17160
Poin : +3 (total 28)
```

Diskon 12% berasal dari 10% (durasi) + 2% (25 poin / 10 = 2).
