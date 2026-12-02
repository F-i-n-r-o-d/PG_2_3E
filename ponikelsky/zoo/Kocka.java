package ponikelsky.zoo;

public class Kocka extends Zvire{

     public Kocka(){
        super("universal cat name", 12);
    }

    @Override 
    public void vydejZvuk(){
        IO.println("Mňau");
    }
    
}
