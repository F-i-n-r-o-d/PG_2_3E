package pohorsky.RPG.characters;

public class Rogue extends Hero {

    private boolean isStealthed = false;


    
    public Rogue(String name, Ancestry ancestry) {
        super(name, ancestry, HeroClass.ROGUE, 100, 5, 15, 5, 20);
    }

    public boolean getisStealthed() {
        return isStealthed;
    }
    
    protected void setisStealthed(boolean isStealthed) {
        this.isStealthed = isStealthed;
    }

    public void stealth() {
        if (!isStealthed) {
            double stealthProbability = (double)this.gethealth() / (double)this.getmaxHealth();
            IO.println(stealthProbability);
            setisStealthed(Math.random() <= stealthProbability);
        }
    }






}
