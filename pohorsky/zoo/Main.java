package pohorsky.zoo;

public class Main {
    public static void main(String[] args) {

        Pes zerik = new Pes();
        zerik.spi();
        zerik.vrtOcasem();
        Kocka micka = new Kocka();

        zvire[] zoo = {zerik, micka};

        for(zvire zvire : zoo) {
            zvire.vydejZvuk();
        }
    }   
}
