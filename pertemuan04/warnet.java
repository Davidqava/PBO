//week 2: class declaration, data typs, math method
//week 3: switch, if else
//week 4: method, parameter, return value

package pertemuan04;

import java.util.Scanner;

public class warnet {

    public static int getTarif(int paket) {
        switch (paket) {
            case 1:
                return 4000;
            case 2:
                return 6000;
            case 3:
                return 12000;
            default:
                return 0;
        }
    }

    public static int hitungBiaya(int jam, int tarif) {
        return jam * tarif;
    }

    public static int hitungDiskon(int jam, int biaya) {
        if (jam >= 3) {
            return (int) Math.round(biaya * 0.1);
        }
        return 0;
    }

    public static void cetakStruk(String nama, int jam, int biaya, int diskon, int total) {
        System.out.println("\n--- STRUK ---");
        System.out.printf("Pelanggan : %s%n", nama);
        System.out.printf("Durasi    : %d jam%n", jam);
        System.out.printf("Biaya     : Rp %d%n", biaya);
        System.out.printf("Diskon    : Rp %d%n", diskon);
        System.out.printf("TOTAL     : Rp %d%n", total);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("=== BILLING WARNET ===");
        System.out.println("1. Reguler (Rp 4000/jam)");
        System.out.println("2. Gaming (Rp 6000/jam)");
        System.out.println("3. VVIP (Rp 12000/jam)");

        System.out.print("Nama pelanggan : ");
        String nama = in.nextLine();

        System.out.print("Pilih paket    : ");
        int paket = in.nextInt();

        System.out.print("Durasi (jam)   : ");
        int jam = in.nextInt();

        int tarif = getTarif(paket);

        if (tarif == 0 || jam <= 0) {
            System.out.println("Input tidak valid!");
        } else {
            int biaya = hitungBiaya(jam, tarif);
            int diskon = hitungDiskon(jam, biaya);
            int total = biaya - diskon;
            cetakStruk(nama, jam, biaya, diskon, total);
        }

        in.close();
    }
}