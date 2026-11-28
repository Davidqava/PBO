class Person {
    protected String nama;
    protected int umur;

    public Person(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }

    public void perkenalan() {
        System.out.println("Nama      : " + nama);
        System.out.println("Umur      : " + umur + " tahun");
    }
}

// Hierarchical: Person -> Student, Lecturer, Staff
class Student extends Person {
    protected String nim;
    protected String jurusan;

    public Student(String nama, int umur, String nim, String jurusan) {
        super(nama, umur);
        this.nim = nim;
        this.jurusan = jurusan;
    }

    @Override
    public void perkenalan() {
        System.out.println("Status    : Mahasiswa");
        super.perkenalan();
        System.out.println("NIM       : " + nim);
        System.out.println("Jurusan   : " + jurusan);
    }
}

class Lecturer extends Person {
    private String nidn;
    private String mataKuliah;

    public Lecturer(String nama, int umur, String nidn, String mataKuliah) {
        super(nama, umur);
        this.nidn = nidn;
        this.mataKuliah = mataKuliah;
    }

    @Override
    public void perkenalan() {
        System.out.println("Status    : Dosen");
        super.perkenalan();
        System.out.println("NIDN      : " + nidn);
        System.out.println("Mengajar  : " + mataKuliah);
    }
}

class Staff extends Person {
    private String bagian;

    public Staff(String nama, int umur, String bagian) {
        super(nama, umur);
        this.bagian = bagian;
    }

    @Override
    public void perkenalan() {
        System.out.println("Status    : Staff");
        super.perkenalan();
        System.out.println("Bagian    : " + bagian);
    }
}

// Multilevel: Person -> Student -> GraduateStudent
class GraduateStudent extends Student {
    private String judulTesis;

    public GraduateStudent(String nama, int umur, String nim, String jurusan, String judulTesis) {
        super(nama, umur, nim, jurusan);
        this.judulTesis = judulTesis;
    }

    @Override
    public void perkenalan() {
        super.perkenalan();
        System.out.println("Judul Tesis: " + judulTesis);
    }
}

public class Soal3Person {
    public static void main(String[] args) {
        Person[] daftar = {
            new Student("Dewi", 20, "2024001", "Informatika"),
            new Lecturer("Pak Hadi", 45, "0412345678", "PBO"),
            new Staff("Rudi", 30, "Administrasi"),
            new GraduateStudent("Tono", 25, "2022099", "Informatika", "Deteksi Intrusi Jaringan")
        };

        for (Person p : daftar) {
            p.perkenalan();
            System.out.println("------------------------------");
        }
    }
}