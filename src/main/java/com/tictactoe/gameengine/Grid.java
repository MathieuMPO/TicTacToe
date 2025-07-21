package com.tictactoe.gameengine;

import com.tictactoe.exceptions.AlreadyCheckedException;
import java.util.*;

/**
 * Represents the Tic-Tac-Toe game board.
 * Manages the individual cells (Case objects), handles marking actions,
 * checks for winning combinations, and supports board reset.
 */
public class Grid {

    // List of the 9 cases that make up the game board
    private List<Case> cases;

    /**
     * Constructs a new Grid and initializes the 9 cases.
     * 
     * @param p1 the first player (not used directly here)
     * @param p2 the second player (not used directly here)
     */
    public Grid(Player p1, Player p2) {
        cases = new ArrayList<Case>();
        createGrid();	
    }

    /**
     * Initializes the 9 cells on the board with their respective positions.
     * Positions are accessed with 0-based indices.
     */
    private void createGrid() {
        for (int i = 0; i < 9; i++) {
            cases.add(new Case(i));
        }
    }

    /**
     * Returns the list of cells.
     *
     * @return an ArrayList of Case with the cells of the grid.
     */
    protected List<Case> getGrid() {
        return cases;
    }

    /**
     * Sets the color/player of the case at a given index.
     *
     * @param player the player attempting to mark the case
     * @param i the index of the case to mark (0 to 8)
     * @throws AlreadyCheckedException if the case is already marked
     */
    protected void setColor(Player player, int i) throws AlreadyCheckedException {
        cases.get(i).setColor(player);
    }

    /**
     * Checks if there's a winning player on the current board.
     * Evaluates all 8 possible win conditions (3 rows, 3 columns, 2 diagonals).
     *
     * @return the winning Player, or null if no winner yet
     */
    protected Player isWinnPlayer() {
        Player winner = null;

        // All winning index combinations
        int[][] combinations = {
            {0, 1, 2}, {3, 4, 5}, {6, 7, 8}, // rows
            {0, 3, 6}, {1, 4, 7}, {2, 5, 8}, // columns
            {0, 4, 8}, {2, 4, 6}             // diagonals
        };

        for (int[] c : combinations) {
            Case a = cases.get(c[0]);
            Case b = cases.get(c[1]);
            Case c_ = cases.get(c[2]);

            // Check if all three cases have the same non-null color
            if (a.getColor() != null && a.getColor().equals(b.getColor()) && a.getColor().equals(c_.getColor())) {
                // Set winner as the player who owns these cases
                winner = a.getPlayer(); 
            }
        }

        return winner; 
    }

    /**
     * Resets the grid by clearing all player marks on the 9 cases.
     */
    protected void reset() {
        for (Case case1 : cases) {
            case1.reset();
        }
    }
}
