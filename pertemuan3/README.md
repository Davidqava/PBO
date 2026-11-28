# Pertemuan 3: Control Statement (Percabangan)

Latihan **percabangan** dengan `if`, `else if`, `else`, dan `switch` untuk mengambil keputusan berdasarkan input pengguna.

## Daftar File

| File | Class | Deskripsi |
|---|---|---|
| `BilanganTerkecil.java` | `BilanganTerkecil` | Menentukan bilangan terkecil dari dua bilangan |
| `CekKelipatanLima.java` | `CekKelipatanLima` | Mengecek apakah bilangan kelipatan 5 |
| `NamaBulan.java` | `NamaBulan` | Mengubah nomor bulan menjadi nama bulan |
| `nilaihuruf.java` | `nilaihuruf` | Mengonversi skor angka menjadi nilai huruf |

## Konsep yang Digunakan

| Konsep | Penjelasan |
|---|---|
| `if - else if - else` | Memilih satu dari beberapa kondisi |
| `switch` | Memilih berdasarkan nilai tertentu (`case`), dengan `default` sebagai cadangan |
| Operator relasi | `<`, `>`, `>=`, `==` |
| Operator logika | `||` (atau), dipakai untuk validasi rentang |
| Operator modulus `%` | Mengambil sisa bagi |
| `Scanner` | Membaca input (`nextInt()`, `nextDouble()`) |

## Penjelasan Program

### 1. Bilangan Terkecil
Membaca dua bilangan `double`, lalu membandingkannya. Jika sama, program menampilkan bahwa kedua bilangan sama besar.

### 2. Cek Kelipatan Lima
Sebuah bilangan adalah kelipatan 5 jika `angka % 5 == 0`. Jika bukan, program menampilkan sisa baginya.

### 3. Nama Bulan
Memakai `switch` dengan sintaks panah (`case 1 -> ...`) untuk nomor bulan 1 sampai 12. Nomor di luar rentang masuk ke `default`.

> Sintaks `->` pada `switch` membutuhkan **JDK 14 atau lebih baru**.

### 4. Nilai Huruf

| Skor | Nilai |
|---|---|
| 85 - 100 | A |
| 70 - 84 | B |
| 55 - 69 | C |
| 40 - 54 | D |
| 0 - 39 | E |
| di luar 0 - 100 | Tidak valid |

## Cara Menjalankan

```bash
javac BilanganTerkecil.java
java BilanganTerkecil
```
Ganti nama file untuk program lainnya.

## Contoh Output

```
Masukkan bilangan pertama: 3
Masukkan bilangan kedua  : 7
Bilangan terkecil: 3.0
```
```
Masukkan sebuah bilangan bulat: 17
17 bukan kelipatan 5, sisa baginya 2
```
```
Masukkan nomor bulan (1-12): 8
Agustus
```
```
Masukkan skor (0-100): 78
Nilai huruf: B
```
