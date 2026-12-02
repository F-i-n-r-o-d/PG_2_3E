package ponikelsky.zoo;

public class Pes extends Zvire{

    public Pes(){
        super("universal dog name", 16);
    }

    @Override 
    public void spi(){
        super.spi();
        System.out.println("vrrrrrr");
    }

    public void vrtOcasem(){
        IO.println("vrteni");
    }
    
    @Override 
    public void vydejZvuk(){
        IO.println("Haf");
    }
}
