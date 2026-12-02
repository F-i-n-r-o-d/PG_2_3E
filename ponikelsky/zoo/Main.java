package ponikelsky.zoo;

public class Main {
    public static void main(String[] args){
        System.out.println("Ahoj");
        IO.println("Ahojda");
        /*Zvire pepa = new Pes("Pepík",17);
        pepa.spi();
        IO.println(pepa.toString());*/

        Pes zerik = new Pes();
        zerik.spi();
        zerik.vrtOcasem();

        Kocka mourek = new Kocka();

        Zvire[] zoo = {zerik, mourek};

        for (Zvire zvire : zoo){
            zvire.vydejZvuk();
        }

    }
}
