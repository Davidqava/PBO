package pertemuan09;

// Child Class 1
public class Member extends Pelanggan {

    private int poin;

    public Member(String nama) {
        super(nama, "Member", 500);//super untuk memanggil constructor kelas induk
    }

    public int getPoin() { //getter untuk membaca jumlah point
        return poin;
    }

    public void tambahPoin(int tambah) {
        if (tambah > 0) {
            poin += tambah;
        }
    }

    public int getPersenPoin() {
        return Math.min(poin / 10, 20);
    }
}
