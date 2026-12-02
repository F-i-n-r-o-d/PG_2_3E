package niscak.Zkousky_ukoly.zoo;

public abstract class Zvire {
    private int vek;
    protected int hmotnost;
    private String jmeno;

    public Zvire(String jmeno, int vek) {
        this.jmeno = jmeno;
        this.vek = vek;
    }

    public void spi() {
        IO.println("Chrrrr");
    }


    @Override 
    public String toString() {
        return this.jmeno;
    }

    public abstract void vydejZvuk();
}
