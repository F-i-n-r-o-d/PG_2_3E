package bulka.RPG.characters;

import bulka.RPG.bestiary.Monster;
import bulka.RPG.configs.GameConfig;
import bulka.RPG.configs.GameUtils;
import bulka.RPG.items.Armor;
import bulka.RPG.items.Weapon;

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
    private static int totalHeroesCreated = 0;

    private Weapon weapon = null;
    private Armor armor = null;

    protected Hero(String name, Ancestry ancestry,
            HeroClass heroClass, int maxHealth, int strength, int agility, int intelligence, int charisma) {
        if (name.length() < 3) {
            System.out.print("špatné jméno");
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

    public void setHealth(int health) {
        if (health < 0) {
            this.health = 0;
        } else if (health > maxHealth) {
            this.health = maxHealth;
        } else {
            this.health = health;
        }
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


    public Weapon getWeapon() {
        return weapon;
    }

    public void setWeapon(Weapon weapon) {
        this.weapon = weapon;
    }

    public Armor getArmor() {
        return armor;
    }

    public void setArmor(Armor armor) {
        this.armor = armor;
    }

    public void gainExperience(int xp) {
        if (xp >= 0) {
            this.xp += xp;
        }

        while (this.xp >= GameUtils.getXpForNextLevel(this.level + 1)) {
            if (this.level >= GameConfig.MAX_LEVEL) {
                return;
            }
            this.level++;
            this.health = this.maxHealth;
            this.abilityPoints += 3;
        }
    }

    public void allocateStat(HeroStats heroStat, int points) {
        if (points <= 0 || this.abilityPoints < points) {
            return;
        }
        switch (heroStat) {
            case STRENGTH:
                if (this.strength + points > 21) return;
                this.strength += points;
                break;
            case AGILITY:
                if (this.agility + points > 21) return;
                this.agility += points;
                break;
            case INTELLIGENCE:
                if (this.intelligence + points > 21) return;
                this.intelligence += points;
                break;
            case CHARISMA:
                if (this.charisma + points > 21) return;
                this.charisma += points;
                break;
            default:
                return;
        }
        this.abilityPoints -= points;
    }

    // upraveno (volá setHealth místo duplicitního ifu)
    public void takeDamage(int damage) {
        if (damage <= 0) {
            return;
        }
        setHealth(this.health - damage);
    }

    public boolean isAlive() {
        return this.health > 0;
    }

    // nové bojové metody (body 6, 7, 8, 9 a 11)
    public int calculateAttackStrength() {
        int weaponAttack = (this.weapon != null) ? this.weapon.getWeaponAttack() : 0;
        return GameUtils.getStatBonus(this.strength) + weaponAttack + GameUtils.dice6(1);
    }

    public int calculateDefenseStrength() {
        return GameUtils.getStatBonus(this.agility) + GameUtils.dice6(1);
    }

    public void takeCombatDamage(int damage) {
        if (damage <= 0) {
            return;
        }
        int armorDef = (this.armor != null) ? this.armor.getBaseDefense() : 0;
        int finalDamage = Math.max(0, damage - armorDef);
        takeDamage(finalDamage);
        IO.println("Cíl " + this.name + " byl zasažen, zbroj vykryla " + armorDef
                + ", udělené zranění: " + finalDamage + " (HP: " + this.health + "/" + this.maxHealth + ")");
    }

    public void attack(Monster target) {
        if (target == null || !this.isAlive() || !target.isAlive()) {
            return;
        }
        int atk = calculateAttackStrength();
        int def = target.calculateDefenseStrength();
        IO.println("Útočník " + this.name + " zaútočil na " + target.getName() + " silou " + atk);
        IO.println("Obránce " + target.getName() + " se brání silou " + def);
        if (def >= atk) {
            IO.println(target.getName() + " se ubránil.");
            return;
        }
        target.takeCombatDamage(atk - def);
    }

    public static int getTotalHeroesCreated() {
        return totalHeroesCreated;
    }

}