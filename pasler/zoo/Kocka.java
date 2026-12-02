package pasler.zoo;

public class Kocka extends Zvire {

    public Kocka() {
        super("univerzální jméno pro kočku", 30);
    }

    @Override
    public void vydejZvuk() {
        IO.println("Mnau");
    }
}
