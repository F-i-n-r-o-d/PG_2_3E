package straka.zoo;

public class Main {
    public static void main(String[] args) {
        Zvire pepa = new Zvire("pepa", 16);
        pepa.spi();
        IO.println(pepa.toString());
    
        Pes zerik = new Pes();
        zerik.spi();
        zerik.vrtOcasem();

        Kocka micka = new Kocka();
        
        Zvire[] zoo = {pepa, zerik, micka};

        for (Zvire zvire : zoo) {
            zvire.vydejZvuk();
        }
    }                               


}
