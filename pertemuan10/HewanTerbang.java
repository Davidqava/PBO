package pertemuan10;

// KATEGORI 3: hewan yang TERBANG (alat gerak: sayap)
public class HewanTerbang extends Hewan {

    // Contoh hewan sudah ada di dalam class ini: {jenis, ketinggian maks (m), habitat}
    private static final String[][] CONTOH = {
        {"Elang",     "1500", "hutan dan pegunungan"},
        {"Merpati",   "300",  "perkotaan dan permukiman"},
        {"Kelelawar", "200",  "gua dan hutan"}
    };

    protected double ketinggianMaks;

    public HewanTerbang(String nama, int umur, String jenis) {
        super(nama, umur, jenis, "sayap", cari(jenis, 2, "tidak diketahui"));
        this.ketinggianMaks = Double.parseDouble(cari(jenis, 1, "100"));
    }

    private static String cari(String jenis, int kolom, String bawaan) {
        for (String[] data : CONTOH) {
            if (data[0].equalsIgnoreCase(jenis)) {
                return data[kolom];
            }
        }
        return bawaan;
    }

    public static void tampilkanContoh() {
        System.out.print("Contoh hewan terbang: ");
        for (String[] data : CONTOH) {
            System.out.print(data[0] + " ");
        }
        System.out.println();
    }

    public void terbang() {
        kurangiEnergi(10);
        String gaya = "terbang";
        if (jenis.equalsIgnoreCase("Merpati")) {
            gaya = "terbang rendah secara berkelompok";
        } else if (jenis.equalsIgnoreCase("Elang")) {
            gaya = "terbang melayang tinggi";
        }
        System.out.println(label() + " " + gaya + " menggunakan " + alatGerak + " setinggi "
                + ketinggianMaks + " m. Energi: " + energi);
    }

    @Override
    public void bergerak() {
        terbang();
    }

    @Override
    public void kebiasaan() {
        System.out.println(label() + " bergerak dengan terbang menggunakan " + alatGerak
                + ", habitatnya di " + getHabitat() + ".");
        if (jenis.equalsIgnoreCase("Elang")) {
            System.out.println("   -> berburu mangsa dari ketinggian.");
        } else if (jenis.equalsIgnoreCase("Kelelawar")) {
            System.out.println("   -> aktif pada malam hari dan tidur menggantung.");
        }
    }

    @Override
    public void suara() {
        switch (jenis) {
            case "Elang":     System.out.println(label() + " memekik: kiiiik!"); break;
            case "Merpati":   System.out.println(label() + " mendekur: grrr-uuk!"); break;
            case "Kelelawar": System.out.println(label() + " mencicit: ngiiik!"); break;
            default:          super.suara();
        }
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Ketinggian maks: " + ketinggianMaks + " m");
    }
}
