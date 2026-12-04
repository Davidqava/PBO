package pertemuan09;

public class Pelanggan { //supper classnya
    private String nama;
    private String status;
    private int potongan;
    private int paket;

    public Pelanggan(String nama, String status, int potongan) {
        this.nama = nama;
        this.status = status;
        this.potongan = potongan;
    }
// getter untuk membaca atribute yang private
    public String getNama() {
        return nama;
    }

    public String getStatus() {
        return status;
    }

    public int getPaket() {
        return paket;
    }
//setter untuk mengubah paket
    public void setPaket(int paket) {
        if (paket >= 1 && paket <= 3) {
            this.paket = paket;
        } else {
            this.paket = 0;
        }
    }

    public String getNamaPaket(int nomor) {
        if (nomor == 1) return "Reguler";
        if (nomor == 2) return "Gaming";
        if (nomor == 3) return "VIP";
        return "-";
    }

    public int getTarif(int nomor) {
        if (nomor < 1 || nomor > 3) return 0;

        return nomor * 4000 - (nomor + 1) * potongan;
    }
}
