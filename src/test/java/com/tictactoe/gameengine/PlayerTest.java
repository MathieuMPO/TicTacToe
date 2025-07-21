package com.tictactoe.gameengine;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class PlayerTest {

    @Test
    void testToString () {
        Player player = new Player(Color.RED);
        assertEquals(Color.RED, player.toString());
    }
    
}
