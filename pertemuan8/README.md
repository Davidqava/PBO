# Quiz Inheritance Java

Program Java untuk quiz mata kuliah Pemrograman Berorientasi Objek (PBO) tentang **inheritance (pewarisan)**. Setiap soal dibuat dalam file terpisah dan **tidak menggunakan single inheritance**, melainkan **multilevel inheritance** dan **hierarchical inheritance**.

## Daftar File

| File | Soal | Super Class |
|---|---|---|
| `Soal1Employee.java` | Inheritance mengenai Employee | `Employee` |
| `Soal2Fruits.java` | Inheritance mengenai Fruits | `Fruits` |
| `Soal3Person.java` | Inheritance mengenai Person | `Person` |

## Konsep yang Digunakan

### 1. Inheritance
Inheritance adalah mekanisme di mana sebuah class (**subclass**) mewarisi atribut dan method dari class lain (**super class**) menggunakan keyword `extends`. Tujuannya agar kode tidak ditulis berulang (*reusability*) dan hubungan antar class lebih terstruktur.

### 2. Jenis Inheritance yang Dipakai

**Hierarchical Inheritance**
Satu super class diwarisi oleh beberapa subclass.

```
        Employee
       /    |    \
 Manager Programmer Designer
```

**Multilevel Inheritance**
Pewarisan berjenjang: class turunan menjadi induk bagi class turunan berikutnya.

```
Employee -> Manager -> Director
```

> **Kenapa tidak multiple inheritance?**
> Java tidak mendukung multiple inheritance melalui class (satu class mewarisi lebih dari satu class) untuk menghindari ambiguitas (*diamond problem*). Karena itu kombinasi multilevel dan hierarchical digunakan.

### 3. Keyword Penting

| Keyword | Fungsi |
|---|---|
| `extends` | Menyatakan sebuah class mewarisi class lain |
| `super(...)` | Memanggil constructor super class |
| `super.method()` | Memanggil method milik super class |
| `@Override` | Menandai method yang ditulis ulang di subclass (*method overriding*) |
| `protected` | Atribut bisa diakses oleh class itu sendiri dan subclass-nya |

### 4. Polymorphism
Pada method `main`, objek subclass disimpan dalam array bertipe super class, contohnya `Employee[]`. Saat `tampilkanInfo()` dipanggil, Java menjalankan versi method milik objek aslinya. Konsep ini disebut **polymorphism**.

## Penjelasan Per Soal

### Soal 1: Employee

Struktur class:

```
Employee
├── Manager
│   └── Director      (multilevel)
├── Programmer
└── Designer          (class turunan tambahan)
```

- **Employee**: super class dengan atribut `nama` dan `gajiPokok`, serta method `hitungGaji()` dan `tampilkanInfo()`.
- **Manager**: menambah `tunjanganJabatan`. Method `hitungGaji()` di-override menjadi gaji pokok + tunjangan.
- **Programmer**: menambah `bahasaPemrograman`.
- **Designer**: class turunan tambahan dengan atribut `tools`.
- **Director**: turunan dari `Manager`, menambah `bonusTahunan`. Gajinya = gaji `Manager` + bonus.

### Soal 2: Fruits

Struktur class:

```
Fruits
├── CitrusFruits
│   ├── Orange        (multilevel)
│   └── Lemon         (multilevel)
├── Apple
└── Banana
```

- **Fruits**: super class dengan atribut `nama` dan `warna`, serta method `info()`.
- **CitrusFruits**: kelompok buah jeruk, menambah atribut `rasa`.
- **Orange** dan **Lemon**: turunan dari `CitrusFruits` (multilevel).
- **Apple** dan **Banana**: turunan langsung dari `Fruits` (hierarchical).

### Soal 3: Person

Struktur class:

```
Person
├── Student
│   └── GraduateStudent   (multilevel)
├── Lecturer
└── Staff
```

- **Person**: super class dengan atribut `nama` dan `umur`, serta method `perkenalan()`.
- **Student**: menambah `nim` dan `jurusan`.
- **Lecturer**: menambah `nidn` dan `mataKuliah`.
- **Staff**: menambah `bagian`.
- **GraduateStudent**: turunan dari `Student`, menambah `judulTesis`.

## Cara Menjalankan

Pastikan JDK sudah terpasang, lalu jalankan di terminal:

```bash
# Soal 1
javac Soal1Employee.java
java Soal1Employee

# Soal 2
javac Soal2Fruits.java
java Soal2Fruits

# Soal 3
javac Soal3Person.java
java Soal3Person
```

## Contoh Output (Soal 1)

```
Jabatan   : Programmer
Nama      : Andi
Gaji      : Rp7000000.0
Bahasa    : Java
------------------------------
Jabatan   : Designer
Nama      : Sinta
Gaji      : Rp6500000.0
Tools     : Figma
------------------------------
Jabatan   : Manager
Nama      : Budi
Gaji      : Rp1.3E7
------------------------------
Jabatan   : Director
Nama      : Rina
Gaji      : Rp3.8E7
------------------------------
```

## Kesimpulan

Dengan inheritance, atribut dan method umum cukup ditulis sekali di super class, lalu dipakai ulang oleh subclass. Subclass hanya menambahkan atau mengubah (*override*) hal yang khusus. Hasilnya, kode lebih ringkas, rapi, dan mudah dikembangkan.
