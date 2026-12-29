
package niscak.RPG.characters;

import niscak.RPG.configs.GameUtils;

public class Monster {

    private String name;
    private int health;
    private int attackStrength;
    private int defenseStrength;
    private int rewardXp;

    private Armor armor;

    public Monster(
            String name,
            int health,
            int attackStrength,
            int defenseStrength,
            int rewardXp) {

        this.name = name;
        this.health = Math.max(0, health);
        this.attackStrength = attackStrength;
        this.defenseStrength = defenseStrength;
        this.rewardXp = rewardXp;
    }

    // Gettery

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public int getAttackStrength() {
        return attackStrength;
    }

    public int getDefenseStrength() {
        return defenseStrength;
    }

    public int getRewardXp() {
        return rewardXp;
    }

    public Armor getArmor() {
        return armor;
    }

    // Settery

    public void setName(String name) {
        this.name = name;
    }

    public void setHealth(int health) {
        this.health = Math.max(0, health);
    }

    public void setAttackStrength(int attackStrength) {
        this.attackStrength = attackStrength;
    }

    public void setDefenseStrength(int defenseStrength) {
        this.defenseStrength = defenseStrength;
    }

    public void setRewardXp(int rewardXp) {
        this.rewardXp = rewardXp;
    }

    public void setArmor(Armor armor) {
        this.armor = armor;
    }

    // Výpočet síly útoku

    public int calculateAttackStrength() {

        int attack = attackStrength
                + GameUtils.dice6(1);

        System.out.println(
                name + " útočí silou " + attack
        );

        return attack;
    }

    // Výpočet síly obrany

    public int calculateDefenseStrength() {

        int defense = defenseStrength
                + GameUtils.dice6(1);

        System.out.println(
                name + " se brání silou " + defense
        );

        return defense;
    }

    // Přijímání bojového zranění

    public void takeCombatDamage(int attackStrength) {

        int armorDefense = armor != null
                ? armor.getBaseDefense()
                : 0;

        int damage = Math.max(
                0,
                attackStrength - armorDefense
        );

        System.out.println(
                name + " má zbroj s obranou "
                        + armorDefense
        );

        if (damage > 0) {

            setHealth(health - damage);

            System.out.println(
                    name + " utrpěl zranění "
                            + damage
                            + ". Zbývající HP: "
                            + health
            );

        } else {

            System.out.println(
                    name + " neutrpěl žádné zranění."
            );
        }
    }

    // Útok monstra na hrdinu

    public void attack(Hero target) {

        if (health <= 0 || !target.isAlive()) {
            return;
        }

        int attack = calculateAttackStrength();

        System.out.println(
                name + " zaútočil na "
                        + target.getName()
                        + " silou " + attack
        );

        int defense =
                target.calculateDefenseStrength();

        int damage = attack - defense;

        if (damage <= 0) {

            System.out.println(
                    target.getName() + " se ubránil!"
            );

            return;
        }

        System.out.println(
                target.getName()
                        + " byl zasažen za " + damage
        );

        target.takeCombatDamage(damage);
    }
}
