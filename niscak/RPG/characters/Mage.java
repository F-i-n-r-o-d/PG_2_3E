
package niscak.RPG.characters;

public class Mage extends Hero {

    private int mana = 0;
    private int maxMana = 100;

    public Mage(
            String name,
            Ancestry ancestry) {

        super(
                name,
                ancestry,
                HeroClass.Mage,
                80,
                5,
                10,
                20,
                15
        );

        this.mana = maxMana;
    }

    public int getMana() {
        return mana;
    }

    public int getMaxMana() {
        return maxMana;
    }

    public void setMana(int mana) {

        if (mana < 0) {
            this.mana = 0;
        } else if (mana > maxMana) {
            this.mana = maxMana;
        } else {
            this.mana = mana;
        }
    }

    public void setMaxMana(int maxMana) {

        if (maxMana < 0) {
            throw new IllegalArgumentException(
                    "Max mana cannot be negative."
            );
        }

        this.maxMana = maxMana;

        if (mana > maxMana) {
            mana = maxMana;
        }

        this.mana = mana;
    }
}
