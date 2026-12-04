package pertemuan10;

public class HewanBerjalan extends Hewan {
    private static final String[][] CONTOH = {
        {"Sapi",    "4", "peternakan dan padang rumput"},
        {"Kambing", "4", "perbukitan dan peternakan"},
        {"Kuda",    "4", "padang rumput"},
        {"Ayam",    "2", "pekarangan dan kandang"}
    };

    protected int jumlahKaki;

    public HewanBerjalan(String nama, int umur, String jenis) {
        super(nama, umur, jenis, "kaki", cari(jenis, 2, "tidak diketahui"));
        this.jumlahKaki = Integer.parseInt(cari(jenis, 1, "4"));
    }

    // private static: pencarian data contoh, hanya dipakai di class ini
    private static String cari(String jenis, int kolom, String bawaan) {
        for (String[] data : CONTOH) {
            if (data[0].equalsIgnoreCase(jenis)) {
                return data[kolom];
            }
        }
        return bawaan;
    }

    public static void tampilkanContoh() {
        System.out.print("Contoh hewan berjalan: ");
        for (String[] data : CONTOH) {
            System.out.print(data[0] + " ");
        }
        System.out.println();
    }

    public void berjalan() {
        kurangiEnergi(5);
        String gaya = "berjalan";
        if (jenis.equalsIgnoreCase("Kuda")) {
            gaya = "berlari kencang";
        } else if (jenis.equalsIgnoreCase("Kambing")) {
            gaya = "berjalan lincah mendaki bukit";
        }
        System.out.println(label() + " " + gaya + " menggunakan " + jumlahKaki + " " + alatGerak
                + ". Energi: " + energi);
    }

    @Override
    public void bergerak() {
        berjalan();
    }

    @Override
    public void kebiasaan() {
        System.out.println(label() + " bergerak dengan berjalan menggunakan " + alatGerak
                + ", habitatnya di " + getHabitat() + ".");
        if (jenis.equalsIgnoreCase("Sapi")) {
            System.out.println("   -> memakan rumput lalu memamah biak.");
        } else if (jenis.equalsIgnoreCase("Ayam")) {
            System.out.println("   -> mengais tanah mencari biji-bijian.");
        }
    }

    @Override
    public void suara() {
        switch (jenis) {
            case "Sapi":    System.out.println(label() + " melenguh: moooo!"); break;
            case "Kambing": System.out.println(label() + " mengembik: mbeeek!"); break;
            case "Kuda":    System.out.println(label() + " meringkik: hihihi!"); break;
            case "Ayam":    System.out.println(label() + " berkokok: kukuruyuk!"); break;
            default:        super.suara();
        }
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Jumlah kaki: " + jumlahKaki);
    }
}
