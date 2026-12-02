package duska.zoo;

public class Kocka extends Zvire{
    public Kocka() {
        super("univerzalni jmeno pro Kocku", 15);
    }
    
    @Override 
    public void spi() {
        super.spi();
        IO.println("mnau");
    }
}
