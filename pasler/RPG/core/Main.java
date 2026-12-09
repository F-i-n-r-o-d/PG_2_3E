package pasler.RPG.core;

import pasler.RPG.characters.Ancestry;
import pasler.RPG.characters.Hero;
import pasler.RPG.characters.Rogue;
import pasler.RPG.characters.Warrior;

public class Main {
    public static void main(String[] args) {

        IO.println(Hero.getTotalHeroesCreated());
        Hero aragorn = new Warrior("Aragorn", Ancestry.HUMAN);
        Rogue mirecek = new Rogue("Mirecek", Ancestry.ELF);
        IO.println(mirecek.getHealth());
        IO.println(mirecek.getIsStealthed());
        mirecek.takeDamage(5);
        IO.println(mirecek.getHealth());
        mirecek.stealth();
        IO.println(mirecek.getIsStealthed());

        // System.out.println(hero.getAbilityPoints());
        // hero.gainExperience(1000);
        // System.out.println(hero.getAbilityPoints());
    }
}
