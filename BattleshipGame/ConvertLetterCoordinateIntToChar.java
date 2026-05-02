package BattleshipGame;

public class ConvertLetterCoordinateIntToChar { // Class to convert numbers into a letter
    public static char convert(int toBeConverted){
        char returnChar;
        switch(toBeConverted){
            case 0: returnChar = 'A';
                break;
            case 1: returnChar = 'B';
                break;
            case 2: returnChar = 'C';
                break;
            case 3: returnChar = 'D';
                break;
            case 4: returnChar = 'E';
                break;
            case 5: returnChar = 'F';
                break;
            case 6: returnChar = 'G';
                break;
            case 7: returnChar = 'H';
                break;
            case 8: returnChar = 'I';
                break;
            case 9: returnChar = 'J';
                break;
            case 10: returnChar = 'K';
                break;
            case 11: returnChar = 'L';
                break;
            case 12: returnChar = 'M';
                break;
            case 13: returnChar = 'N';
                break;
            case 14: returnChar = 'O';
                break;
            case 15: returnChar = 'P';
                break;
            case 16: returnChar = 'Q';
                break;
            case 17: returnChar = 'R';
                break;
            case 18: returnChar = 'S';
                break;
            case 19: returnChar = 'T';
                break;
            case 20: returnChar = 'U';
                break;
            case 21: returnChar = 'V';
                break;
            case 22: returnChar = 'W';
                break;
            case 23: returnChar = 'X';
                break;
            case 24: returnChar = 'Y';
                break;
            case 25: returnChar = 'Z';
                break;
            default: returnChar = '!';
                break;
        }
        return returnChar;
    }
}
