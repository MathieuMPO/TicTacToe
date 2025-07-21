package com.tictactoe.gui;

import javax.swing.SwingUtilities;
import com.tictactoe.gameengine.Game;

/**
 * Entry point of the Tic-Tac-Toe application.
 * Initializes the game and launches the main GUI window on the Event Dispatch Thread.
 */
public class Main {

    /**
     * The main method that starts the application.
     * Uses SwingUtilities to ensure that GUI components are created and updated
     * on the Event Dispatch Thread (EDT), which is the correct way to handle Swing GUIs.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        // Ensures GUI code runs on the EDT
        SwingUtilities.invokeLater(new Runnable() {
            
            @Override
            public void run() {
                // Create the main game window with a new game engine instance
                MainWindow main = new MainWindow(new Game());
                main.show(); // Show the window
            }

        });
    }
}
