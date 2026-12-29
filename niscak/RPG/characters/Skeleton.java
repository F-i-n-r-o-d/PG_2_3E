
package niscak.RPG.characters;

import niscak.RPG.configs.GameUtils;

public class Skeleton extends Monster {

    public Skeleton() {

        super(
                "Skeleton",
                GameUtils.getRandomInt(30, 40),
                GameUtils.getRandomInt(6, 9),
                GameUtils.getRandomInt(2, 4),
                25
        );
    }
}
