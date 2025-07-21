package com.tictactoe.exceptions;

/**
 * Custom exception thrown when a player attempts to play on a cell
 * that has already been selected.
 */
public class AlreadyCheckedException extends Exception {

    /**
     * Constructs a new AlreadyCheckedException with a specific error message.
     *
     * @param msg the detail message explaining the reason for the exception
     */
    public AlreadyCheckedException(String msg) {
        // Call the superclass constructor to set the error message
        super(msg);
    }
}

