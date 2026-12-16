package straka.zoo;

public class Zvire {
    private String jmeno;
    protected int vek;
    protected int hmotnost;

    public Zvire(String jmeno, int vek) {
        this.jmeno = jmeno;
        this.vek = vek;
    }

    public void spi() {
        IO.println("Chrrr");
    }

    @Override 
    public String toString() {
        return this.jmeno;
    }

    public void vydejZvuk() {
        IO.println("...");
    }
}
