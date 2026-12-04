package pertemuan06;

public class Pelanggan {
    private String nama;
    private int member, paket, poin; // member: 1 member, 2 bukan

    // constructor lengkap (dengan poin awal)
    public Pelanggan(String nama, int member, int poin) {
        this.nama = nama;
        this.member = member;
        if (member == 1 && poin > 0) this.poin = poin;
    }

    // constructor tanpa poin (poin otomatis 0)
    public Pelanggan(String nama, int member) {
        this(nama, member, 0);
    }

    // setter
    public void setPaket(int paket) {
        if (paket >= 1 && paket <= 3) this.paket = paket;
    }

    public void tambahPoin(int tambah) {
        if (member == 1 && tambah > 0) poin += tambah;
    }

    // getter
    public String getNama() { return nama; }
    public int getMember() { return member; }
    public int getPaket() { return paket; }
    public int getPoin() { return poin; }

    public String getStatus() {
        if (member == 1) return "Member";
        return "Non-member";
    }

    public String getNamaPaket(int nomor) {
        if (nomor == 1) return "Reguler";
        if (nomor == 2) return "Gaming";
        if (nomor == 3) return "VIP";
        return "-";
    }

    public int getTarif(int nomor) {
        if (nomor < 1 || nomor > 3) return 0;
        int harga = nomor * 4000;
        if (member == 1) harga -= (nomor + 1) * 500;
        return harga;
    }

    // 10 poin = 1% diskon, maksimal 20%, hanya untuk member
    public int getPersenPoin() {
        if (member != 1) return 0;
        int persen = poin / 10;
        if (persen > 20) persen = 20;
        return persen;
    }
}