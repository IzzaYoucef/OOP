package battleship;

import java.io.IOException;
import battleship.*;
import io.Input;

/**
 * Represents the main game controller for Battleship.
 * <p>
 * The {@code Game} class manages the game loop, user input,
 * and interaction between the player and the {@link Board}.
 * </p>
 */
public class Game {

    private boolean gameOver;
    private Board board;

    /**
     * Creates a new {@code Game} instance.
     *
     * @param board the game board to be used in this game
     */
    public Game(Board board) {
        this.board = board;
        this.gameOver = false;
    }

    // 
    // public boolean getGameOver() {
    //     return this.gameOver;
    // }
    // 
    // public void setGameOver() {
    //     this.gameOver = true;
    // }

    /**
     * Starts and manages the main gameplay loop.
     * <p>
     * This method continuously displays the board, prompts the user for
     * coordinates to shoot at, and updates the board accordingly.
     * The game ends when all boats have been destroyed.
     * </p>
     * <p>
     * Steps performed in the loop:
     * <ul>
     *   <li>Display the current state of the board</li>
     *   <li>Ask the player for input (coordinates)</li>
     *   <li>Attempt to shoot at the chosen position</li>
     *   <li>Display the result of the shot</li>
     *   <li>End the game if all boats are sunk</li>
     * </ul>
     * </p>
     */
    public void play() {
        int x = -1;
        int y = -1;

        while (!gameOver) {
            // Update the display of cell symbols
            board.setCellsStrings();
            board.displayBoard();

            System.out.println("Veuillez saisir une position à tirer : ");
            boolean validInput = false;

            while (!validInput) {
                try {
                    System.out.print("x : ");
                    x = Input.readInt();
                    System.out.print("y : ");
                    y = Input.readInt();
                    validInput = true;
                } catch (IOException e) {
                    System.out.println("Entrée invalide, réessayez !");
                }
            }

            // Shoot at the selected cell
            try {
                board.shoot(x, y);
            } catch (InvalidPositionException | ArrayIndexOutOfBoundsException e) {
                System.out.println("Erreur : " + e.getMessage());
                continue; // Skip to the next loop iteration
            }

            // Display the state of the cell after the shot
            System.out.println("État du tir : " + board.getCell(x, y).getCellState());
            System.out.println(board.getNumberOfBoats());

            // Check if all boats are sunk
            if (board.getNumberOfBoats() == 0) {
                System.out.println("Joyeux anniversaire Narimane 🎉💖\r\n" + //
                                        "Je te souhaite une journée remplie de bonheur, de rires et de belles surprises !\r\n" + //
                                        "Que cette nouvelle année t’apporte tout ce que tu désires — la réussite, la santé, et plein de moments magiques 🌸🥰\r\n" + //
                                        "Profite bien de ta journée !\r\n" + //
                                        "");
             this.gameOver = !this.gameOver ; 
            }
        }
    }
}
