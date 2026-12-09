package pasler.RPG.configs;

public class GameUtils {
    public static int getXpForNextLevel(int targetLevel) {
        return Math.powExact(targetLevel, 2) * 50 + Math.powExact(2, targetLevel);
    }

    public static int getRandomInt(int min, int max) {
        return (int) (Math.random() * (max - min + 1) + min);
    }
}
