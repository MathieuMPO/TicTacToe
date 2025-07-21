package com.tictactoe.gameengine;

/**
 * Represents a player in the Tic-Tac-Toe game.
 * Each player is identified by a color.
 */
public class Player {

    // The color representing the player (e.g., "RED", "BLUE")
    private Color color;

    /**
     * Constructs a Player with the specified color.
     *
     * @param c the color assigned to the player
     */
    public Player(Color c) {
        color = c;
    }

    /**
     * Returns the color of the player.
     *
     * @return the color as a String
     */
    public Color getColor() {
        return color;
    }

    /**
     * Returns a string representation of the player,
     * which is simply their color.
     *
     * @return the color of the player
     */
    @Override
    public String toString() {
        return color.toString();
    }
}
