import java.util.Scanner;

class Tabung {
    private double jariJari;
    private double tinggi;

    public Tabung(double jariJari, double tinggi); {
        this.jariJari = jariJari;
        this.tinggi = tinggi;
    }

    public double hitungLuas() {
        return 2 * Math.PI * jariJari * (jariJari + tinggi);
    }
}

public class luas_tabung {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Program tabung");
        System.out.print("Masukkan jariJari: ");
        double jariJari = input.nextDouble();
        System.out.print("Masukkan tinggi: ");
        double tinggi = input.nextDouble();

        Tabung tabung = new Tabung(jariJari, tinggi);

        System.out.println("Hasil tabung:");
        System.out.println("luas permukaan tabungnya adalah:" + tabung.hitungLuas());

        input.close();
    }
}