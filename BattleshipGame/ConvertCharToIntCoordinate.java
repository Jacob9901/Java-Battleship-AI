package BattleshipGame;

public class ConvertCharToIntCoordinate { // Class to convert letters into a number
    public static int convert(char toBeConverted){
        return switch (toBeConverted) {
            case 'A', 'a' -> 0;
            case 'B', 'b' -> 1;
            case 'C', 'c' -> 2;
            case 'D', 'd' -> 3;
            case 'E', 'e' -> 4;
            case 'F', 'f' -> 5;
            case 'G', 'g' -> 6;
            case 'H', 'h' -> 7;
            case 'I', 'i' -> 8;
            case 'J', 'j' -> 9;
            case 'K', 'k' -> 10;
            case 'L', 'l' -> 11;
            case 'M', 'm' -> 12;
            case 'N', 'n' -> 13;
            case 'O', 'o' -> 14;
            case 'P', 'p' -> 15;
            case 'Q', 'q' -> 16;
            case 'R', 'r' -> 17;
            case 'S', 's' -> 18;
            case 'T', 't' -> 19;
            case 'U', 'u' -> 20;
            case 'V', 'v' -> 21;
            case 'W', 'w' -> 22;
            case 'X', 'x' -> 23;
            case 'Y', 'y' -> 24;
            case 'Z', 'z' -> 25;
            default -> 1000;
        };
    }
}
