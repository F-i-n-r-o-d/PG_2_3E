package mashtalyarchuk.zoo;

public class Pes extends Zvire {
    public Pes() {
        super("univerzitni jmeno psa", 15);
    }
    @Override 
    public void spi() {
        IO.println("zzz");
    }
    public void vrtOcasem(){
        IO.println("vrteni");
    }
    @Override
    public void vydejZvuk() {
        IO.println("haf");
    }
}