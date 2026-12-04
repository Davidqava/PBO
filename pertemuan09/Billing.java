
package pertemuan09;

import java.util.Scanner;

public class Billing {

    private Scanner in;
    private Member[] daftarMember = new Member[15];
    private Transaksi[] riwayat = new Transaksi[10];
    private int jmlMember, jmlRiwayat;

    public Billing(Scanner in) {
        this.in = in;
    }

    public void infoPaket() {
        System.out.println("\n==== INFO PAKET ====");
        System.out.println("1. REGULER - Rp 4000/jam");
        System.out.println("2. GAMING - Rp 8000/jam");
        System.out.println("3. VIP - Rp 12000/jam");
        System.out.println("Member mendapat potongan harga");
        System.out.println("Main 3 jam atau lebih diskon 10%");
    }

    public void transaksi() {
        System.out.print("\nNama pelanggan : ");
        String nama = in.nextLine();

        Pelanggan p = ambilPelanggan(nama);
        if (p == null) return;

        Member m = cariMember(nama) >= 0 ?
                daftarMember[cariMember(nama)] : null;

        for (int i = 1; i <= 3; i++) {
            System.out.println(i + ". " + p.getNamaPaket(i)
                    + " Rp " + p.getTarif(i));
        }

        System.out.print("Pilih paket : ");
        p.setPaket(in.nextInt());

        System.out.print("Durasi (jam) : ");
        int jam = in.nextInt();
        in.nextLine();

        if (p.getPaket() == 0 || jam <= 0) {
            System.out.println("Input tidak valid!");
            return;
        }

        int diskon = m == null ? 0 : m.getPersenPoin();

        Transaksi t = new Transaksi(p, jam, diskon);
        t.cetakStruk();

        if (m != null) {
            m.tambahPoin(jam);
            System.out.println("Total poin: " + m.getPoin());
        }

        if (jmlRiwayat == 10) {
            for (int i = 1; i < 10; i++)
                riwayat[i - 1] = riwayat[i];
            jmlRiwayat--;
        }

        riwayat[jmlRiwayat++] = t;
    }

    private Pelanggan ambilPelanggan(String nama) {
        int idx = cariMember(nama);
        if (idx >= 0) return daftarMember[idx];

        System.out.print("1. Member  2. NonMember : ");
        int pilih = in.nextInt();
        in.nextLine();

        if (pilih == 1) {
            if (jmlMember == 15) {
                System.out.println("Member penuh!");
                return null;
            }

            Member m = new Member(nama);
            daftarMember[jmlMember++] = m;
            return m;
        }

        if (pilih == 2) return new NonMember(nama);

        System.out.println("Pilihan tidak valid!");
        return null;
    }

    private int cariMember(String nama) {
        for (int i = 0; i < jmlMember; i++) {
            if (daftarMember[i].getNama().equalsIgnoreCase(nama))
                return i;
        }
        return -1;
    }

    public void lihatMember() {
        System.out.println("\n==== DAFTAR MEMBER ====");
        for (int i = 0; i < jmlMember; i++)
            System.out.println(daftarMember[i].getNama()
                    + " - " + daftarMember[i].getPoin() + " poin");

        if (jmlMember == 0) System.out.println("Belum ada member");
    }

    public void lihatRiwayat() {
        System.out.println("\n==== RIWAYAT ====");
        for (int i = 0; i < jmlRiwayat; i++)
            System.out.println(riwayat[i].ringkas());

        if (jmlRiwayat == 0) System.out.println("Belum ada transaksi");
    }

    public void hapusMember() {
        System.out.print("Nama member : ");
        int idx = cariMember(in.nextLine());

        if (idx < 0) {
            System.out.println("Member tidak ditemukan");
            return;
        }

        for (int i = idx; i < jmlMember - 1; i++)
            daftarMember[i] = daftarMember[i + 1];

        daftarMember[--jmlMember] = null;
        System.out.println("Member berhasil dihapus");
    }

    public void tutup() {
        daftarMember = new Member[15];
        riwayat = new Transaksi[10];
        jmlMember = 0;
        jmlRiwayat = 0;
    }
}
