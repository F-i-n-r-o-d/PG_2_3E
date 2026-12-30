package bulka.RPG.bestiary;

import bulka.RPG.characters.Hero;
import bulka.RPG.configs.GameUtils;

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
        this.health = Math.max(0, health);
    }

    public boolean isAlive() {
        return health > 0;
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

    public int calculateAttackStrength() {
    return attackStrength + GameUtils.dice6(1);
}

public int calculateDefenseStrength() {
    return defenseStrength + GameUtils.dice6(1);
}

public void takeCombatDamage(int damage) {
    if (damage <= 0) return;
    setHealth(health - damage);
    IO.println("Cíl " + name + " byl zasažen, udělené zranění: " + damage + " (HP: " + health + ")");
}

public void attack(Hero target) {
    if (target == null || !isAlive() || !target.isAlive()) return;
    int atk = calculateAttackStrength();
    int def = target.calculateDefenseStrength();
    IO.println("Útočník " + name + " zaútočil na " + target.getName() + " silou " + atk);
    IO.println("Obránce " + target.getName() + " se brání silou " + def);
    if (def >= atk) {
        IO.println(target.getName() + " se ubránil.");
        return;
    }
    target.takeCombatDamage(atk - def);
}

}
