public class KelilingPersegipanjang {
    // Fungsi
    static int hitungKeliling(int panjang, int lebar) {
        return 2 * (panjang + lebar);
    }

    public static void main(String[] args) {
        int panjang = 8;  // nilai panjang
        int lebar = 4;    // nilai lebar

        int keliling = hitungKeliling(panjang, lebar);
        System.out.println("Panjang = " + panjang + ", Lebar = " + lebar);
        System.out.println("Keliling Persegi Panjang = " + keliling);
    }
}