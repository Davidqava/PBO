package pertemuan10;

public class Main {

    // Polymorphism: parameter bertipe Hewan, objek aslinya subclass kategori apa saja
    static void tampilkanKategori(String judul, Hewan[] kelompok) {
        System.out.println("\n############ " + judul + " ############");
        for (Hewan h : kelompok) {
            h.kebiasaan();      // cara gerak, alat gerak, habitat
            h.bergerak();       // runtime polymorphism
            h.suara();
            h.makan();
            System.out.println("--- Info ---");
            h.tampilkanInfo();
            System.out.println("======================================");
        }
    }

    public static void main(String[] args) {
        System.out.println("===== POLYMORPHISM: BERJALAN, BERENANG, TERBANG =====\n");
        HewanBerjalan.tampilkanContoh();
        HewanBerenang.tampilkanContoh();
        HewanTerbang.tampilkanContoh();

        // Jenis hewan cukup ditulis namanya, habitat & data lain sudah ada di dalam kategori
        Hewan[] berjalan = {
            new HewanBerjalan("Bessie", 4, "Sapi"),
            new HewanBerjalan("Gembul", 2, "Kambing"),
            new HewanBerjalan("Sumba", 6, "Kuda"),
            new HewanBerjalan("Jago", 1, "Ayam")
        };

        Hewan[] berenang = {
            new HewanBerenang("Jaws", 10, "Hiu"),
            new HewanBerenang("Flipper", 5, "Lumba-lumba"),
            new HewanBerenang("Moby", 30, "Paus")
        };

        Hewan[] terbang = {
            new HewanTerbang("Rajawali", 5, "Elang"),
            new HewanTerbang("Dara", 2, "Merpati"),
            new HewanTerbang("Batty", 1, "Kelelawar")
        };

        tampilkanKategori("HEWAN BERJALAN (alat gerak: kaki)", berjalan);
        tampilkanKategori("HEWAN BERENANG (alat gerak: sirip)", berenang);
        tampilkanKategori("HEWAN TERBANG (alat gerak: sayap)", terbang);

        // Akses atribut private lewat getter/setter
        HewanBerjalan s = new HewanBerjalan("Moo", 3, "Sapi");
        s.setNama("Moo Kecil");
        s.setHabitat("kandang dan kebun rumput");
        System.out.println("\n" + s.jenis + " bernama " + s.getNama()
                + ", habitat: " + s.getHabitat());

        // Downcasting: akses method khusus subclass
        Hewan x = new HewanTerbang("Garuda", 4, "Elang");
        if (x instanceof HewanTerbang) {
            ((HewanTerbang) x).terbang();
        }
    }
}