package pasler.RPG.characters;

public class Mage extends Hero {
    private int mana;
    private int maxMana = 100;

    public Mage(String name,
            Ancestry ancestry) {
        super(name, ancestry, HeroClass.MAGE,
                80,
                5,
                10,
                20,
                15);
        this.mana = maxMana;
    }

    public int getMana() {
        return this.mana;
    }

    public void setMana(int mana) {
        if (mana > 100 || mana < 0) {
            return;
        }
        this.mana = mana;
    }

    public int getMaxMana() {
        return this.maxMana;
    }

    public void setMaxMana(int maxMana) {
        this.maxMana = maxMana;
    }
}
