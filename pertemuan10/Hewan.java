package pertemuan10;
public class Hewan {
    private String nama;           
    private String habitat;         
    protected int umur;             
    protected double energi = 100;  
    protected String alatGerak;     
    public String jenis;            

    public Hewan(String nama, int umur, String jenis, String alatGerak, String habitat) {
        this.nama = nama;
        this.umur = umur;
        this.jenis = jenis;
        this.alatGerak = alatGerak;
        this.habitat = habitat;
    }

    
    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getHabitat() {
        return habitat;
    }

    public void setHabitat(String habitat) {
        this.habitat = habitat;
    }

    public double getEnergi() {
        return energi;
    }

    // private: hanya dipakai di dalam class Hewan
    private String formatNama() {
        return "[" + jenis + "] " + nama;
    }

   
    protected String label() {
        return formatNama();
    }

    
    protected void kurangiEnergi(double jumlah) {
        energi -= jumlah;
        if (energi < 0) {
            energi = 0;
        }
    }

    
    public void bergerak() {
        System.out.println(label() + " bergerak menggunakan " + alatGerak + ".");
    }

    public void kebiasaan() {
        System.out.println(label() + " punya kebiasaan umum hewan.");
    }

    public void suara() {
        System.out.println(label() + " mengeluarkan suara.");
    }

    public void makan() {
        energi = Math.min(100, energi + 20);
        System.out.println(label() + " makan. Energi sekarang: " + energi);
    }

    // Menampilkan alat gerak dan habitat
    public void tampilkanInfo() {
        System.out.println("Nama       : " + nama);
        System.out.println("Umur       : " + umur + " tahun");
        System.out.println("Alat gerak : " + alatGerak);
        System.out.println("Habitat    : " + habitat);
        System.out.println("Energi     : " + energi);
    }
}