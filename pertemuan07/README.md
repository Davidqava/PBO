# Pertemuan 7: Passing Parameter, Calling Sequence, dan Class Latihan

Materi tentang **bagaimana Java mengirim parameter ke method** dan **urutan pemanggilan method** (call stack), ditambah latihan membuat class dengan constructor dan encapsulation.

## Daftar File

| File | Deskripsi |
|---|---|
| `CallingSequence.java` | Menampilkan urutan pemanggilan method dan pengembalian nilai |
| `Simple.java` | Parameter tipe primitif (*pass by value*) |
| `call.java` | Parameter tipe objek dan array (referensi) |
| `buku.java` | Class `buku` dengan constructor dan 3 objek |
| `mahasiswa.java` | Class `mahasiswa` dengan atribut private, getter, dan setter berisi validasi |

## Konsep yang Digunakan

Di Java, semua parameter dikirim secara **pass by value**: method menerima *salinan* nilai. Untuk tipe primitif, salinannya adalah nilainya. Untuk objek dan array, salinannya adalah *referensi* (alamat) yang menunjuk ke objek yang sama.

| Kasus | Efek di `main` |
|---|---|
| Mengubah variabel primitif di dalam method | Tidak berubah |
| Mengubah isi objek lewat referensi | **Berubah**, karena objeknya sama |
| Mengganti referensi dengan `new` di dalam method | Tidak berubah, karena hanya salinan referensi yang diganti |
| Mengubah isi array | **Berubah**, array adalah objek |

## Penjelasan Program

### 1. CallingSequence
`main` memanggil `hitung(5)`, yang memanggil `tambah(5, 10)`. Output log menunjukkan frame dibuat saat method dipanggil, lalu nilai dikembalikan ke pemanggilnya (tumpukan *call stack*).

```
[hitung] frame dibuat, x=5
[tambah] frame dibuat, a=5, b=10
[tambah] mengembalikan 15
[hitung] menerima 15 dari tambah()
[main] hasil akhir = 15
```

### 2. Simple (primitif)
`ubahsimple(int n)` menambah `n` dengan 100, tetapi variabel `angka` di `main` tetap 10 karena yang diubah hanya salinannya.

```
[main] angka sebelum = 10
[ubahsimple] n sebelum = 10
[ubahsimple] n sesudah = 110
[main] angka sesudah = 10
```

### 3. call (objek dan array)
- `ubahobjek(k)` mengubah `k.isi` menjadi 50, sehingga objek di `main` ikut berubah.
- `gantiReferensi(k)` membuat objek baru (777) untuk variabel lokal, sehingga objek di `main` tidak terpengaruh.
- `ubahIsiArray(arr)` mengubah `arr[0]` menjadi 99, sehingga array di `main` ikut berubah.

```
[main] kotak.isi = 50
[gantiReferensi] k lokal.isi = 777
[main] kotak.isi = 50
[main] data[0] = 99
```

### 4. buku
Class `buku` memiliki atribut `judul`, `penulis`, `Tahunterbit`, constructor, dan method `tampilkaninfo()`. `main` membuat tiga objek buku lalu menampilkan infonya.

```
judul       :Laskar pelangi
penulis     :andrea hirata
Tahunterbit :2001
------------
```

### 5. mahasiswa
Class dengan atribut `private` (`nama`, `NIM`, `nilaiTugas`, `nilaiUTS`, `nilaiUAS`), getter, dan **setter dengan validasi** (nilai harus 0 sampai 100, jika tidak tampil "nilai tidak valid"). Method `hitungnilaiakhir()` dan `tentukanstatus()` masih berupa kerangka yang belum final. Class ini tidak memiliki `main`, sehingga dipakai dari class lain.

## Cara Menjalankan

```bash
javac CallingSequence.java
java CallingSequence

javac Simple.java
java Simple

javac call.java
java call

javac buku.java
java buku
```
