package niscak.Zkousky_ukoly.zoo;

public class Kocka extends Zvire {
    public Kocka() {
        super("univerzální jmeno pro kocku", 10);
    }

    @Override 
    public void vydejZvuk() {
        IO.println("mnau mnau ");
    }
}
