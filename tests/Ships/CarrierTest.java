package Ships;

import BattleshipGame.Cell;
import BattleshipGame.Player;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;


class CarrierTest {

    Player testPlayer;
    Carrier testShip;
    List<Cell> cellList;
    @BeforeEach
    void init(){
        testPlayer = new Player(10,0);
        testShip = new Carrier(testPlayer.getPlayerId());
    }
    @Test
    void setLocation_UpdatesLocationField() {
        cellList = new ArrayList<>();
        Cell testCellOne = new Cell(0,0);
        Cell testCellTwo = new Cell(0,1);
        Cell testCellThree = new Cell(0,2);
        Cell testCellFour = new Cell(0,3);
        Cell testCellFive = new Cell(0,4);
        cellList.add(testCellOne);
        cellList.add(testCellTwo);
        cellList.add(testCellThree);
        cellList.add(testCellFour);
        cellList.add(testCellFive);

        testShip.setLocation(cellList);

        Assertions.assertEquals(testShip.getLocation(),cellList);
    }
    @Test
    void damageShip_DecreasesHealthByOne() {
        int expected = testShip.getHealth() - 1;
        testShip.damageShip();
        int health = testShip.getHealth();

        Assertions.assertEquals(expected,health);
    }
    @Test
    void damageShip_SetsStatusToFalse_WhenHealthEqualsZero(){
        boolean expected = false;

        testShip.damageShip();
        testShip.damageShip();
        testShip.damageShip();
        testShip.damageShip();
        testShip.damageShip();
        boolean actual = testShip.getStatus();

        Assertions.assertEquals(expected,actual);
    }
}