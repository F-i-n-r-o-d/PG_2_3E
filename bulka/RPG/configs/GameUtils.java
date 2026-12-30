package bulka.RPG.configs;

public class GameUtils {
    public static int getXpForNextLevel(int targetLevel) {
        return Math.powExact(targetLevel, 2) * 50 + Math.powExact(2, targetLevel);
    }

    public static int getRandomInt(int min, int max) {
        if (min >= max) {
            throw new IllegalArgumentException("min musí být menší než max");
        }
        return min + (int) (Math.random() * (max - min + 1));
    }

    public static int getStatBonus(int stat) {
        return switch (stat) {
            case 19, 20, 21 -> 3;
            case 16, 17, 18 -> 2;
            case 13, 14, 15 -> 1;
            case 8, 9, 10, 11, 12 -> 0;
            case 5, 6, 7 -> -1;
            case 2, 3, 4 -> -2;
            default -> throw new IllegalArgumentException("Neplatna hodnota vlastnosti: " + stat);
        };
    }
    private static int rollDice(int rolls, int sides) {
        if (rolls <= 0) throw new IllegalArgumentException("Počet hodů musí být alespoň 1");
        int sum = 0;
        for (int i = 0; i < rolls; i++) {
            sum += getRandomInt(1, sides);
        }
        return sum;
    }

    public static int dice6(int rolls) {
        return rollDice(rolls, 6);
    }

    public static int dice12(int rolls) {
        return rollDice(rolls, 12);
    }
}