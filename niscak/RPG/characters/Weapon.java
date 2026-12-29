
package niscak.RPG.characters;

public class Weapon {

    private String name;
    private int weaponAttack;
    private int durability;
    private int maxDurability;

    public Weapon(
            String name,
            int weaponAttack,
            int durability,
            int maxDurability) {

        this.name = name;
        this.weaponAttack = weaponAttack;
        this.durability = durability;
        this.maxDurability = maxDurability;
    }

    // Gettery

    public String getName() {
        return name;
    }

    public int getWeaponAttack() {
        return weaponAttack;
    }

    public int getDurability() {
        return durability;
    }

    public int getMaxDurability() {
        return maxDurability;
    }

    // Settery

    public void setName(String name) {
        this.name = name;
    }

    public void setWeaponAttack(int weaponAttack) {
        this.weaponAttack = weaponAttack;
    }

    public void setDurability(int durability) {
        this.durability = Math.max(
                0,
                Math.min(maxDurability, durability)
        );
    }

    public void setMaxDurability(int maxDurability) {
        if (maxDurability < 0) {
            throw new IllegalArgumentException(
                    "Max durability cannot be negative."
            );
        }

        this.maxDurability = maxDurability;

        if (durability > maxDurability) {
            durability = maxDurability;
        }
    }
}
