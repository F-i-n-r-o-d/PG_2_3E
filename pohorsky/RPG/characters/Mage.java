package pohorsky.RPG.characters;

public class Mage extends Hero{
    private int mana=0;
    private int maxMana = 100;



    public Mage(String name, Ancestry ancestry) {


        super(name, ancestry, HeroClass.MAGE, 80, 5, 10, 20, 15);
        this.mana=maxMana;
    }

    public int getMana() {
        return this.mana;
    }

    public void setMana(int mana) {
        this.mana = mana;
    }

    public int getmaxMana(int maxMana) {
        return  maxMana;
    }

    public void setmaxMana(int maxMana) {
        this.maxMana = maxMana;
    }






}
