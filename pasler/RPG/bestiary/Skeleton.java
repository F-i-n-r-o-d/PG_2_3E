package pasler.RPG.bestiary;

import pasler.RPG.configs.GameUtils;

public class Skeleton extends Monster {

    public Skeleton(String name) {
        super(name, GameUtils.getRandomInt(30, 50), GameUtils.getRandomInt(7, 9), GameUtils.getRandomInt(3, 5), 25);
    }

}
