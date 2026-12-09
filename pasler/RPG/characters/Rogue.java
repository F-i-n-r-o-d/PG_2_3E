package pasler.RPG.characters;

public class Rogue extends Hero {
    private boolean isStealthed = false;

    public Rogue(String name,
            Ancestry ancestry) {
        super(name, ancestry, HeroClass.ROGUE,
                100,
                5,
                15,
                10,
                20);
    }

    public boolean getIsStealthed() {
        return this.isStealthed;
    }

    public void setIsStealthed(boolean isStealthed) {
        this.isStealthed = isStealthed;
    }

    public void stealth() {
        if (!isStealthed) {
            double stealthProbability = (double) this.getHealth() / (double) this.getMaxHealth();
            IO.println(stealthProbability);
            IO.println(Math.random() <= stealthProbability);
            setIsStealthed(Math.random() <= stealthProbability);
        }
    }
}
