package com.tictactoe.gameengine;

import com.tictactoe.exceptions.AlreadyCheckedException;

/**
 * Represents a single cell (or "case") on the Tic-Tac-Toe board.
 * Each Case holds its position and a reference to the Player who marked it (if any).
 */
public class Case {

    // Index of the cell on the board (0–8)
    private int position;

    // The player who has marked this cell, or null if the cell is empty
    private Player player;

    /**
     * Constructor to initialize the Case with its position on the board.
     *
     * @param p the position index (typically 0 to 8)
     */
    public Case(int p) {
        position = p;
    }

    /**
     * Checks if the cell is already marked by a player.
     *
     * @return true if the cell has been marked; false otherwise
     */
    public boolean isChecked() {
        boolean ischecked = false;
        if (player != null) {
            ischecked = true;
        }
        return ischecked;
    }

    /**
     * Returns the color of the player who marked this cell.
     *
     * @return the color as a String, or null if unmarked
     */
    public Color getColor() {
        if (player != null) {
            return player.getColor();
        }
        return null;
    }

    /**
     * Returns the player who marked this cell.
     *
     * @return the Player object, or null if the cell is unmarked
     */
    public Player getPlayer() {
        return player;
    }

    /**
     * Returns the position index of this cell on the board.
     *
     * @return the position (0 to 8)
     */
    public int getPosition() {
        return position;
    }

    /**
     * Marks this cell with the specified player's color.
     * Throws an exception if the cell is already marked.
     *
     * @param p the player who is attempting to mark the cell
     * @throws AlreadyCheckedException if the cell is already occupied
     */
    protected void setColor(Player p) throws AlreadyCheckedException {
        if (player == null) {
            player = p;
        } else {
            throw new AlreadyCheckedException("La case est déjà occupée");
        }
    }

    /**
     * Resets the cell by clearing the player mark.
     * This can be used to restart a game.
     */
    protected void reset() {
        player = null;
    }
}
