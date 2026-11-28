class Employee {
    protected String nama;
    protected double gajiPokok;

    public Employee(String nama, double gajiPokok) {
        this.nama = nama;
        this.gajiPokok = gajiPokok;
    }

    public double hitungGaji() {
        return gajiPokok;
    }

    public void tampilkanInfo() {
        System.out.println("Nama      : " + nama);
        System.out.println("Gaji      : Rp" + hitungGaji());
    }
}

// Hierarchical: Employee -> Manager, Programmer, Designer
class Manager extends Employee {
    protected double tunjanganJabatan;

    public Manager(String nama, double gajiPokok, double tunjanganJabatan) {
        super(nama, gajiPokok);
        this.tunjanganJabatan = tunjanganJabatan;
    }

    @Override
    public double hitungGaji() {
        return gajiPokok + tunjanganJabatan;
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("Jabatan   : Manager");
        super.tampilkanInfo();
    }
}

class Programmer extends Employee {
    private String bahasaPemrograman;

    public Programmer(String nama, double gajiPokok, String bahasaPemrograman) {
        super(nama, gajiPokok);
        this.bahasaPemrograman = bahasaPemrograman;
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("Jabatan   : Programmer");
        super.tampilkanInfo();
        System.out.println("Bahasa    : " + bahasaPemrograman);
    }
}

class Designer extends Employee {
    private String tools;

    public Designer(String nama, double gajiPokok, String tools) {
        super(nama, gajiPokok);
        this.tools = tools;
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("Jabatan   : Designer");
        super.tampilkanInfo();
        System.out.println("Tools     : " + tools);
    }
}

// Multilevel: Employee -> Manager -> Director
class Director extends Manager {
    private double bonusTahunan;

    public Director(String nama, double gajiPokok, double tunjanganJabatan, double bonusTahunan) {
        super(nama, gajiPokok, tunjanganJabatan);
        this.bonusTahunan = bonusTahunan;
    }

    @Override
    public double hitungGaji() {
        return super.hitungGaji() + bonusTahunan;
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("Jabatan   : Director");
        System.out.println("Nama      : " + nama);
        System.out.println("Gaji      : Rp" + hitungGaji());
    }
}

public class Soal1Employee {
    public static void main(String[] args) {
        Employee[] daftar = {
            new Programmer("Andi", 7000000, "Java"),
            new Designer("Sinta", 6500000, "Figma"),
            new Manager("Budi", 10000000, 3000000),
            new Director("Rina", 15000000, 5000000, 20000000)
        };

        for (Employee e : daftar) {
            e.tampilkanInfo();
            System.out.println("------------------------------");
        }
    }
}