public class mahasiswa {
    private String nama;
    private String NIM;
    private double nilaiTugas;
    private double nilaiUTS;
    private double nilaiUAS;

    public mahasiswa(String nama, String NIM, double nilaiTugas, double nilaiUTS, double nilaiUAS) {
        this.nama = nama;
        this.NIM = NIM;
        setnilaiTugas(nilaiTugas);
        setnilaiUTS(nilaiUTS);
        setnilaiUAS(nilaiUAS);
    }

    public String getnama() {
        return nama;
    }

    public String getNIM() {
        return NIM;
    }

    public double nilaiTugas() {
        return nilaiTugas;
    }

    public double nilaiUTS() {
        return nilaiUTS;
    }

    public double nilaiUAS() {
        return nilaiUAS;
    }

    // untuk menentukan nilai nilai
    public void setnilaiTugas(double n) {
        if (n >= 0 && n <= 100) nilaiTugas = n;
        else System.out.println("nilai tidak valid");
    }

    public void setnilaiUTS(double n) {
        if (n >= 0 && n <= 100) nilaiUTS = n;
        else System.out.println("nilai tidak valid");
    }

    public void setnilaiUAS(double n) {
        if (n >= 0 && n <= 100) nilaiUAS = n;
        else System.out.println("nilai tidak valid");
    }

    // menentukan nilai akhir dan status
    public double hitungnilaiakhir() {
        return nilaiTugas * nilaiUAS * nilaiUTS;
    }

    public static void tentukanstatus() {
        return;
    }
}