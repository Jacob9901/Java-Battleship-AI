package tests.BattleshipGame;

import BattleshipGame.Player;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PlayerTest {
    Player testPlayer;
    @BeforeEach
    void init(){
        testPlayer = new Player(10,0);
    }

    @Test
    void takeDamage_DecreasesHealthFieldByOne() {
        int health = testPlayer.getHealthPoints();
        int expected = health - 1;
        testPlayer.takeDamage();
        int actual = testPlayer.getHealthPoints();

        Assertions.assertEquals(expected,actual);
    }

    @Test
    void takeDamage_SetsStatusToFalse_WhenHealthPointsEqualsZero(){
        testPlayer.takeDamage();
        testPlayer.takeDamage();
        testPlayer.takeDamage();
        testPlayer.takeDamage();
        testPlayer.takeDamage();

        Assertions.assertFalse(testPlayer.getStatus());
    }
}