
package pertemuan09;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        Billing billing = new Billing(in);

        int menu;

        do {

            System.out.println("\n=== BILLING WARNET ===");
            System.out.println("1. Info paket");
            System.out.println("2. Transaksi baru");
            System.out.println("3. Daftar member");
            System.out.println("4. Riwayat");
            System.out.println("5. Hapus member");
            System.out.println("0. Keluar");

            System.out.print("Pilih menu : ");

            menu = in.nextInt();
            in.nextLine();

            switch (menu) {

                case 1:
                    billing.infoPaket();
                    break;

                case 2:
                    billing.transaksi();
                    break;

                case 3:
                    billing.lihatMember();
                    break;

                case 4:
                    billing.lihatRiwayat();
                    break;

                case 5:
                    billing.hapusMember();
                    break;

                case 0:
                    System.out.println(
                            "Terima kasih, sampai jumpa!"
                    );
                    break;

                default:
                    System.out.println("Menu tidak valid!");
            }

        } while (menu != 0);

        billing.tutup();
        in.close();
    }
}


//buat menu untuk menambahkan member sama daftar pelanggan 
//buatkan turunan untuk jenis packet 
