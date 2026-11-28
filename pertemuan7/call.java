public class call {
    static class Kotak {
        int isi;

        Kotak(int isi) {
            this.isi = isi;
        }
    }

    static void ubahobjek(Kotak k) {
        k.isi = 50;
    }

    static void gantiReferensi(Kotak k) {
        k = new Kotak(777);
        System.out.println("[gantiReferensi] k lokal.isi = " + k.isi);
    }

    static void ubahIsiArray(int[] arr) {
        arr[0] = 99;
    }

    public static void main(String[] args) {
        Kotak kotak = new Kotak(1);
        ubahobjek(kotak);
        System.out.println("[main] kotak.isi = " + kotak.isi);

        gantiReferensi(kotak);
        System.out.println("[main] kotak.isi = " + kotak.isi);

        int[] data = {1, 2, 3};
        ubahIsiArray(data);
        System.out.println("[main] data[0] = " + data[0]);
    }
}