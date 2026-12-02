package mashtalyarchuk.zoo;

public class Kocka extends Zvire {
    public Kocka() {
        super("univerzitni jmeno kocky", 30);
    }

    @Override
    public void vydejZvuk() {
        IO.println("mňau");
    }
    
}
