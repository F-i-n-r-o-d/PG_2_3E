package straka.zoo;

public class Kocka extends Zvire {

    public Kocka() {
        super("univerzalni jmeno pro kocku", 16);
    }

    @Override 
    public void vydejZvuk() {
        IO.println("vrceni");
    }
}
