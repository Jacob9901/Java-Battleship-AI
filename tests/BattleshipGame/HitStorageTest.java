package tests.BattleshipGame;

import BattleshipGame.Cell;
import BattleshipGame.HitStorage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class HitStorageTest {
    HitStorage hitStorage;

    @BeforeEach
    void init(){
        hitStorage = new HitStorage();
    }

    @Test
    void determineHorV_RespondsVertical_IfCellsInListDifferByNumberCoordinate() {
        Cell cellOne = new Cell(0,0);
        Cell cellTwo = new Cell(0,1);
        hitStorage.add(cellOne,"Destroyer");
        hitStorage.add(cellTwo,"Destroyer");

        String expected = "Vertical";
        hitStorage.determineHorV();
        String actual = hitStorage.getHorizontalOrVertical("Destroyer");

        Assertions.assertEquals(expected,actual);
    }

    @Test
    void determineHorV_RespondsHorizontal_IfCellsInListDifferByLetterCoordinate(){
        Cell cellOne = new Cell(0,0);
        Cell cellTwo = new Cell(1,0);
        hitStorage.add(cellOne,"Destroyer");
        hitStorage.add(cellTwo,"Destroyer");

        String expected = "Horizontal";
        hitStorage.determineHorV();
        String actual = hitStorage.getHorizontalOrVertical("Destroyer");

        Assertions.assertEquals(expected,actual);
    }

    @Test
    void add_UpdatesAList_IfListCorrespondingToShipTypeExists() {
        Cell cellOne = new Cell(0,0);
        Cell cellTwo = new Cell(1,0);
        hitStorage.add(cellOne,"Destroyer");

        int before = hitStorage.get(0).getCells().size();
        int expected = hitStorage.size();
        hitStorage.add(cellTwo,"Destroyer");
        int after = hitStorage.get(0).getCells().size();
        int actual = hitStorage.size();

        Assertions.assertNotEquals(before,after);
        Assertions.assertEquals(expected,actual);
    }

    @Test
    void add_CreatesNewList_IfListCorrespondingToShipTypeDoesNotExist(){
        Cell cellOne = new Cell(0,0);

        int unexpected = hitStorage.size();
        hitStorage.add(cellOne,"Carrier");
        int actual = hitStorage.size();

        Assertions.assertNotEquals(unexpected,actual);
    }

    @Test
    void removeList_RemovesListCorrespondingToInputShipType() {
        Cell cellOne = new Cell(0,2);
        Cell cellTwo = new Cell(10,1);
        Cell cellThree = new Cell(0,1);
        Cell cellFour = new Cell(10,0);
        hitStorage.add(cellOne,"Carrier");
        hitStorage.add(cellTwo,"Submarine");
        hitStorage.add(cellThree,"Carrier");
        hitStorage.add(cellFour,"Submarine");

        int before = hitStorage.size();
        hitStorage.removeList("Carrier");
        int after = hitStorage.size();
        String expected = "Submarine";
        String actual = hitStorage.get(0).getShipType();

        Assertions.assertNotEquals(before,after);
        Assertions.assertEquals(expected,actual);
    }

    @Test
    void sort_SortsAllListsInStorage() {
        Cell cellOne = new Cell(0,2);
        Cell cellTwo = new Cell(10,1);
        Cell cellThree = new Cell(0,1);
        Cell cellFour = new Cell(10,0);
        hitStorage.add(cellOne,"Carrier");
        hitStorage.add(cellTwo,"Submarine");
        hitStorage.add(cellThree,"Carrier");
        hitStorage.add(cellFour,"Submarine");

        hitStorage.sort();
        int letterDifferenceOne = (hitStorage.get(0).get(1).getLetterCoordinate() - hitStorage.get(0).get(0).getLetterCoordinate());
        int letterDifferenceTwo = (hitStorage.get(1).get(1).getLetterCoordinate() - hitStorage.get(1).get(0).getLetterCoordinate());
        int numberDifferenceOne = (hitStorage.get(0).get(1).getNumberCoordinate() - hitStorage.get(0).get(0).getNumberCoordinate());
        int numberDifferenceTwo = (hitStorage.get(1).get(1).getNumberCoordinate() - hitStorage.get(1).get(0).getNumberCoordinate());
        boolean letterCheckOne = letterDifferenceOne == 0;
        boolean letterCheckTwo = letterDifferenceTwo == 0;
        boolean numberCheckOne = numberDifferenceOne > 0;
        boolean numberCheckTwo = numberDifferenceTwo > 0;

        Assertions.assertTrue(letterCheckOne);
        Assertions.assertTrue(letterCheckTwo);
        Assertions.assertTrue(numberCheckOne);
        Assertions.assertTrue(numberCheckTwo);
    }
}