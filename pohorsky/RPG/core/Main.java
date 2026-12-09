package pohorsky.RPG.core;

import pohorsky.RPG.characters.Ancestry;
import pohorsky.RPG.characters.Hero;
import pohorsky.RPG.characters.HeroClass;
import pohorsky.RPG.characters.Warrior;

public class Main {
    public static void main(String[] args) {
        Hero h1 = new Hero("Aragorn", Ancestry.HUMAN, HeroClass.MAGE);
        Warrior Mates = new Warrior("Mates", Ancestry.HUMAN );
        IO.println(Mates.gethealth());
        IO.println(Mates.getRage());
        Mates.takeDamage(-10);
        IO.println(Mates.gethealth());
        IO.println(Mates.getRage());


        System.out.println("Welcome to the RPG game");
        System.out.println(h1.getagility());
        System.out.println(h1.getcharisma());
        System.out.println(h1.gethealth());
        System.out.println(h1.getintelligence());
        System.out.println(h1.getlevel());
        System.out.println(h1.getmaxHealth());
        System.out.println(h1.getname());
        System.out.println(h1.getstrength());
        System.out.println(h1.getxp());
        System.out.println(h1.getClass());
        System.out.println(h1.getheroClass());
        System.out.println(h1.getAncestry());
        System.out.println(h1.getClass());
    }
}
