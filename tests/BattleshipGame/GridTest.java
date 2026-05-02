package tests.BattleshipGame;

import BattleshipGame.Grid;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class GridTest {
    Grid testGrid;
    @Test
    void generateGrid_ConstructsTwoDimensionalArrayWithSizesEqualToInputs() {
        testGrid = new Grid();
        Assertions.assertTrue(testGrid.getTwoDList().isEmpty());
        testGrid.generateGrid(10,10);
        int expected = 10;
        int dimensionOne = testGrid.getTwoDList().size();
        int dimensionTwo = testGrid.getTwoDList().get(0).size();
        Assertions.assertEquals(expected,dimensionOne);
        Assertions.assertEquals(expected,dimensionTwo);
    }
}