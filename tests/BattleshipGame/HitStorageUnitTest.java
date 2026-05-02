package tests.BattleshipGame;

import BattleshipGame.Cell;
import BattleshipGame.HitStorageUnit;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


class HitStorageUnitTest {
    HitStorageUnit hitStorageUnit;
    @BeforeEach
    void init(){
        String shipType = "BattleShip";
        hitStorageUnit = new HitStorageUnit(shipType);
    }
    @Test
    void determineHorV_UpdatesHorizontalOrVerticalToVertical_WhenCellsHaveADifferenceInLetterCoordinate() {
        hitStorageUnit.add(new Cell(0,0));
        hitStorageUnit.add(new Cell(0,1));
        String expected = "Vertical";
        hitStorageUnit.determineHorV();
        String actual = hitStorageUnit.getHorizontalOrVertical();
        Assertions.assertEquals(expected,actual);
    }
    @Test
    void determineHorV_UpdatesHorizontalOrVerticalToHorizontal_WhenCellsHaveADifferenceInLetterCoordinate() {
        hitStorageUnit.add(new Cell(0,0));
        hitStorageUnit.add(new Cell(1,0));
        String expected = "Horizontal";
        hitStorageUnit.determineHorV();
        String actual = hitStorageUnit.getHorizontalOrVertical();
        Assertions.assertEquals(expected,actual);
    }

    @Test
    void get_ReturnsCellAtIndex() {
        Cell cellOne = new Cell(0,0);
        Cell cellTwo = new Cell(0,1);
        hitStorageUnit.add(cellOne);
        hitStorageUnit.add(cellTwo);
        Cell actual = hitStorageUnit.get(0);
        Cell expected = cellOne;
        Assertions.assertEquals(expected,actual);
    }

    @Test
    void getLast_ReturnsCellAtFinalIndex() {
        Cell cellOne = new Cell(0,0);
        Cell cellTwo = new Cell(0,1);
        hitStorageUnit.add(cellOne);
        hitStorageUnit.add(cellTwo);
        Cell actual = hitStorageUnit.getLast();
        Cell expected = cellTwo;
        Assertions.assertEquals(expected,actual);
    }

    @Test
    void add_AppendsInputCellIntoCellsList() {
        Cell cellOne = new Cell(0,0);
        Assertions.assertNull(hitStorageUnit.getLast());
        hitStorageUnit.add(cellOne);
        Assertions.assertEquals(cellOne,hitStorageUnit.getLast());
    }

    @Test
    void sort_MovesCellsIntoOrderFromLowestCoordinatesToGreatestCoordinates() {
        Cell cellOne = new Cell(1,0);
        Cell cellTwo = new Cell(0,0);
        hitStorageUnit.add(cellOne);
        hitStorageUnit.add(cellTwo);
        Cell expected = cellOne;
        hitStorageUnit.sort();
        Cell actual = hitStorageUnit.getLast();
        Assertions.assertEquals(expected,actual);
    }
}