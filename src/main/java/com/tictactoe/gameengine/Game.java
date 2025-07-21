package com.tictactoe.gameengine;

import com.tictactoe.exceptions.AlreadyCheckedException;

/**
 * Represents the core game logic for a Tic-Tac-Toe match.
 * Manages player turns, board state, and game outcomes.
 */
public class Game {

    // The game board (grid of cases)
    private Grid grid;

    // Current turn number (used to determine which player's turn it is)
    private int turn;

    // Array of players: RED, BLUE, and a special "DRAW" player for tie situations
    private final Player[] players = {
        new Player(Color.RED),
        new Player(Color.BLUE),
        new Player(Color.DRAW)
    };

    // The player who won the game, or null if no winner yet
    private Player winner;

    /**
     * Constructs a new Game and initializes the grid and turn count.
     */
    public Game() {
        grid = new Grid(players[0], players[1]);
        turn = 0;
    }

    /**
     * Constructs a new Game with an existing Grid and initializes the turn count.
     */
    public Game(Grid grid) {
        this.grid = grid;
        turn = 0;
    }

    /**
     * Handles a move by the specified player at a given position.
     * Retries if the selected case is already checked.
     * Updates and returns the winner (if any).
     *
     * @param player the player making the move
     * @param i the index of the cell (0 to 8)
     * @return the player who won after the move, or null if the game continues
     */
    private Player play(Player player, int i) {
		try {
			grid.setColor(player, i); // Try to mark the case
		} catch (AlreadyCheckedException e) {
			System.err.println(e.getMessage()); // Inform user of invalid move
			e.printStackTrace();
			System.exit(1); // Close the game
		}
        // Check for a winning player
        winner = grid.isWinnPlayer();

        // Check for a draw
        winner = checkDraw(winner);

        return winner;
    }

    /**
     * Processes a user's action (button click) and updates game state.
     *
     * @param buttonClicked the index of the clicked button (0 to 8)
     * @return an array of two Players: [playerWhoPlayed, winner]
     */
    public Player[] handleAction(int buttonClicked) {
        Player playerWhoPlayed = getPlayerTurn(); // Determine whose turn it is
        winner = play(playerWhoPlayed, buttonClicked); // Make the move
        Player[] gameState = {playerWhoPlayed, winner};
        addTurn(); // Move to the next turn
        return gameState;
    }

    /**
     * Increments the turn count by 1.
     */
    private void addTurn() {
        turn++;
    }

    /**
     * Resets the game to its initial state.
     * Clears the grid and resets the turn counter.
     */
    public void reset() {
        turn = 0;
        grid.reset();
    }

    /**
     * Returns the player whose turn it currently is.
     *
     * @return the current Player (RED or BLUE)
     */
    public Player getPlayerTurn() {
        return players[turn % 2];
    }

    /**
     * Checks if the game is a draw (no winner after 9 turns).
     *
     * @param player the current winner, or null if none
     * @return the original player if there's a winner, or DRAW if it's a draw
     */
    private Player checkDraw(Player player) {
        if (player == null && turn >= 8) {
            return players[2]; // Return DRAW player
        }
        return player;
    }

}
