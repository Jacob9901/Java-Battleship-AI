package tests.BattleshipGame;

import BattleshipGame.AIShipPlacementBuilder;
import BattleshipGame.Cell;
import BattleshipGame.Player;
import Ships.Ship;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

class AIShipPlacementBuilderTest {
    Player testPlayer;
    Ship testShip;
    AIShipPlacementBuilder placementBuilder;
    @Test
    void buildList_ReturnsListOfCellsWithSizeEqualToInputShipSize() {
        testPlayer = new Player(10,0);
        placementBuilder = new AIShipPlacementBuilder(testPlayer.getPlayerPieces());
        testShip = testPlayer.getPlayerPieces().getShips().get("Battleship");

        List<Cell> outputList = placementBuilder.buildList(testShip);
        int expected = testShip.getSize();
        int actual = outputList.size();

        Assertions.assertEquals(expected,actual);
    }
    @Test
    void buildList_CellsInReturnedListAreAdjacent(){
        testPlayer = new Player(10,0);
        placementBuilder = new AIShipPlacementBuilder(testPlayer.getPlayerPieces());
        testShip = testPlayer.getPlayerPieces().getShips().get("Battleship");

        List<Cell> outputList = placementBuilder.buildList(testShip);
        Cell cellOne = outputList.get(0);
        Cell cellTwo = outputList.get(1);
        int letterDifference = Math.abs(cellOne.getLetterCoordinate() - cellTwo.getLetterCoordinate());
        int numberDifference = Math.abs(cellOne.getNumberCoordinate() - cellTwo.getNumberCoordinate());
        int differenceSum = letterDifference + numberDifference;
        boolean adjacencyCheck = differenceSum == 1;

        Assertions.assertTrue(adjacencyCheck);
    }
}