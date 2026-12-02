package duska.zoo;

public class Main {
    public static void main(String[]args) {
        Zvire pepa = new Zvire("pepa", 3);
        pepa.spi();

        IO.println(pepa.toString());
        
        IO.println("Ahoj");

        Pes zerik = new Pes();
        zerik.spi();
        //zerik.vrtOcasem();

        Kocka micka = new Kocka();

        Zvire[] zoo = {zerik, micka};

        for (Zvire zvire : zoo){

            
        }


    }
}
