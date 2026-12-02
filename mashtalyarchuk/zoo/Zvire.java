package mashtalyarchuk.zoo;

public abstract class Zvire {
    private String jmeno;
    protected int vek;
    protected int hmotnost;

    public Zvire(String jmeno, int vek) {
        this.jmeno = jmeno;
        this.vek = vek;
    }

    public void spi() {
        IO.println("ZZZzzz");
    }
    @Override 
    public String toString() {
        return this.jmeno;
    }

    public abstract void vydejZvuk();
}