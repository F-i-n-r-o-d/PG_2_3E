package pasler.RPG.bestiary;

import pasler.RPG.configs.GameUtils;

public class Goblin extends Monster {

    public Goblin(String name) {
        super(name, GameUtils.getRandomInt(40, 50), GameUtils.getRandomInt(5, 8), GameUtils.getRandomInt(4, 6), 30);
    }

}
