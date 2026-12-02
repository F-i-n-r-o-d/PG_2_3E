package niscak.Zkousky_ukoly.zoo;

public class Pes extends Zvire {

    public Pes() {
        super("univerzální jmeno pro psa", 15);
    }

    @Override 
    public void spi() {
        super.spi();
        IO.println("vrrrr");
    }

    public void vrtOcasem() {
        IO.println("vrtím ocasem");
    }

    @Override
    public void vydejZvuk() {
        IO.println("haf haf haf ");
    }


}
