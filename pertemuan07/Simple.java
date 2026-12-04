public class Simple {
    static void ubahsimple(int n) {
        System.out.println("[ubahsimple] n sebelum = " + n);
        n = n + 100;
        System.out.println("[ubahsimple] n sesudah = " + n);
    }

    public static void main(String[] args) {
        int angka = 10;
        System.out.println("[main] angka sebelum = " + angka);
        ubahsimple(angka);
        System.out.println("[main] angka sesudah = " + angka);
    }
}