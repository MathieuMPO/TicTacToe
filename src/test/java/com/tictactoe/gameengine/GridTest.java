package com.tictactoe.gameengine;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.tictactoe.exceptions.AlreadyCheckedException;

public class GridTest {

    private Grid testGrid;
    private Player redPlayer;
    private Player bluePlayer;
    List<Case> casesTest;
    Case caseTest;

    @BeforeEach
    void setUp () {
        redPlayer = new Player(Color.RED);
        bluePlayer = new Player(Color.RED);
        testGrid = new Grid(redPlayer,bluePlayer);
        casesTest = testGrid.getGrid();
        caseTest = casesTest.get(0);
    }

    @Test
    void initializeTest () {
        assertNotNull(casesTest, "New grid should not be empty");
        assertEquals(9, casesTest.size(), "New grid should contain exactly 9 cells");
        assertFalse(caseTest.isChecked(), "New case should not be checked");
        assertNull(caseTest.getColor(), "New case should have no color");
        assertNull(caseTest.getPlayer(), "New case should have no player");
    }

    @Test
    void setColorTest () {
        assertDoesNotThrow(() -> testGrid.setColor(redPlayer, 0), "First color to be set should not throw any Exception");
        assertThrows(AlreadyCheckedException.class, () -> testGrid.setColor(bluePlayer, 0), "Second color to be set should throw an AlreadyCheckedException");
        assertTrue(caseTest.isChecked(), "Case should be checked");
        assertEquals(Color.RED, caseTest.getColor(), "Case should be checked in red");
        assertEquals(redPlayer, caseTest.getPlayer(), "Case should have red Player");
    }

    @Test
    void isWinnPlayerTest () throws AlreadyCheckedException {
        int[][] combinations = {
            {0, 1, 2}, {3, 4, 5}, {6, 7, 8}, // rows
            {0, 3, 6}, {1, 4, 7}, {2, 5, 8}, // columns
            {0, 4, 8}, {2, 4, 6}             // diagonals
        };

         for (int[] c : combinations) {
            casesTest.get(c[0]).setColor(redPlayer);
            casesTest.get(c[1]).setColor(redPlayer);
            casesTest.get(c[2]).setColor(redPlayer);
            assertEquals(redPlayer, testGrid.isWinnPlayer(), "The grid should be winning");
            testGrid.reset();
         }
    }

    @Test
    void isNotWinnPlayerTest () throws AlreadyCheckedException {
        casesTest.get(1).setColor(bluePlayer);
        assertNull(testGrid.isWinnPlayer(), "The grid should not be winning");
    }

    @Test
    void resetTest () throws AlreadyCheckedException {
        caseTest.setColor(bluePlayer);
        testGrid.reset();
        assertFalse(caseTest.isChecked(), "Reseted case should not be checked");
        assertNull(caseTest.getColor(), "Reseted case should have no color");
        assertNull(caseTest.getPlayer(), "Reseted case should have no player");
        assertEquals(0, caseTest.getPosition(), "Position should still be correctly set");
    }

}
