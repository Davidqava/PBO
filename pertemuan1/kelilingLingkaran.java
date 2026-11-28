public class kelilingLingkaran {
    // Fungsi
    static double hitungKeliling(double r) {
        return 2 * Math.PI * r;
    }

    public static void main(String[] args) {
        double r = 7;  // nilai jari-jari

        double keliling = hitungKeliling(r);
        System.out.println("Jari-jari = " + r);
        System.out.println("Keliling Lingkaran = " + keliling);
    }
}