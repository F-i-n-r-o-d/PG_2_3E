
package niscak.RPG.characters;

public class Armor {

    private String name;
    private int baseDefense;
    private int durability;
    private int maxDurability;

    public Armor(
            String name,
            int baseDefense,
            int durability,
            int maxDurability) {

        this.name = name;
        this.baseDefense = baseDefense;
        this.durability = durability;
        this.maxDurability = maxDurability;
    }

    // Gettery

    public String getName() {
        return name;
    }

    public int getBaseDefense() {
        return baseDefense;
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

    public void setBaseDefense(int baseDefense) {
        this.baseDefense = baseDefense;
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
        this.durability = Math.min(this.durability, maxDurability);

        if (durability > maxDurability) {
            durability = maxDurability;
        }
    }
}
