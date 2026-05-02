package tests.BattleshipGame;

import BattleshipGame.GameLogic;
import BattleshipGame.MessageGrabber;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

class GameLogicTest {
    GameLogic gameLogic;
    MessageGrabber messageGrabber;

    @Test
    void setupPhase_ReturnsTrue_WhenValidInputsAreGiven() {
        messageGrabber = Mockito.mock(MessageGrabber.class);
        gameLogic = new GameLogic(messageGrabber,1,10);
        String testCoordinates = "A1 A2";
        String testShipClass = "PatrolBoat";
        boolean result = gameLogic.setupPhase(testShipClass,testCoordinates);
        Assertions.assertTrue(result);
    }

    @Test
    void setupPhase_ReturnsFalse_WhenUserGivesBadInput(){
        messageGrabber = Mockito.mock(MessageGrabber.class);
        gameLogic = new GameLogic(messageGrabber,1,10);
        String testShipClass = "Destroyer";
        String testCoordinates = "B100 B2 B3";
        boolean result = gameLogic.setupPhase(testShipClass,testCoordinates);
        Assertions.assertFalse(result);
    }

    @Test
    void mainPhase_ReturnsTrue_WhenValidInputIsGivenToPrompter() {
        messageGrabber = Mockito.mock(MessageGrabber.class);
        gameLogic = new GameLogic(messageGrabber,1,10);
        String testTarget = "A1";
        boolean result = gameLogic.mainPhase(testTarget);
        Assertions.assertTrue(result);
    }

    @Test
    void mainPhase_ReturnsFalse_WhenUserGivesBadInput() {
        messageGrabber = Mockito.mock(MessageGrabber.class);
        gameLogic = new GameLogic(messageGrabber,1,10);
        String testTarget = "A100";
        boolean result = gameLogic.mainPhase(testTarget);
        Assertions.assertFalse(result);
    }
}