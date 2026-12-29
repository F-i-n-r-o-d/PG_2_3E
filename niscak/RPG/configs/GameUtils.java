
package niscak.RPG.configs;

public class GameUtils {

    public static int getXpForNextLevel(int targetLevel) {
        return (int) Math.pow(targetLevel, 2) * 50
                + (int) Math.pow(2, targetLevel);
    }

    // Náhodné celé číslo včetně min a max
    public static int getRandomInt(int min, int max) {

        if (min > max) {
            throw new IllegalArgumentException(
                    "Minimum cannot be greater than maximum."
            );
        }

        return min + (int) (Math.random() * (max - min + 1));
    }

    // Bonus podle velikosti vlastnosti
    public static int getStatBonus(int stat) {

        return switch (stat) {
            case 19, 20, 21 -> 3;
            case 16, 17, 18 -> 2;
            case 13, 14, 15 -> 1;
            case 8, 9, 10, 11, 12 -> 0;
            case 5, 6, 7 -> -1;
            case 2, 3, 4 -> -2;

            default -> throw new IllegalArgumentException(
                    "Stat must be between 2 and 21."
            );
        };
    }

    // Hod šestistěnnou kostkou
    public static int dice6(int rolls) {

        if (rolls <= 0) {
            throw new IllegalArgumentException(
                    "Number of rolls must be greater than 0."
            );
        }

        int result = 0;

        for (int i = 0; i < rolls; i++) {
            result += getRandomInt(1, 6);
        }

        return result;
    }

    // Hod dvanáctistěnnou kostkou
    public static int dice12(int rolls) {

        if (rolls <= 0) {
            throw new IllegalArgumentException(
                    "Number of rolls must be greater than 0."
            );
        }

        int result = 0;

        for (int i = 0; i < rolls; i++) {
            result += getRandomInt(1, 12);
        }

        return result;
    }

    private GameUtils() {
        // Utility class
    }
}
