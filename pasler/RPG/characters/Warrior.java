package pasler.RPG.characters;

public class Warrior extends Hero {

    private int rage = 0;

    public Warrior(String name,
            Ancestry ancestry) {
        super(name, ancestry, HeroClass.WARRIOR,
                200,
                20,
                15,
                5,
                10);
    }

    public int getRage() {
        return this.rage;
    }

    public void setRage(int rage) {
        if (rage >= 0 && rage <= 100) {
            this.rage = rage;
        }
    }

    public void changeRage(int rageDiff) {
        setRage(this.rage + rageDiff);
    }

    @Override
    public void takeDamage(int damage) {
        super.takeDamage(damage);
        this.changeRage(damage);
    }
}
