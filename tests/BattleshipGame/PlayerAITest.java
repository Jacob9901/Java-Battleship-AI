package BattleshipGame;


import Ships.BattleShip;
import Ships.Ship;
import org.junit.jupiter.api.Assertions;

import java.util.List;


class PlayerAITest {

    final Player testPlayer = new Player(10,0);
    final PlayerAI testAI = new PlayerAI(10,1,testPlayer.getPlayerPieces());

    @org.junit.jupiter.api.Test
    void placementPhase_ReturnsListCellsWithSizeEqualToSizeOfInput() {
        Ship testShip = new BattleShip(testPlayer.getPlayerId());

        List<Cell> testList = testAI.placementPhase(testShip);
        int expected = testShip.getSize();

        Assertions.assertEquals(testList.size(),expected);
    }

    @org.junit.jupiter.api.Test
    void placementPhase_ReturnsListOfAdjacentCells(){
        Ship testShip = new BattleShip(testPlayer.getPlayerId());

        List<Cell> testList = testAI.placementPhase(testShip);
        int cellOneData = testList.get(0).getLetterCoordinate() + testList.get(0).getNumberCoordinate();
        int cellTwoData = testList.get(1).getLetterCoordinate() + testList.get(1).getNumberCoordinate();
        int difference = Math.abs(cellOneData - cellTwoData);
        int expected = 1;

        Assertions.assertEquals(expected,difference);
    }

    @org.junit.jupiter.api.Test
    void attackPhase_WithEmptyHitStorage_ReturnsRandomCell() {
        Cell returnedCell = testAI.attackPhase();
        Cell secondReturnedCell = testAI.attackPhase();

        boolean result = returnedCell.equals(secondReturnedCell);

        Assertions.assertFalse(result);

    }
}