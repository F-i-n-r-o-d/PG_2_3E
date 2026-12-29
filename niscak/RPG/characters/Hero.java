
package niscak.RPG.characters;

import niscak.RPG.configs.GameConfig;
import niscak.RPG.configs.GameUtils;

public class Hero {

    private String name;
    private Ancestry ancestry;
    private HeroClass heroClass;

    private int health;
    private int maxHealth;

    private int strength;
    private int agility;
    private int intelligence;
    private int charisma;

    private int level = 1;
    private int xp = 0;
    private int abilityPoints = 0;

    private int gainExperience;

    private static int totalHeroesCreated = 0;

    private Weapon weapon;
    private Armor armor;

    protected Hero(
            String name,
            Ancestry ancestry,
            HeroClass heroClass,
            int maxHealth,
            int strength,
            int agility,
            int intelligence,
            int charisma) {

        if (name == null || name.isEmpty() || name.length() < 3) {
            throw new IllegalArgumentException(
                    "Name must be at least 3 characters long."
            );
        }

        this.name = name;
        this.ancestry = ancestry;
        this.heroClass = heroClass;

        this.health = maxHealth;
        this.maxHealth = maxHealth;

        this.strength = strength;
        this.agility = agility;
        this.intelligence = intelligence;
        this.charisma = charisma;

        totalHeroesCreated++;
    }

    // Gettery

    public String getName() {
        return name;
    }

    public Ancestry getAncestry() {
        return ancestry;
    }

    public HeroClass getHeroClass() {
        return heroClass;
    }

    public int getHealth() {
        return health;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public int getStrength() {
        return strength;
    }

    public int getAgility() {
        return agility;
    }

    public int getIntelligence() {
        return intelligence;
    }

    public int getCharisma() {
        return charisma;
    }

    public int getLevel() {
        return level;
    }

    public int getXp() {
        return xp;
    }

    public int getAbilityPoints() {
        return abilityPoints;
    }

    public int getGainExperience() {
        return gainExperience;
    }

    public static int getTotalHeroesCreated() {
        return totalHeroesCreated;
    }

    public Weapon getWeapon() {
        return weapon;
    }

    public Armor getArmor() {
        return armor;
    }

    // Settery

    public void setWeapon(Weapon weapon) {
        this.weapon = weapon;
    }

    public void setArmor(Armor armor) {
        this.armor = armor;
    }

    public void setHealth(int health) {

        if (health < 0) {
            this.health = 0;
        } else if (health > maxHealth) {
            this.health = maxHealth;
        } else {
            this.health = health;
        }
    }

    // Získávání zkušeností

    public void gainExperience(int xp) {

        if (xp < 0) {
            throw new IllegalArgumentException(
                    "XP cannot be negative."
            );
        }

        this.xp += xp;

        while (this.level < GameConfig.MAX_LEVEL
                && this.xp >= GameUtils.getXpForNextLevel(
                        this.level + 1)) {

            this.level++;

            this.health = this.maxHealth;

            this.abilityPoints += 3;

            System.out.println(
                    name + " dosáhl levelu " + level + "!"
            );
        }
    }

    // Přidělování bodů vlastností

    public void allocateStat(HeroStats statName, int points) {

        if (points <= 0 || points > abilityPoints) {
            throw new IllegalArgumentException(
                    "Invalid number of ability points."
            );
        }

        switch (statName) {

            case Strength -> this.strength += points;

            case Agility -> this.agility += points;

            case Intelligence -> this.intelligence += points;

            default -> throw new IllegalArgumentException(
                    "Invalid stat name."
            );
        }

        this.abilityPoints -= points;
    }

    // Přijímání zranění

    public void takeDamage(int damage) {

        if (damage <= 0) {
            return;
        }

        this.health = Math.max(0, this.health - damage);
    }

    // Kontrola života

    public boolean isAlive() {
        return this.health > 0;
    }

    // Výpočet síly útoku

    public int calculateAttackStrength() {

        int strengthBonus =
                GameUtils.getStatBonus(strength);

        int weaponAttack = weapon != null
                ? weapon.getWeaponAttack()
                : 0;

        int attack = strengthBonus
                + weaponAttack
                + GameUtils.dice6(1);

        System.out.println(
                name + " útočí silou " + attack
        );

        return attack;
    }

    // Výpočet síly obrany

    public int calculateDefenseStrength() {

        int agilityBonus =
                GameUtils.getStatBonus(agility);

        int defense = agilityBonus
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

            takeDamage(damage);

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

    // Základní útok hrdiny

    public void attack(Monster target) {

        if (!isAlive() || target.getHealth() <= 0) {
            return;
        }

        int attackStrength =
                calculateAttackStrength();

        attackTarget(target, attackStrength);
    }

    // Společná bojová logika pro hrdiny

    protected void attackTarget(
            Monster target,
            int attackStrength) {

        System.out.println(
                name + " zaútočil na "
                        + target.getName()
                        + " silou "
                        + attackStrength
        );

        int defenseStrength =
                target.calculateDefenseStrength();

        int damage = attackStrength - defenseStrength;

        if (damage <= 0) {

            System.out.println(
                    target.getName() + " se ubránil!"
            );

            return;
        }

        System.out.println(
                target.getName()
                        + " byl zasažen za "
                        + damage
        );

        target.takeCombatDamage(damage);
    }

    @Override
    public String toString() {

        return "Hero{" +
                "name='" + name + '\'' +
                ", ancestry=" + ancestry +
                ", heroClass=" + heroClass +
                ", health=" + health +
                "/" + maxHealth +
                ", strength=" + strength +
                ", agility=" + agility +
                ", intelligence=" + intelligence +
                ", charisma=" + charisma +
                ", level=" + level +
                ", xp=" + xp +
                '}';
    }
}
