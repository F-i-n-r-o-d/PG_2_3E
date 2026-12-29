
package niscak.RPG.characters;

import niscak.RPG.configs.GameUtils;

public class Rogue extends Hero {

    private boolean isStealthed = false;

    public Rogue(
            String name,
            Ancestry ancestry) {

        super(
                name,
                ancestry,
                HeroClass.Rogue,
                80,
                5,
                15,
                20,
                20
        );
    }

    public boolean getIsStealthed() {
        return isStealthed;
    }

    public void setIsStealthed(boolean isStealthed) {
        this.isStealthed = isStealthed;
    }

    // Pokus o zamaskování

    public void stealth() {

        if (!isStealthed && isAlive()) {

            double stealthProbability =
                    (double) getHealth() / getMaxHealth();

            boolean success =
                    Math.random() <= stealthProbability;

            setIsStealthed(success);

            System.out.println(
                    getName()
                            + " se pokusil zamaskovat. Úspěch: "
                            + success
            );
        }
    }

    // Překrytí útoku

    @Override
    public void attack(Monster target) {

        if (!isAlive() || target.getHealth() <= 0) {
            return;
        }

        int agilityBonus =
                GameUtils.getStatBonus(getAgility());

        int weaponAttack = getWeapon() != null
                ? getWeapon().getWeaponAttack()
                : 0;

        int attackStrength = agilityBonus
                + weaponAttack
                + GameUtils.dice6(1);

        System.out.println(
                getName()
                        + " (Rogue) používá obratnost!"
        );

        attackTarget(target, attackStrength);
    }
}
