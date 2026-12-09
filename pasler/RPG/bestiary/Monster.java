package pasler.RPG.bestiary;

public class Monster {

    private String name;
    private int health;
    private int attackStrength;
    private int defenseStrength;
    private int rewardXp;

    public Monster(String name, int health, int attackStrength, int defenseStrength, int rewardXp) {
        this.name = name;
        this.health = health;
        this.attackStrength = attackStrength;
        this.defenseStrength = defenseStrength;
        this.rewardXp = rewardXp;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public int getAttackStrength() {
        return attackStrength;
    }

    public void setAttackStrength(int attackStrength) {
        this.attackStrength = attackStrength;
    }

    public int getDefenseStrength() {
        return defenseStrength;
    }

    public void setDefenseStrength(int defenseStrength) {
        this.defenseStrength = defenseStrength;
    }

    public int getRewardXp() {
        return rewardXp;
    }

    public void setRewardXp(int rewardXp) {
        this.rewardXp = rewardXp;
    }

}
