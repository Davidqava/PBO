# Pertemuan 9: Billing Warnet dengan Inheritance dan Manajemen Data

Pengembangan billing warnet dengan **inheritance (pewarisan)**. `Pelanggan` menjadi super class, dan `Member` serta `NonMember` menjadi subclass-nya. Ditambah **menu lengkap**: transaksi baru, daftar member, riwayat, dan hapus member.

## Daftar File

| File | Class | Peran |
|---|---|---|
| `Pelanggan.java` | `Pelanggan` | Super class: nama, status, potongan tarif, paket |
| `Member.java` | `Member` | Subclass: menambah sistem poin |
| `NonMember.java` | `NonMember` | Subclass: pelanggan biasa tanpa potongan |
| `Transaksi.java` | `Transaksi` | Menghitung biaya, diskon, dan mencetak struk |
| `Billing.java` | `Billing` | Pengelola data member, riwayat, dan transaksi |
| `Main.java` | `Main` | Menu utama berulang (`do while`) |

Semua file berada di `package pertemuan9;`.

## Struktur Inheritance

```
        Pelanggan
        /       \
    Member    NonMember
```

Ini adalah **hierarchical inheritance**: satu super class diwarisi oleh dua subclass.

| Konsep | Penerapan |
|---|---|
| `extends` | `Member extends Pelanggan`, `NonMember extends Pelanggan` |
| `super(...)` | Constructor subclass memanggil constructor `Pelanggan` |
| Encapsulation | Atribut `private` di `Pelanggan`, diakses lewat getter dan setter |
| Polymorphism | `ambilPelanggan()` bertipe `Pelanggan` tetapi mengembalikan `Member` atau `NonMember` |
| Array of object | `Member[15]` untuk daftar member, `Transaksi[10]` untuk riwayat |

## Penjelasan Class

### `Pelanggan` (super class)
Menyimpan `nama`, `status`, `potongan`, dan `paket`. Tarif dihitung dengan `getTarif(nomor) = nomor x 4000 - (nomor + 1) x potongan`.

### `Member` (subclass 1)
Memanggil `super(nama, "Member", 500)` sehingga potongan tarif 500. Menambah atribut `poin` dengan `getPoin()`, `tambahPoin()`, dan `getPersenPoin()` (`poin / 10`, maksimal 20%).

### `NonMember` (subclass 2)
Memanggil `super(nama, "Non-member", 0)` sehingga tanpa potongan.

### `Transaksi`
Menghitung `subtotal = tarif x jam`, lalu diskon durasi 10% (jika jam >= 3), lalu diskon poin. Method `cetakStruk()` mencetak struk dan `ringkas()` menghasilkan satu baris untuk riwayat.

### `Billing`
- `transaksi()`: membuat transaksi baru. Jika nama sudah terdaftar sebagai member, data lama dipakai. Jika belum, pengguna memilih Member atau NonMember.
- `lihatMember()`: menampilkan daftar member dan poinnya (maksimal 15 member).
- `lihatRiwayat()`: menampilkan riwayat transaksi (menyimpan 10 terakhir, yang terlama digeser keluar).
- `hapusMember()`: menghapus member lalu menggeser isi array.
- `tutup()`: mengosongkan data saat program keluar.

## Tarif per Jam

| Paket | Non-member | Member |
|---|---|---|
| Reguler | Rp 4.000 | Rp 3.000 |
| Gaming | Rp 8.000 | Rp 6.500 |
| VIP | Rp 12.000 | Rp 10.000 |

## Menu Program

| Menu | Fungsi |
|---|---|
| 1 | Info paket |
| 2 | Transaksi baru |
| 3 | Daftar member |
| 4 | Riwayat |
| 5 | Hapus member |
| 0 | Keluar |

## Cara Menjalankan

Jalankan dari folder induk (root repo):

```bash
javac pertemuan9/*.java
java pertemuan9.Main
```

## Contoh Output

Input: menu 2, nama Andi, pilih Member, paket 2 (Gaming), durasi 4 jam.

```
====== STRUK BILLING ======
Nama       : Andi
Status     : Member
Paket      : Gaming
Tarif      : Rp 6500
Durasi     : 4 jam
Diskon Jam : 10%
Diskon Poin: 0%
--------------------------
Total      : Rp 23400
==========================
Total poin: 4
```
