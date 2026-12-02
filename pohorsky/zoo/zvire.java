package pohorsky.zoo;

public abstract class zvire {
    private String jmeno;
    private int vek;
    protected int hmotnost;

    public zvire(String jmeno, int vek) {
        this.jmeno = jmeno;
        this.vek=vek;
    }

    public void spi() {
        IO.println("Chrrrr");
    }


    @Override 
    public String toString() {
        return this.jmeno;
    }





public abstract void vydejZvuk() {

}


}


