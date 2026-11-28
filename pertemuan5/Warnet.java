import java.util.Scanner;

public class Warnet {
    public static int getpaket(int paket, int member) {
        // Week 3: switch
        switch (paket) {
            case 1:
                if (member == 1) {
                    return 3000;
                }
                return 4000;
            case 2:
                if (member == 1) {
                    return 6500;
                }
                return 8000;
            case 3:
                if (member == 1) {
                    return 10000;
                }
                return 12000;
            default:
                return 0;
        }
    }

    public static String namapaket(int paket) {
        switch (paket) {
            case 1:
                return "Reguler";
            case 2:
                return "Gaming";
            case 3:
                return "VIP";
            default:
                return "-";
        }
    }

    public static void infopaket() {
        System.out.println("\n=== INFO PAKET ===");
        System.out.println("1. REGULER : Rp 4000/jam (Member Rp 3000)");
        System.out.println("   PC standar, internet 20 Mbps, kursi biasa");
        System.out.println("2. GAMING  : Rp 8000/jam (Member Rp 6500)");
        System.out.println("   PC gaming, internet 50 Mbps, headset, kursi gaming");
        System.out.println("3. VIP     : Rp 12000/jam (Member Rp 10000)");
        System.out.println("   PC high-end, internet 100 Mbps, ruang AC privat, snack gratis");
        System.out.println("Main 3 jam atau lebih dapat diskon 10%");
    }

    public static int hitungbiaya(int jam, int tarif) {
        return jam * tarif;
    }

    public static int hitungdiskon(int jam, int biaya) {
        // Week 3: if else
        if (jam >= 3) {
            // Week 2: Math method
            return (int) Math.round(biaya * 0.1);
        }
        return 0;
    }

    public static void cetakstruk(String nama, int member, String paket, int jam, int biaya, int diskon, int total) {
        System.out.println("\n-----STRUK------");
        System.out.println("Pelanggan : " + nama);
        if (member == 1) {
            System.out.println("Status    : Member");
        } else {
            System.out.println("Status    : Non-member");
        }
        System.out.println("Paket     : " + paket);
        System.out.println("Durasi    : " + jam + " jam");
        System.out.println("Biaya     : Rp " + biaya);
        System.out.println("Diskon    : Rp " + diskon);
        System.out.println("Total     : Rp " + total);
    }

    public static void billing(Scanner in, String nama, int member) {
        System.out.println("\n1. Reguler : Rp " + getpaket(1, member) + "/jam");
        System.out.println("2. Gaming  : Rp " + getpaket(2, member) + "/jam");
        System.out.println("3. VIP     : Rp " + getpaket(3, member) + "/jam");
        System.out.println("Pilih paket :");
        int paket = in.nextInt();
        System.out.println("Durasi (jam) :");
        int jam = in.nextInt();

        int tarif = getpaket(paket, member);

        if (tarif == 0 || jam <= 0) {
            System.out.println("Input tidak valid!");
        } else {
            int biaya = hitungbiaya(jam, tarif);
            int diskon = hitungdiskon(jam, biaya);
            int total = biaya - diskon;
            cetakstruk(nama, member, namapaket(paket), jam, biaya, diskon, total);
        }
    }

    public static void transaksi(Scanner in) {
        System.out.println("\nStatus pelanggan (1. Member, 2. Bukan member) :");
        int status = in.nextInt();
        in.nextLine(); // buang enter yang tersisa setelah nextInt

        if (status == 1 || status == 2) {
            System.out.println("Nama pelanggan :");
            String nama = in.nextLine();
            billing(in, nama, status);
        } else {
            System.out.println("Status tidak valid!");
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("=== BILLING WARNET ===");
        System.out.println("1. Lihat info paket, lalu mulai billing");
        System.out.println("2. Langsung mulai billing");
        System.out.println("3. Keluar");
        System.out.println("Pilih menu :");
        int menu = in.nextInt();

        switch (menu) {
            case 1:
                infopaket();
                transaksi(in);
                break;
            case 2:
                transaksi(in);
                break;
            case 3:
                System.out.println("Terima kasih, sampai jumpa!");
                break;
            default:
                System.out.println("Menu tidak valid!");
        }

        in.close();
    }
}