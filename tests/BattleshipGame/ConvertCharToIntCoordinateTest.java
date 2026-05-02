package tests.BattleshipGame;

import BattleshipGame.ConvertCharToIntCoordinate;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class ConvertCharToIntCoordinateTest {

    @Test
    void convert_ConvertsCharToCorrespondingIntCaseA() {
        char input = 'A';
        int expected = 0;
        int actual = ConvertCharToIntCoordinate.convert(input);
        Assertions.assertEquals(expected,actual);
    }
    @Test
    void convert_ConvertsCharToCorrespondingIntCaseD() {
        char input = 'D';
        int expected = 3;
        int actual = ConvertCharToIntCoordinate.convert(input);
        Assertions.assertEquals(expected,actual);
    }
}