package ponikelsky.RPG.characters;

public class Rogue extends Hero {
 boolean isStealthed = false;

    public Rogue(String name, Ancestry ancestry ){
        super(name, ancestry, HeroClass.ROGUE, 
            100, 
            5, 
            15,
            10, 
            20); 
    }

    public boolean getIsStealthed(){
        return isStealthed;
    }

    public void setIsStealthed(boolean isStealthed){
        this.isStealthed = isStealthed;
    }   

    public void stealth(){
        if(!isStealthed){
         double stealthProbability = (double)this.getHealth() / (double)this.getMaxHealth();
         IO.println("Stealth probability: " + stealthProbability);
            setIsStealthed(Math.random() <= stealthProbability);
            IO.println("Rogue se zamaskoval");
        }
        
    }
}
