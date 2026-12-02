package straka.zoo;

public class Pes extends Zvire{
    public Pes() {
        super("univerzalni jmeno pro psa", 16);
    }

    @Override 
    public void spi() {
        IO.println("vrrr");
    }

    public void vrtOcasem() {
        IO.println("Vrtí ocasem");
    }

    @Override 
    public void vydejZvuk() {
        IO.println("Haf");
    }
}

