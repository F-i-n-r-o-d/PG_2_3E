
package niscak.RPG.characters;

public class Warrior extends Hero {

    private int rage = 0;

    public Warrior(
            String name,
            Ancestry ancestry) {

        super(
                name,
                ancestry,
                HeroClass.Warrior,
                200,
                20,
                15,
                5,
                10
        );
    }

    public int getRage() {
        return rage;
    }

    public void setRage(int rage) {
        this.rage = Math.max(0, Math.min(100, rage));
    }

    public void changeRage(int rageDiff) {
        setRage(this.rage + rageDiff);
    }

    @Override
    public void takeDamage(int damage) {

        if (damage <= 0) {
            return;
        }

        super.takeDamage(damage);

        changeRage(damage);

        System.out.println(
                getName() + " získal rage: " + rage
        );
    }
}
