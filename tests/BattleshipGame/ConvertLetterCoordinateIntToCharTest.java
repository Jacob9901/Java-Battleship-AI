package tests.BattleshipGame;

import BattleshipGame.ConvertLetterCoordinateIntToChar;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class ConvertLetterCoordinateIntToCharTest {

    @Test
    void convert_ConvertsIntToCorrespondingCharCase0() {
        int input = 0;
        char expected = 'A';
        char actual = ConvertLetterCoordinateIntToChar.convert(input);

        Assertions.assertEquals(expected,actual);
    }
    @Test
    void convert_ConvertsIntToCorrespondingCharCase10() {
        int input = 10;
        char expected = 'K';
        char actual = ConvertLetterCoordinateIntToChar.convert(input);

        Assertions.assertEquals(expected,actual);
    }
}