package bulka.RPG.characters;

import bulka.RPG.bestiary.Monster;
import bulka.RPG.configs.GameUtils;

public class Rogue extends Hero {
 private boolean isStealthed = false;

    public Rogue(String name,
            Ancestry ancestry) {
        super(name, ancestry, HeroClass.ROGUE,
                100,
                5,
                15,
                10,
                20);
    }

    public boolean getIsStealthed() {
        return this.isStealthed;
    }

    public void setIsStealthed(boolean isStealthed) {
        this.isStealthed = isStealthed;
    }

    public void stealth() {
        if (!isStealthed) {
            double prob = (double) getHealth() / getMaxHealth();
            boolean success = Math.random() <= prob;
            IO.println("Šance na stealth: " + prob + " -> " + success);
            setIsStealthed(success);
        }
    }
    @Override
    public void attack(Monster target) {
        if (target == null || !isAlive() || !target.isAlive()) return;
        int weaponAttack = (getWeapon() != null) ? getWeapon().getWeaponAttack() : 0;
        int atk = GameUtils.getStatBonus(getAgility()) + weaponAttack + GameUtils.dice6(1);
        int def = target.calculateDefenseStrength();
        IO.println("Útočník " + getName() + " (obratnost) zaútočil na " + target.getName() + " silou " + atk);
        IO.println("Obránce " + target.getName() + " se brání silou " + def);
        if (def >= atk) {
            IO.println(target.getName() + " se ubránil.");
            return;
        }
        target.takeCombatDamage(atk - def);
    }
}