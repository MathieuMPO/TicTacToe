package com.tictactoe.gameengine;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class GameTest {

    Game testGame;
    Grid testGrid;
    Player player1;
    Player player2;

    @BeforeEach
    void setUp () {
        player1 = new Player(Color.RED);
        player2 = new Player(Color.BLUE);
        testGrid = new Grid(player1,player2);
        testGame = new Game(testGrid);
    }

    @Test
    void gameTest () {
        Player[] expectedReturn = {player1,null};
        Player[] actualReturn = testGame.handleAction(0);
        assertEquals(expectedReturn[0].getColor(), actualReturn[0].getColor(),"The method should return the player.");
        assertEquals(expectedReturn[0].getColor(),testGrid.getGrid().get(0).getColor(), "The first case should be checked with the same color than the player who played.");
    }
}
