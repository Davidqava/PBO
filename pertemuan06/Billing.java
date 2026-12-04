package pertemuan06;

import java.util.Scanner;

public class Billing {
    private Scanner in;

    public Billing(Scanner in) {
        this.in = in;
    }

    public void infoPaket() {
        System.out.println("\n==== INFO PAKET ====");
        System.out.println("1. REGULER - Rp 4000/jam (Member Rp 3000)\n   PC standar, internet 20 Mbps, kursi biasa");
        System.out.println("2. GAMING - Rp 8000/jam (Member Rp 6500)\n   PC gaming, internet 50 Mbps, headset, kursi gaming");
        System.out.println("3. VIP - Rp 12000/jam (Member Rp 10000)\n   PC high-end, internet 100 Mbps, ruang AC privat, snack gratis");
        System.out.println("Main 3 jam atau lebih dapat diskon 10%");
    }

    public void transaksi() {
        System.out.print("\nStatus pelanggan (1. member, 2. bukan member) : ");
        int member = in.nextInt();
        if (member != 1 && member != 2) {
            System.out.println("Status tidak valid");
            return;
        }
        in.nextLine();
        System.out.print("Nama pelanggan : ");
        Pelanggan p = new Pelanggan(in.nextLine(), member);

        System.out.println();
        for (int i = 1; i <= 3; i++) {
            System.out.println(i + ". " + p.getNamaPaket(i) + " : Rp " + p.getTarif(i) + "/jam");
        }
        System.out.print("Pilih paket : ");
        p.setPaket(in.nextInt());

        Transaksi t = new Transaksi(p);
        System.out.print("Durasi (jam) : ");
        t.setJam(in.nextInt());

        if (t.getBiaya() <= 0) System.out.println("Input tidak valid!");
        else t.cetakStruk();
    }
}