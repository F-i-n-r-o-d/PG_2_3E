package bulka.RPG.items;

public class Weapon {
    private String name;
    private int weaponAttack;
    private int durability;
    private int maxDurability;

    public Weapon(String name, int weaponAttack, int durability, int maxDurability) {
        setName(name);
        setWeaponAttack(weaponAttack);
        setMaxDurability(maxDurability); // musí být před setDurability
        setDurability(durability);
    }

    public String getName() { return name; }
    public void setName(String name) {
        if (name == null || name.isEmpty()) throw new IllegalArgumentException("Prázdný název");
        this.name = name;
    }

    public int getWeaponAttack() { return weaponAttack; }
    public void setWeaponAttack(int weaponAttack) {
        if (weaponAttack < 0) throw new IllegalArgumentException("Útok nesmí být záporný");
        this.weaponAttack = weaponAttack;
    }

    public int getDurability() { return durability; }
    public void setDurability(int durability) {
        if (durability < 0) this.durability = 0;
        else if (durability > maxDurability) this.durability = maxDurability;
        else this.durability = durability;
    }

    public int getMaxDurability() { return maxDurability; }
    public void setMaxDurability(int maxDurability) {
        if (maxDurability <= 0) throw new IllegalArgumentException("maxDurability musí být > 0");
        this.maxDurability = maxDurability;
        if (durability > maxDurability) durability = maxDurability;
    }
}