public class buku {
    String judul;
    String penulis;
    int Tahunterbit;

    public buku(String judul, String penulis, int Tahunterbit) {
        this.judul = judul;
        this.penulis = penulis;
        this.Tahunterbit = Tahunterbit;
    }

    public void tampilkaninfo() {
        System.out.println("judul       :" + judul);
        System.out.println("penulis     :" + penulis);
        System.out.println("Tahunterbit :" + Tahunterbit);
        System.out.println("------------");
    }

    public static void main(String[] args) {
        buku buku1 = new buku("Laskar pelangi", "andrea hirata", 2001);
        buku buku2 = new buku("hujan", "treliye", 2010);
        buku buku3 = new buku("si juki", "subagiyo", 2018);

        buku1.tampilkaninfo();
        buku2.tampilkaninfo();
        buku3.tampilkaninfo();
    }
}