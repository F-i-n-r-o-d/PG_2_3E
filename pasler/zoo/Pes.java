package pasler.zoo;

public class Pes extends Zvire {

    public Pes() {
        super("univerzální jméno pro psa", 15);
    }

    @Override
    public void spi() {
        super.spi();
        IO.println("vrrrr");
    }

    public void vrtOcasem() {
        IO.println("vrteni");
    }

    @Override
    public void vydejZvuk() {
        IO.println("Haf");
    }
}
