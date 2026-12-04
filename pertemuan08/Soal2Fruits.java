class Fruits {
    protected String nama;
    protected String warna;

    public Fruits(String nama, String warna) {
        this.nama = nama;
        this.warna = warna;
    }

    public void info() {
        System.out.println("Buah      : " + nama);
        System.out.println("Warna     : " + warna);
    }
}

// Hierarchical: Fruits -> CitrusFruits, Apple, Banana
class CitrusFruits extends Fruits {
    protected String rasa;

    public CitrusFruits(String nama, String warna, String rasa) {
        super(nama, warna);
        this.rasa = rasa;
    }

    @Override
    public void info() {
        super.info();
        System.out.println("Rasa      : " + rasa);
    }
}

class Apple extends Fruits {
    public Apple(String warna) {
        super("Apel", warna);
    }

    @Override
    public void info() {
        super.info();
        System.out.println("Ket       : Kaya serat dan vitamin C");
    }
}

class Banana extends Fruits {
    public Banana() {
        super("Pisang", "Kuning");
    }

    @Override
    public void info() {
        super.info();
        System.out.println("Ket       : Kaya kalium");
    }
}

// Multilevel: Fruits -> CitrusFruits -> Orange / Lemon
class Orange extends CitrusFruits {
    public Orange() {
        super("Jeruk", "Oranye", "Manis asam");
    }

    @Override
    public void info() {
        super.info();
        System.out.println("Ket       : Sumber vitamin C");
    }
}

class Lemon extends CitrusFruits {
    public Lemon() {
        super("Lemon", "Kuning", "Sangat asam");
    }

    @Override
    public void info() {
        super.info();
        System.out.println("Ket       : Cocok untuk minuman segar");
    }
}

public class Soal2Fruits {
    public static void main(String[] args) {
        Fruits[] daftar = {
            new Apple("Merah"),
            new Banana(),
            new Orange(),
            new Lemon()
        };

        for (Fruits f : daftar) {
            f.info();
            System.out.println("------------------------------");
        }
    }
}