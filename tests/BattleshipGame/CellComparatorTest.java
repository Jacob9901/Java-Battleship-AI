package tests.BattleshipGame;

import BattleshipGame.Cell;
import BattleshipGame.CellComparator;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class CellComparatorTest {

    @Test
    void compare_ReturnsNegative_WhenFirstCellIDLessThanSecondCellID() {
        Cell cellOne = new Cell(0,0);
        Cell cellTwo = new Cell(0,1);
        int expected = -1;
        CellComparator comparator = new CellComparator();
        int actual = comparator.compare(cellOne,cellTwo);
        Assertions.assertEquals(expected,actual);
    }
    @Test
    void compare_ReturnsPositive_WhenFirstCellIDGreaterThanSecondCellID() {
        Cell cellOne = new Cell(0,2);
        Cell cellTwo = new Cell(0,1);
        int expected = 1;
        CellComparator comparator = new CellComparator();
        int actual = comparator.compare(cellOne,cellTwo);
        Assertions.assertEquals(expected,actual);
    }
    @Test
    void compare_ReturnsZero_WhenFirstCellIDEqualToSecondCellID() {
        Cell cellOne = new Cell(0,1);
        Cell cellTwo = new Cell(0,1);
        int expected = 0;
        CellComparator comparator = new CellComparator();
        int actual = comparator.compare(cellOne,cellTwo);
        Assertions.assertEquals(expected,actual);
    }
}