package niscak.Zkousky_ukoly.zoo;

public class Main {
    public static void main(String[] args) {
        IO.println("ahoj");

        Pes zerik = new Pes();
        zerik.spi();
        zerik.vrtOcasem();

        Kocka micka = new Kocka();


        


        Zvire[] zoo = {
            zerik, micka
        }; 

        for(Zvire zvire : zoo) {
            zvire.vydejZvuk();
        }


    }
}
