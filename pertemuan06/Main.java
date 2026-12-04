package pertemuan06;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("=== BILLING WARNET ===\n1. Lihat info paket, lalu mulai billing\n2. Langsung mulai billing\n3. Keluar");
        System.out.print("Pilih menu: ");
        int menu = in.nextInt();

        if (menu == 3) {
            System.out.println("Terima kasih, sampai jumpa!");
            in.close();
            return;
        }
        if (menu != 1 && menu != 2) {
            System.out.println("Menu tidak valid!");
            in.close();
            return;
        }

        if (menu == 1) {
            System.out.println("\n==== INFO PAKET ====");
            System.out.println("1. REGULER - Rp 4000/jam (Member Rp 3000)\n   PC standar, internet 20 Mbps, kursi biasa");
            System.out.println("2. GAMING - Rp 8000/jam (Member Rp 6500)\n   PC gaming, internet 50 Mbps, headset, kursi gaming");
            System.out.println("3. VIP - Rp 12000/jam (Member Rp 10000)\n   PC high-end, internet 100 Mbps, ruang AC privat, snack gratis");
            System.out.println("Main 3 jam atau lebih dapat diskon 10%");
            System.out.println("Member: tiap 10 poin tambahan diskon 1% (maks 20%), 1 jam main 1 poin");
        }

        System.out.print("\nStatus pelanggan (1. member, 2. bukan member): ");
        int member = in.nextInt();
        if (member != 1 && member != 2) {
            System.out.println("Status tidak valid");
            in.close();
            return;
        }

        in.nextLine();
        System.out.print("Nama pelanggan: ");
        String nama = in.nextLine();
        int poin = 0;
        if (member == 1) {
            System.out.print("Poin member saat ini: ");
            poin = in.nextInt();
        }

        Pelanggan p = new Pelanggan(nama, member, poin); // constructor Pelanggan

        System.out.println();
        for (int i = 1; i <= 3; i++) {
            System.out.println(i + ". " + p.getNamaPaket(i) + " : Rp " + p.getTarif(i) + "/jam");
        }
        System.out.print("Pilih paket: ");
        p.setPaket(in.nextInt());

        System.out.print("Durasi (jam): ");
        int jam = in.nextInt();

        Transaksi t = new Transaksi(p, jam);

        if (t.getBiaya() <= 0) {
            System.out.println("Input tidak valid!");
        } else {
            t.cetakStruk();
            if (member == 1) {
                p.tambahPoin(t.getPoinDidapat());
                System.out.println("Poin : +" + t.getPoinDidapat() + " (total " + p.getPoin() + ")");
            }
        }

        in.close();
    }
}