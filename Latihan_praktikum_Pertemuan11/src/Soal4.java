public class Soal4 {
    public static void tarikSaldo(int saldo, int jumlah) throws Exception {
        if (jumlah <= 0) {
            throw new Exception("Jumlah penarikan harus lebih dari 0");
        }

        if (jumlah > saldo) {
            throw new Exception("Saldo tidak mencukupi");
        }

        System.out.println("Penarikan berhasil. Sisa saldo: " + (saldo - jumlah));
    }

    public static void main(String[] args) {
        int saldo = 50000;

        // Kasus gagal: jumlah penarikan lebih besar daripada saldo.
        try {
            tarikSaldo(saldo, 100000);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Contoh kasus berhasil.
        try {
            tarikSaldo(saldo, 20000);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
