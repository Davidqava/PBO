public class CallingSequence {
    static int tambah(int a, int b) {
        System.out.println("[tambah] frame dibuat, a=" + a + ", b=" + b);
        int hasil = a + b;
        System.out.println("[tambah] mengembalikan " + hasil);
        return hasil;
    }

    static int hitung(int x) {
        System.out.println("[hitung] frame dibuat, x=" + x);
        int y = x * 2;
        int z = tambah(x, y);
        System.out.println("[hitung] menerima " + z + " dari tambah()");
        return z;
    }

    public static void main(String[] args) {
        int hasil = hitung(5);
        System.out.println("[main] hasil akhir = " + hasil);
    }
}