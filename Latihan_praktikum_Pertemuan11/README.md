# Latihan Exception Handling (PBO Pertemuan 11)

## Soal 1: try, catch, finally

Output:

```text
A
C
D
E
```

Program mencetak `A` dulu. Setelah itu `angka[3]` dipanggil, padahal array `angka` cuma punya indeks 0, 1, dan 2, jadi terjadi `ArrayIndexOutOfBoundsException`. Karena itu baris yang mencetak `B` dilewati dan program langsung loncat ke blok `catch`, yang mencetak `C`. Blok `finally` selalu jalan, jadi `D` tetap tercetak. Terakhir, setelah semua blok selesai, program mencetak `E`.

## Soal 2: Jenis exception

Keempat kasus pada soal menghasilkan exception berikut:

1. `int hasil = 15 / 0;` menghasilkan `ArithmeticException`, karena bilangan bulat tidak boleh dibagi nol.
2. `String nama = null; nama.length();` menghasilkan `NullPointerException`, karena method dipanggil dari variabel yang isinya `null`.
3. `Integer.parseInt("sepuluh")` menghasilkan `NumberFormatException`, karena teks "sepuluh" tidak bisa diubah jadi angka.
4. `data[5]` pada array dengan dua elemen menghasilkan `ArrayIndexOutOfBoundsException`, karena indeks 5 di luar batas array.

Perlu diingat, `Soal2.java` hanya menampilkan nama exception dari hasil analisis di atas lewat method `getExceptionName()`. Programnya tidak benar-benar memicu keempat exception itu.

## Soal 3: Cari dan perbaiki bug

Kode awalnya punya dua kesalahan:

1. `catch (Exception e)` ditaruh sebelum `catch (InputMismatchException e)`. Padahal `InputMismatchException` itu turunan dari `Exception`, jadi catch yang kedua tidak akan pernah tercapai dan Java menolaknya saat compile. Exception yang lebih spesifik harus ditulis lebih dulu.
2. Input yang salah tidak dibuang dari `Scanner`. Akibatnya `nextInt()` terus membaca token yang sama, lalu program berputar di blok `catch` tanpa berhenti.

Di `Soal3.java`, urutan catch sudah dibetulkan dan ditambah `sc.next()` untuk membuang input yang salah, sehingga pengguna bisa mengetik ulang.

Contoh jalannya program:

```text
Masukkan umur: abc
Harus berupa angka!
Masukkan umur: 20
Umur: 20
```

## Soal 4: throw dan throws

Method `tarikSaldo()` punya `throws Exception` di deklarasinya, artinya method ini bisa melempar exception ke pemanggilnya. Di dalamnya, `throw new Exception(...)` dipakai untuk benar-benar melempar exception, yaitu saat jumlah penarikan nol atau negatif dan saat jumlah melebihi saldo. Di `main()`, pemanggilan method dibungkus `try-catch`, dan pesan errornya ditampilkan dengan `e.getMessage()`.

Program mencoba dua penarikan dengan saldo awal 50000. Penarikan 100000 gagal karena saldo kurang, sedangkan penarikan 20000 berhasil.

Output:

```text
Error: Saldo tidak mencukupi
Penarikan berhasil. Sisa saldo: 30000
```

## Soal 5: Multi-catch, loop, dan finally

Program meminta dua bilangan bulat lalu membaginya. Kalau input bukan angka atau pembaginya nol, program menampilkan pesan error dan mengulang dari awal sampai pembagian berhasil. Dua jenis kesalahan itu ditangani di dua blok `catch` yang terpisah supaya pesannya berbeda. Blok `finally` dijalankan di setiap percobaan, baik yang gagal maupun yang berhasil.

Contoh jalannya program:

```text
Masukkan bilangan a: 10
Masukkan bilangan b: 0
Tidak dapat membagi bilangan dengan nol!
--- Proses pengecekan selesai ---
Masukkan bilangan a: abc
Input harus berupa bilangan bulat!
--- Proses pengecekan selesai ---
Masukkan bilangan a: 10
Masukkan bilangan b: 2
Hasil pembagian: 5
--- Proses pengecekan selesai ---
```




