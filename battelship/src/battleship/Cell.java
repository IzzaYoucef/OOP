package battleship;
import battleship.util.CellState;

/**
 * Represents a single cell on the Battleship board.
 * Each cell has coordinates, a state, and may be occupied by a boat.
 */
public class Cell {
    private int x;
    private int y;
    private CellState state = CellState.EMPTY;
    private String cellString;
    private boolean isInBoat = false;
    private Boat boat;

    /**
     * Constructs a new Cell with given coordinates.
     *
     * @param x the row index of the cell
     * @param y the column index of the cell
     */
    public Cell(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Returns the row index of the cell.
     *
     * @return the x-coordinate (row index) of the cell
     */
    public int getX() {
        return this.x;
    }

    /**
     * Returns the column index of the cell.
     *
     * @return the y-coordinate (column index) of the cell
     */
    public int getY() {
        return this.y;
    }

    /**
     * Returns the current state of the cell.
     *
     * @return the state of the cell
     */
    public CellState getCellState() {
        return this.state;
    }

    /**
     * Sets the state of the cell.
     *
     * @param newCellState the new state of the cell
     */
    public void setState(CellState newCellState) {
        this.state = newCellState;
    }

    /**
     * Checks whether the cell is occupied by a boat.
     *
     * @return {@code true} if the cell is occupied by a boat, otherwise {@code false}
     */
    public boolean hasBoat() {
        return this.isInBoat;
    }

    /**
     * Returns a string representation of the cell, including its position and state.
     *
     * @return a string describing the cell
     */
    @Override
    public String toString() {
        return this.x + " , " + this.y + " : " + this.state;
    }

    /**
     * Returns the string representation used for display purposes.
     *
     * @return the display string of the cell
     */
    public String getCellString() {
        return this.cellString;
    }

    /**
     * Sets the string used for representing the cell in the display.
     *
     * @param str the new display string of the cell
     */
    public void setCellString(String str) {
        this.cellString = str;
    }

    /**
     * Returns the boat occupying this cell, if any.
     *
     * @return the boat associated with this cell, or {@code null} if none
     */
    public Boat getBoat() {
        return this.boat;
    }

    /**
     * Associates a boat with this cell.
     *
     * @param boat the boat to set for this cell
     */
    public void setBoat(Boat boat) {
        this.boat = boat;
    }

    /**
     * Toggles the {@code isInBoat} attribute, indicating whether this cell is part of a boat.
     */
    public void setIsInBoatAttr() {
        this.isInBoat = !this.isInBoat;
    }

    /**
     * Returns whether this cell is part of a boat.
     *
     * @return {@code true} if the cell is in a boat, otherwise {@code false}
     */
    public boolean getisInBoatAttr() {
        return this.isInBoat;
    }
}
