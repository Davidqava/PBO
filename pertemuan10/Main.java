import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static Scanner input = new Scanner(System.in);
    static ArrayList<Hewan> daftarHewan = new ArrayList<>();

    // ===== Method bantu untuk membaca input =====
    static int bacaAngka(String pesan) {
        while (true) {
            System.out.print(pesan);
            try {
                int n = Integer.parseInt(input.nextLine().trim());
                if (n >= 0) {
                    return n;
                }
            } catch (NumberFormatException e) {
                // abaikan, minta input lagi
            }
            System.out.println("   Input harus berupa angka bulat (0 atau lebih).");
        }
    }

    static String bacaTeks(String pesan) {
        while (true) {
            System.out.print(pesan);
            String teks = input.nextLine().trim();
            if (!teks.isEmpty()) {
                return teks;
            }
            System.out.println("   Input tidak boleh kosong.");
        }
    }

    // Huruf pertama besar, sisanya kecil (sapi -> Sapi, LUMBA-LUMBA -> Lumba-lumba)
    static String rapikan(String teks) {
        return teks.substring(0, 1).toUpperCase() + teks.substring(1).toLowerCase();
    }

    // ===== Membuat hewan sesuai kategori yang dipilih =====
    static Hewan buatHewan(int kategori) {
        System.out.println();
        switch (kategori) {
            case 1: HewanBerjalan.tampilkanContoh(); break;
            case 2: HewanBerenang.tampilkanContoh(); break;
            default: HewanTerbang.tampilkanContoh(); break;
        }

        String nama = bacaTeks("Nama hewan   : ");
        int umur = bacaAngka("Umur (tahun) : ");
        String jenis = rapikan(bacaTeks("Jenis hewan  : "));

        // Polymorphism: semua disimpan sebagai tipe Hewan
        Hewan h;
        switch (kategori) {
            case 1:  h = new HewanBerjalan(nama, umur, jenis); break;
            case 2:  h = new HewanBerenang(nama, umur, jenis); break;
            default: h = new HewanTerbang(nama, umur, jenis); break;
        }
        return h;
    }

    // ===== Menampilkan semua hewan (runtime polymorphism) =====
    static void tampilkanSemua() {
        if (daftarHewan.isEmpty()) {
            System.out.println("\nBelum ada hewan yang diinput.");
            return;
        }
        System.out.println("\n############ DAFTAR HEWAN ############");
        for (Hewan h : daftarHewan) {
            h.kebiasaan();      // cara gerak, alat gerak, habitat
            h.bergerak();       // method sama, perilaku beda
            h.suara();
            h.makan();
            System.out.println("--- Info ---");
            h.tampilkanInfo();
            System.out.println("======================================");
        }
    }

    public static void main(String[] args) {
        System.out.println("===== POLYMORPHISM: BERJALAN, BERENANG, TERBANG =====");

        int pilihan;
        do {
            System.out.println("\n========== MENU ==========");
            System.out.println("1. Tambah hewan BERJALAN");
            System.out.println("2. Tambah hewan BERENANG");
            System.out.println("3. Tambah hewan TERBANG");
            System.out.println("4. Tampilkan semua hewan");
            System.out.println("5. Ubah habitat hewan");
            System.out.println("0. Keluar");
            pilihan = bacaAngka("Pilih menu: ");

            switch (pilihan) {
                case 1:
                case 2:
                case 3:
                    daftarHewan.add(buatHewan(pilihan));
                    System.out.println("Hewan berhasil ditambahkan.");
                    break;
                case 4:
                    tampilkanSemua();
                    break;
                case 5:
                    if (daftarHewan.isEmpty()) {
                        System.out.println("\nBelum ada hewan yang diinput.");
                    } else {
                        System.out.println();
                        for (int i = 0; i < daftarHewan.size(); i++) {
                            Hewan h = daftarHewan.get(i);
                            System.out.println((i + 1) + ". " + h.getNama() + " (" + h.jenis + ")"
                                    + " - habitat: " + h.getHabitat());
                        }
                        int no = bacaAngka("Nomor hewan: ");
                        if (no >= 1 && no <= daftarHewan.size()) {
                            // habitat private -> diubah lewat setter
                            daftarHewan.get(no - 1).setHabitat(bacaTeks("Habitat baru : "));
                            System.out.println("Habitat berhasil diubah.");
                        } else {
                            System.out.println("Nomor tidak valid.");
                        }
                    }
                    break;
                case 0:
                    System.out.println("Program selesai.");
                    break;
                default:
                    System.out.println("Menu tidak tersedia.");
            }
        } while (pilihan != 0);

        input.close();
    }
}