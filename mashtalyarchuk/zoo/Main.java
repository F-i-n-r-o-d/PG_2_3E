package mashtalyarchuk.zoo;

public class Main {
    public static void main(String[] args) {
        Pes zerik = new Pes();

        Kocka micka = new Kocka();

        Zvire[] zoo = {zerik, micka};

        for (Zvire zvire : zoo) {
            zvire.vydejZvuk();
        }
    }
}
