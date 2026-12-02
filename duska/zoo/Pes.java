package duska.zoo;

public class Pes extends Zvire {
    
    public Pes() {
        super("univerzalni jmeno pro psa", 15);
    }

    
    
    @Override 
    public void spi() {
        super.spi();
        IO.println("vrrr");
    }
    
}
