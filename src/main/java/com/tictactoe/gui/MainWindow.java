package com.tictactoe.gui;

import javax.swing.*;
import com.tictactoe.gameengine.Game;
import com.tictactoe.gameengine.Player;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;

/**
 * MainWindow is the main GUI class for the Tic-Tac-Toe game.
 * It creates and manages the application window, layout panels, game buttons,
 * and handles user interaction and game state updates.
 */
public class MainWindow {

    /** The main application window (JFrame). */
    private JFrame window;

    /** Map linking layout positions (BorderLayout constants) to JPanel instances. */
    private Map<String, JPanel> panels;

    /** Map linking grid positions (0–8) to game buttons. */
    private Map<Integer, JButton> buttons;

    /** The game engine handling logic. */
    private Game game;

    /** Stores the current game state: [playerWhoPlayed, winner]. */
    private Player[] gameState;

    /** Color mapping based on player string identifiers. */
    private final Map<com.tictactoe.gameengine.Color, Color> colors = Map.of(com.tictactoe.gameengine.Color.RED, Color.RED, com.tictactoe.gameengine.Color.BLUE, Color.BLUE);

    /**
     * Constructs the MainWindow and initializes the GUI components.
     * @param game The Game instance containing game logic.
     */
    public MainWindow(Game game) {
        window = new JFrame();
        panels = new HashMap<>();
        buttons = new HashMap<>();
        this.game = game;
        initializeFrame();
    }

    /**
     * Initializes the main JFrame and adds layout panels.
     */
    private void initializeFrame() {
        window.setTitle("TestGui 0.1");
        window.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        window.setSize(800, 500);
        window.setResizable(false);
        window.setLocationRelativeTo(null); // Center on screen

        // Define layout positions
        String[] borderLayout = {
            BorderLayout.NORTH,
            BorderLayout.EAST,
            BorderLayout.SOUTH,
            BorderLayout.WEST,
            BorderLayout.CENTER
        };

        // Create and register a panel for each layout position
        for (String layout : borderLayout) {
            JPanel panel = new JPanel();
            panel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 5));
            panel.setBackground(Color.WHITE);
            window.add(panel, layout);
            panels.put(layout, panel);
        }

        // Initialize each panel with its respective content/layout
        initializePanelNorth(panels.get(borderLayout[0]));
        initializePanelSides(panels.get(borderLayout[1]));
        initializePanelSides(panels.get(borderLayout[3]));
        initializePanelSouth(panels.get(borderLayout[2]));
        initializeMainPanel(panels.get(borderLayout[4]));
    }

    /**
     * Initializes the NORTH panel with a title.
     * @param panel JPanel in the NORTH region.
     */
    private void initializePanelNorth(JPanel panel) {
        JLabel title = new JLabel("Tic-Tac-Toe");
        title.setFont(new Font("Calibri", Font.BOLD, 48));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0)); // Top padding
        panel.add(title);
    }

    /**
     * Configures side panels (EAST/WEST) to occupy ~20% of the window width.
     * @param panel JPanel in EAST or WEST.
     */
    private void initializePanelSides(JPanel panel) {
        int width = (int) (window.getWidth() * 0.2);
        panel.setPreferredSize(new Dimension(width, 0));
    }

    /**
     * Initializes the CENTER panel with a 3x3 grid of buttons.
     * Each button corresponds to a position on the game grid.
     * @param panel JPanel in CENTER.
     */
    private void initializeMainPanel(JPanel panel) {
        panel.setBackground(Color.BLACK);
        panel.setLayout(new GridLayout(3, 3, 1, 1)); // 3x3 grid with spacing
        for (int i = 0; i < 9; i++) {
            JButton button = initializeButtons();
            buttons.put(i, button);
            panel.add(button);
        }
    }

    /**
     * Configures the SOUTH panel to occupy ~10% of the window height.
     * @param panel JPanel in SOUTH.
     */
    private void initializePanelSouth(JPanel panel) {
        int height = (int) (window.getHeight() * 0.1);
        panel.setPreferredSize(new Dimension(0, height));
    }

    /**
     * Creates and returns a JButton configured for the game grid.
     * @return A new game button.
     */
    private JButton initializeButtons() {
        JButton button = new JButton();
        button.setBackground(Color.WHITE);
        button.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));

        // Add click listener
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buttonClicked(button);
            }
        });

        return button;
    }

    /**
     * Handles a button click: updates game logic and UI.
     * @param button The clicked JButton.
     */
    private void buttonClicked(JButton button) {
        int buttonClicked = 0;

        // Identify which button was clicked by finding its key
        for (Map.Entry<Integer, JButton> entry : buttons.entrySet()) {
            if (entry.getValue().equals(button)) {
                buttonClicked = entry.getKey();
            }
        }

        // Update game state based on user action
        gameState = game.handleAction(buttonClicked);

        // Change button color to reflect player
        button.setBackground(colors.get(gameState[0].getColor()));
        button.setEnabled(false);

        // Handle end of game (win or draw)
        winnerHandler();
    }

    /**
     * Handles the logic after a winner or draw is determined.
     * Disables the grid and optionally restarts or exits.
     */
    private void winnerHandler() {
        Player winner = gameState[1];
        if (winner != null) {
            disableGrid();
            if (askRestart(winner)) {
                restart(); // Restart game
            } else {
                System.exit(0); // Exit application
            }
        }
    }

    /**
     * Displays a pop-up asking the user whether to restart the game.
     * @param winner The player who won or "DRAW".
     * @return true if user wants to restart, false otherwise.
     */
    private boolean askRestart(Player winner) {
        String winningMsg;
        if (!winner.toString().equals("DRAW")) {
            winningMsg = "The winner is " + winner + "\nDo you want to restart the game?";
        } else {
            winningMsg = "Draw\nDo you want to restart the game?";
        }

        int result = JOptionPane.showConfirmDialog(
            null,
            winningMsg,
            "Fin de partie",
            JOptionPane.YES_NO_OPTION
        );

        return result == JOptionPane.YES_OPTION;
    }

    /**
     * Disables all game buttons, preventing further input.
     */
    private void disableGrid() {
        for (int index = 0; index < buttons.size(); index++) {
            buttons.get(index).setEnabled(false);
        }
    }

    /**
     * Resets the game logic and UI for a new round.
     */
    private void restart() {
        game.reset();
        for (int index = 0; index < buttons.size(); index++) {
            buttons.get(index).setBackground(Color.WHITE);
            buttons.get(index).setEnabled(true);
        }
    }

    /**
     * Makes the application window visible to the user.
     */
    public void show() {
        window.setVisible(true);
    }
}
