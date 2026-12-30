package bulka.RPG.core;

import bulka.RPG.bestiary.*;
import bulka.RPG.characters.*;
import bulka.RPG.items.*;

public class Main {
    public static void main(String[] args) {
        
        Hero h1 = new Warrior("Aragorn", Ancestry.HUMAN);
        Hero h2 = new Rogue("Mirecek", Ancestry.ELF);
        h1.setWeapon(new Weapon("Meč", 8, 100, 100));
        h2.setWeapon(new Weapon("Dýka", 6, 60, 60));

        Monster m1 = new Goblin("Skřet");
        Monster m2 = new Skeleton("Kostlivec");

        IO.println("=== Test polymorfismu ===");
        h1.attack(m1);
        h2.attack(m1);
        m2.attack(h1);

        int heroWins = 0;
        int monsterWins = 0;
        int draws = 0;
        int battles = 10;

        for (int i = 1; i <= battles; i++) {
            Hero warrior = new Warrior("Aragorn", Ancestry.HUMAN);
            warrior.setWeapon(new Weapon("Meč", 8, 100, 100));
            warrior.setArmor(new Armor("Kroužková", 3, 80, 80));

            Hero rogue = new Rogue("Mirecek", Ancestry.ELF);
            rogue.setWeapon(new Weapon("Dýka", 6, 60, 60));
            rogue.setArmor(new Armor("Kožená", 2, 50, 50));

            Hero[] heroes = { warrior, rogue };
            Monster[] monsters = { new Goblin("Goblin"), new Skeleton("Kostlivec") };

            IO.println("\n--- Souboj " + i + " ---");
            int rounds = 0;
            while (hasAliveHero(heroes) && hasAliveMonster(monsters) && rounds < 100) {
                rounds++;
                for (Hero h : heroes) {
                    for (Monster m : monsters) {
                        if (h.isAlive() && m.isAlive()) {
                            h.attack(m);
                            break;
                        }
                    }
                }
                for (Monster m : monsters) {
                    for (Hero h : heroes) {
                        if (m.isAlive() && h.isAlive()) {
                            m.attack(h);
                            break;
                        }
                    }
                }
            }

            if (hasAliveHero(heroes) && !hasAliveMonster(monsters)) {
                heroWins++;
                IO.println("Vyhráli hrdinové (" + rounds + " kol).");
            } else if (!hasAliveHero(heroes) && hasAliveMonster(monsters)) {
                monsterWins++;
                IO.println("Vyhrála monstra (" + rounds + " kol).");
            } else {
                draws++;
                IO.println("Remíza / limit kol.");
            }
        }

        IO.println("\n=== Skóre po " + battles + " soubojích ===");
        IO.println("Hrdinové: " + heroWins + " | Monstra: " + monsterWins + " | Remízy: " + draws);
    }

    private static boolean hasAliveHero(Hero[] heroes) {
        for (Hero h : heroes) {
            if (h.isAlive()) return true;
        }
        return false;
    }

    private static boolean hasAliveMonster(Monster[] monsters) {
        for (Monster m : monsters) {
            if (m.isAlive()) return true;
        }
        return false;
    }
}