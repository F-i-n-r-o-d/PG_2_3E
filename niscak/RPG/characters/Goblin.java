
package niscak.RPG.characters;

import niscak.RPG.configs.GameUtils;

public class Goblin extends Monster {

    public Goblin() {

        super(
                "Goblin",
                GameUtils.getRandomInt(40, 50),
                GameUtils.getRandomInt(5, 8),
                GameUtils.getRandomInt(4, 6),
                30
        );
    }
}
