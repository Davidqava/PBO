# Pertemuan 1: Method (Fungsi) dan Perhitungan Dasar

Latihan awal PBO dengan Java: membuat **method** `static` yang menerima parameter dan mengembalikan nilai (*return value*) untuk menghitung bangun datar.

## Daftar File

| File | Class | Deskripsi |
|---|---|---|
| `KelilingPersegipanjang.java` | `KelilingPersegipanjang` | Menghitung keliling persegi panjang |
| `kelilingLingkaran.java` | `kelilingLingkaran` | Menghitung keliling lingkaran |
| `luas_segitiga.jav` | `LuasSegitia` | Menghitung luas segitiga |

## Konsep yang Digunakan

| Konsep | Penjelasan |
|---|---|
| Method `static` | Method yang dipanggil langsung dari `main` tanpa membuat objek |
| Parameter | Nilai masukan method, misalnya `panjang` dan `lebar` |
| Return value | Hasil perhitungan yang dikembalikan dengan `return` |
| Tipe data `int` | Dipakai untuk bilangan bulat (persegi panjang) |
| Tipe data `double` | Dipakai untuk bilangan desimal (lingkaran dan segitiga) |
| `Math.PI` | Konstanta nilai pi dari library `Math` |

## Penjelasan Program

### 1. Keliling Persegi Panjang
Rumus: `K = 2 x (panjang + lebar)`. Method `hitungKeliling(int panjang, int lebar)` mengembalikan hasilnya, dan `main` memanggilnya dengan panjang = 8 dan lebar = 4.

### 2. Keliling Lingkaran
Rumus: `K = 2 x pi x r`. Method `hitungKeliling(double r)` memakai `Math.PI`, dengan jari-jari = 7.

### 3. Luas Segitiga
Rumus: `L = 1/2 x alas x tinggi`. Method `hitungLuas(double alas, double tinggi)` dipanggil dengan alas = 10 dan tinggi = 5.

## Cara Menjalankan

```bash
javac KelilingPersegipanjang.java
java KelilingPersegipanjang

javac kelilingLingkaran.java
java kelilingLingkaran
```

## Contoh Output

```
Panjang = 8, Lebar = 4
Keliling Persegi Panjang = 24
```
```
Jari-jari = 7.0
Keliling Lingkaran = 43.982297150257104
```
```
Alas = 10.0, Tinggi = 5.0
Luas Segitiga = 25.0
```

## Catatan

File `luas_segitiga.jav` berekstensi `.jav` dan nama class di dalamnya `LuasSegitia`. Agar bisa dikompilasi, ganti nama file menjadi `LuasSegitia.java`, lalu jalankan:

```bash
javac LuasSegitia.java
java LuasSegitia
```
