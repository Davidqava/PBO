package pertemuan10;

// KATEGORI 2: hewan yang BERENANG (alat gerak: sirip)
public class HewanBerenang extends Hewan {

    // Contoh hewan sudah ada di dalam class ini: {jenis, kedalaman maks (m), habitat}
    private static final String[][] CONTOH = {
        {"Hiu",         "1000", "laut dalam"},
        {"Lumba-lumba", "300",  "laut dangkal dan pesisir"},
        {"Paus",        "2000", "samudra"}
    };

    protected double kedalamanMaks;

    public HewanBerenang(String nama, int umur, String jenis) {
        super(nama, umur, jenis, "sirip", cari(jenis, 2, "tidak diketahui"));
        this.kedalamanMaks = Double.parseDouble(cari(jenis, 1, "100"));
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
        System.out.print("Contoh hewan berenang: ");
        for (String[] data : CONTOH) {
            System.out.print(data[0] + " ");
        }
        System.out.println();
    }

    public void berenang() {
        kurangiEnergi(7);
        String gaya = "berenang";
        if (jenis.equalsIgnoreCase("Lumba-lumba")) {
            gaya = "berenang sambil melompat di atas air";
        } else if (jenis.equalsIgnoreCase("Paus")) {
            gaya = "berenang menyelam ke dasar samudra";
        }
        System.out.println(label() + " " + gaya + " menggunakan " + alatGerak
                + " sampai kedalaman " + kedalamanMaks + " m. Energi: " + energi);
    }

    @Override
    public void bergerak() {
        berenang();
    }

    @Override
    public void kebiasaan() {
        System.out.println(label() + " bergerak dengan berenang menggunakan " + alatGerak
                + ", habitatnya di " + getHabitat() + ".");
        if (jenis.equalsIgnoreCase("Hiu")) {
            System.out.println("   -> pemangsa yang terus berenang agar bisa bernapas.");
        }
    }

    @Override
    public void suara() {
        switch (jenis) {
            case "Hiu":         System.out.println(label() + " diam (hanya gelembung udara)."); break;
            case "Lumba-lumba": System.out.println(label() + " bersuara: ciit ciit!"); break;
            case "Paus":        System.out.println(label() + " bernyanyi: wuuuu-ooo!"); break;
            default:            super.suara();
        }
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Kedalaman maks: " + kedalamanMaks + " m");
    }
}