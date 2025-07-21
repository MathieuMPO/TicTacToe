package com.tictactoe.gameengine;



import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.tictactoe.exceptions.AlreadyCheckedException;


public class CaseTest {

    private Case testCase;
    private Player redPlayer;
    private Player bluePlayer;

    @BeforeEach
    void setUp () {
        testCase = new Case(5);
        redPlayer = new Player(Color.RED);
        bluePlayer = new Player(Color.RED);
    }

    @Test
    void initializeTest () {
        assertFalse(testCase.isChecked(), "New case should not be checked");
        assertNull(testCase.getColor(), "New case should have no color");
        assertNull(testCase.getPlayer(), "New case should have no player");
        assertEquals(5, testCase.getPosition(), "Position should be correctly set");
    }

    @Test
    void checkTest () throws AlreadyCheckedException {
        testCase.setColor(redPlayer);
        assertTrue(testCase.isChecked(), "Case should be checked");
        assertEquals(Color.RED, testCase.getColor(), "Case should be checked in red");
        assertEquals(redPlayer, testCase.getPlayer(), "Case should have red Player");
    }

    @Test
    void alreadyCheckedTest () {
        assertDoesNotThrow(() -> testCase.setColor(redPlayer), "First check sould not throw any Exception");
        assertThrows(AlreadyCheckedException.class, () -> testCase.setColor(bluePlayer), "Second check sould throw an AlreadyCheckedException");
        assertThrows(AlreadyCheckedException.class, () -> testCase.setColor(redPlayer), "Second check sould throw an AlreadyCheckedException, even with the same player");
    }

    @Test
    void resetTest () throws AlreadyCheckedException {
        testCase.setColor(bluePlayer);
        testCase.reset();
        assertFalse(testCase.isChecked(), "Reseted case should not be checked");
        assertNull(testCase.getColor(), "Reseted case should have no color");
        assertNull(testCase.getPlayer(), "Reseted case should have no player");
        assertEquals(5, testCase.getPosition(), "Position should still be correctly set");
    }
}
