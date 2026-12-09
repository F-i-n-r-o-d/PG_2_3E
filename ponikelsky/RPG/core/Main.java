package ponikelsky.RPG.core;

import ponikelsky.RPG.characters.Ancestry;
import ponikelsky.RPG.characters.Hero;
import ponikelsky.RPG.characters.Warrior;
import ponikelsky.RPG.characters.Mage;
import ponikelsky.RPG.characters.Rogue;
import ponikelsky.RPG.characters.HeroClass;
import ponikelsky.RPG.configs.GameConfig;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to the RPG Game!");
        System.out.println("Heroes Created: " + Hero.getTotalHeroesCreated());
        System.out.println("");
       Hero hero1 = new Warrior("Aragorn", Ancestry.HUMAN);
       Warrior mirecek = new Warrior("mirecek", Ancestry.DWARF);
       
       IO.println(mirecek.getHealth());
       IO.println(mirecek.getRage());
       mirecek.takeDamage(15);
       IO.println(mirecek.getHealth());
       IO.println(mirecek.getRage());
       
       Rogue thief = new Rogue("thief", Ancestry.HUMAN);

       IO.println("-----------------");
       IO.println(thief.getHealth());
       IO.println(thief.getIsStealthed());
       thief.takeDamage(95);
       IO.println(thief.getHealth());
       thief.stealth();
       IO.println(thief.getIsStealthed());
    
    
    System.out.println("Name: " + hero1.getName());
    System.out.println("Ancestry: " + hero1.getAncestry());
    System.out.println("Class: " + hero1.getHeroClass());
    System.out.println("Health: " + hero1.getHealth()+ "/" + hero1.getMaxHealth());
    System.out.println("Strength: " + hero1.getStrength());
    System.out.println("Agility: " + hero1.getAgility());
    System.out.println("Intelligence: " + hero1.getIntelligence());
    System.out.println("Charisma: " + hero1.getCharisma());
    System.out.println("Level: " + hero1.getLevel());
    System.out.println("Xp: " + hero1.getXp());
    System.out.println("Heroes Created: " + Hero.getTotalHeroesCreated());

    System.out.println("Ability points: " + hero1.getAbilityPoints());
    hero1.gainExperience(1000);
    System.out.println("Ability points: " + hero1.getAbilityPoints());
    }
}
