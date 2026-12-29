package niscak.RPG.core;

import niscak.RPG.characters.*;

public class Main {

    public static void main(String[] args) {

        // Vytvoření hrdinů
        Hero warrior = new Warrior("Thor", Ancestry.Dwarf);
        Hero mage = new Mage("Merlin", Ancestry.Human);
        Hero rogue = new Rogue("Shadow", Ancestry.Elf);
        Hero cleric = new Cleric("Angel", Ancestry.Human);

        // Vytvoření nestvůr
        Monster goblin = new Goblin();
        Monster skeleton = new Skeleton();

        // Ověření polymorfismu – různé třídy přes společný typ Hero
        Hero[] heroes = {warrior, mage, rogue, cleric};

        // Souboj
        for (Hero hero : heroes) {
            if (hero.isAlive()) {
                hero.attack(goblin);
            }
        }

        if (goblin.getHealth() > 0) {
            goblin.attack(warrior);
        }

        // Ověření zkušeností
        warrior.gainExperience(100);

        // Výpis výsledků
        System.out.println("\n--- Výsledek testu ---");

        for (Hero hero : heroes) {
            System.out.println(hero);
        }

        System.out.println(goblin);
        System.out.println(skeleton);

        System.out.println("\nCelkem vytvořených hrdinů: " + Hero.getTotalHeroesCreated());
    }
}