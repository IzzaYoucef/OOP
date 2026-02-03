package battleship;

import java.util.ArrayList;
import battleship.util.CellState;
import battleship.util.Direction;

/**
 * Represents a boat in the Battleship game.
 * A boat is defined by its starting position, length, direction, and cell states.
 */
public class Boat {

    private int rowStart;
    private int colStart;
    private int length;
    private ArrayList<CellState> boatCellsState = new ArrayList<>();
    private Direction direction;
    private boolean sunked = false;

    /**
     * Constructs a new Boat with the given parameters.
     *
     * @param rowStart  the starting row position of the boat
     * @param colStart  the starting column position of the boat
     * @param length    the length of the boat
     * @param direction the direction of the boat (horizontal or vertical)
     */
    public Boat(int rowStart, int colStart, int length, Direction direction) {
        this.rowStart = rowStart;
        this.colStart = colStart;
        this.length = length;
        this.direction = direction;

        for (int i = 0; i < length; i++) {
            this.boatCellsState.add(CellState.EMPTY);
        }
    }

    /**
     * Checks whether all the cells of the boat have been hit.
     *
     * @return {@code true} if all cells are in the {@link CellState#HIT} state, otherwise {@code false}
     */
    public boolean areAllCellsHit() {
        for (CellState state : boatCellsState) {
            if (state != CellState.HIT) {
                return false;
            }
        }
        return true;
    }

    /**
     * Returns the length of the boat.
     *
     * @return the boat length
     */
    public int getLength() {
        return this.length;
    }

    /**
     * Returns the starting row position of the boat.
     *
     * @return the row index where the boat starts
     */
    public int getRowStart() {
        return this.rowStart;
    }

    /**
     * Returns the starting column position of the boat.
     *
     * @return the column index where the boat starts
     */
    public int getColStart() {
        return this.colStart;
    }

    /**
     * Returns the direction of the boat.
     *
     * @return the direction of the boat (horizontal or vertical)
     */
    public Direction getDirection() {
        return this.direction;
    }

    /**
     * Checks whether the boat has been sunk.
     *
     * @return {@code true} if the boat is sunk, otherwise {@code false}
     */
    public boolean isTheBoatSuncked() {
        return this.sunked;
    }

    /**
     * Sets the boat as sunk.
     */
    public void setSuncked() {
        this.sunked = true;
    }

    /**
     * Returns the list of cell states representing the condition of each part of the boat.
     *
     * @return an {@link ArrayList} of {@link CellState} objects representing the boat's cells
     */
    public ArrayList<CellState> getBoatCellsState() {
        return this.boatCellsState;
    }

    /**
     * Determines the index of a specific cell within the boat based on its coordinates.
     *
     * @param x the row position of the cell
     * @param y the column position of the cell
     * @return the index of the cell within the boat, or {@code -1} if the cell is not part of the boat
     */
    public int getIndexOfCellInBoat(int x, int y) {
        if (direction == Direction.HORIZONTAL) {
            if (x == rowStart && y >= colStart && y < colStart + length) {
                return y - colStart;
            }
        } else if (direction == Direction.VERTICAL) {
            if (y == colStart && x >= rowStart && x < rowStart + length) {
                return x - rowStart;
            }
        }
        return -1;
    }
}
