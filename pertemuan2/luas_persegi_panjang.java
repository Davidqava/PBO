import java.util.Scanner;

class PersegiPanjang {
    private double panjang;
    private double lebar;

    public PersegiPanjang(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    public double hitungLuas() {
        return panjang * lebar;
    }
}

public class luas_persegi_panjang {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Program persegi panjang");
        
        System.out.print("Masukkan panjang: ");
        double panjang = input.nextDouble();
        
        System.out.print("Masukkan lebar: ");
        double lebar = input.nextDouble();

        PersegiPanjang persegiPanjang = new PersegiPanjang(panjang, lebar);

        System.out.println("Hasil persegi panjang:");
        System.out.println("luas persegi panjangnya adalah:" + persegiPanjang.hitungLuas());

        input.close();
    }
}