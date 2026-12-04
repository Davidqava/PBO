# Pertemuan 2: Class, Object, Constructor, dan Input Scanner

Latihan membuat **class** dengan atribut `private`, **constructor**, dan method, lalu membuat **objek** dari class tersebut dengan input dari pengguna lewat `Scanner`.

## Daftar File

| File | Class | Deskripsi |
|---|---|---|
| `luas_persegi_panjang.java` | `PersegiPanjang`, `luas_persegi_panjang` | Menghitung luas persegi panjang dari input |
| `luas_tabung.java` | `Tabung`, `luas_tabung` | Menghitung luas permukaan tabung dari input |

## Konsep yang Digunakan

| Konsep | Penjelasan |
|---|---|
| Class dan object | Class adalah cetakan, object adalah hasil `new` dari class |
| Atribut `private` | Data hanya bisa diakses dari dalam class itu sendiri |
| Constructor | Method khusus bernama sama dengan class, dipanggil saat `new` |
| `this` | Merujuk ke atribut milik objek, membedakannya dari parameter |
| `Scanner` | Membaca input dari keyboard (`nextDouble()`) |
| `Math.PI` | Konstanta pi untuk rumus tabung |

## Penjelasan Program

### 1. Luas Persegi Panjang
Class `PersegiPanjang` menyimpan `panjang` dan `lebar` (private), diisi lewat constructor. Method `hitungLuas()` mengembalikan `panjang * lebar`. Class `luas_persegi_panjang` berisi `main` yang membaca input lalu membuat objek `PersegiPanjang`.

### 2. Luas Permukaan Tabung
Class `Tabung` menyimpan `jariJari` dan `tinggi`. Method `hitungLuas()` memakai rumus `2 x pi x r x (r + t)`.

## Cara Menjalankan

```bash
javac luas_persegi_panjang.java
java luas_persegi_panjang
```

## Contoh Output

```
Program persegi panjang
Masukkan panjang: 8
Masukkan lebar: 4
Hasil persegi panjang:
luas persegi panjangnya adalah:32.0
```

## Catatan

Pada `luas_tabung.java`, nama constructor ditulis `tabung` dan objek dibuat dengan `new tabung(...)`, padahal nama class-nya `Tabung`. Java membedakan huruf besar dan kecil, sehingga file ini belum bisa dikompilasi (error: *invalid method declaration; return type required*). Perbaikannya ada di dua tempat:

```java
public Tabung(double jariJari, double tinggi) {   // constructor harus sama dengan nama class
...
Tabung tabung = new Tabung(jariJari, tinggi);     // pemanggilan constructor
```
