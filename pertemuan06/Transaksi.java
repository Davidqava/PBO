package pertemuan06;

public class Transaksi {
    private Pelanggan pelanggan;
    private int jam;

    // constructor 1: jam diisi nanti lewat setJam
    public Transaksi(Pelanggan pelanggan) {
        this.pelanggan = pelanggan;
    }

    // constructor 2: jam langsung diisi
    public Transaksi(Pelanggan pelanggan, int jam) {
        this(pelanggan);
        setJam(jam);
    }

    public void setJam(int jam) {
        if (jam > 0) this.jam = jam;
    }

    public int getJam() { return jam; }

    public int getBiaya() {
        return jam * pelanggan.getTarif(pelanggan.getPaket());
    }

    // diskon 10% jika main >= 3 jam, ditambah diskon dari poin member
    public int getPersenDiskon() {
        int persen = pelanggan.getPersenPoin();
        if (jam >= 3) persen += 10;
        return persen;
    }

    public int getDiskon() {
        return (int) Math.round(getBiaya() * getPersenDiskon() / 100.0);
    }

    // member dapat 1 poin per jam
    public int getPoinDidapat() {
        if (pelanggan.getMember() == 1) return jam;
        return 0;
    }

    public void cetakStruk() {
        System.out.println("\n-----STRUK------");
        System.out.println("Pelanggan : " + pelanggan.getNama());
        System.out.println("Status    : " + pelanggan.getStatus());
        System.out.println("Paket     : " + pelanggan.getNamaPaket(pelanggan.getPaket()));
        System.out.println("Durasi    : " + jam + " jam");
        System.out.println("Biaya     : Rp " + getBiaya());
        System.out.println("Diskon    : Rp " + getDiskon() + " (" + getPersenDiskon() + "%)");
        System.out.println("Total     : Rp " + (getBiaya() - getDiskon()));
    }
}