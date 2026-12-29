
package niscak.RPG.characters;

public class Cleric extends Hero {

    private int faith;
    private int maxFaith;

    public Cleric(
            String name,
            Ancestry ancestry) {

        super(
                name,
                ancestry,
                HeroClass.Cleric,
                50,
                10,
                20,
                15,
                10
        );

        this.maxFaith = 100;
        this.faith = maxFaith;
    }

    // Gettery

    public int getFaith() {
        return faith;
    }

    public int getMaxFaith() {
        return maxFaith;
    }

    // Settery

    public void setFaith(int faith) {

        if (faith < 0) {
            this.faith = 0;

        } else if (faith > maxFaith) {
            this.faith = maxFaith;

        } else {
            this.faith = faith;
        }
    }

    public void setMaxFaith(int maxFaith) {

        if (maxFaith < 0) {
            throw new IllegalArgumentException(
                    "Max faith cannot be negative."
            );
        }

        this.maxFaith = maxFaith;

        if (this.faith > maxFaith) {
            this.faith = maxFaith;
        }
    }
}
