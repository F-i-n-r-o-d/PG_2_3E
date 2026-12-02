package pohorsky.zoo;

public class Pes extends zvire {
    
    public Pes () {
        super("univerzální jméno pro psa", 16);
    }

    @Override 
    public  void spi() {
        IO.println("Brrrrrrr");
    }
    public void vrtOcasem() {
        IO.println("Vrtí ocasem");
    }


}
