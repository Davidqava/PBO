
package pertemuan09;

public class Transaksi {

    private Pelanggan pelanggan;
    private int jam;
    private int persenPoin;
    private int biaya;
    private int diskonDurasi;
    private int diskonPoin;

    public Transaksi(Pelanggan pelanggan, int jam, int persenPoin) {
        this.pelanggan = pelanggan;
        this.jam = jam;
        this.persenPoin = persenPoin;

        hitungBiaya();
    }

    private void hitungBiaya() {
        int tarif = pelanggan.getTarif(pelanggan.getPaket());

        int subtotal = tarif * jam;

        diskonDurasi = 0;
        diskonPoin = 0;

        if (jam >= 3) {
            diskonDurasi = 10;
        }

        int setelahDiskonDurasi =
                subtotal - (subtotal * diskonDurasi / 100);

        diskonPoin = persenPoin;

        biaya = setelahDiskonDurasi -
                (setelahDiskonDurasi * diskonPoin / 100);
    }

    public int getBiaya() {
        return biaya;
    }

    public int getJam() {
        return jam;
    }

    public void cetakStruk() {
        System.out.println("\n====== STRUK BILLING ======");
        System.out.println("Nama       : " + pelanggan.getNama());
        System.out.println("Status     : " + pelanggan.getStatus());
        System.out.println("Paket      : " +
                pelanggan.getNamaPaket(pelanggan.getPaket()));
        System.out.println("Tarif      : Rp " +
                pelanggan.getTarif(pelanggan.getPaket()));
        System.out.println("Durasi     : " + jam + " jam");
        System.out.println("Diskon Jam : " + diskonDurasi + "%");
        System.out.println("Diskon Poin: " + diskonPoin + "%");
        System.out.println("--------------------------");
        System.out.println("Total      : Rp " + biaya);
        System.out.println("==========================");
    }

    public String ringkas() {
        return pelanggan.getNama() + " | " +
                pelanggan.getNamaPaket(pelanggan.getPaket()) +
                " | " + jam + " jam | Rp " + biaya;
    }
}
