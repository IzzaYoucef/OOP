package battleship;

import java.util.ArrayList;
import battleship.util.CellState;
import battleship.util.Direction;

/**
 * Represents the Battleship game board.
 * <p>
 * The board contains a grid of {@link Cell} objects and manages boat placement,
 * shooting actions, and display logic.
 * </p>
 */
public class Board {

    private Cell[][] cells;
    private ArrayList<Boat> listOfBoats = new ArrayList<>();
    private int numberOfBoats;
    private int height ; 
    private int width;

    /**
     * Constructs a new game board with the specified height and width.
     *
     * @param height the number of rows of the board
     * @param width  the number of columns of the board
     */
    public Board(int height, int width) {
        this.height = height;
        this.width = width;
        this.cells = new Cell[height][width];
        this.listOfBoats = new ArrayList<>();

        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                this.cells[i][j] = new Cell(i, j);
            }
        }
        this.setCellsStrings();
    }

    /**
     * Returns the number of boats currently on the board.
     *
     * @return the number of boats
     */
    public int getNumberOfBoats() {
        return this.listOfBoats.size();
    }

    /**
     * Returns the height (number of rows) of the board.
     *
     * @return the height of the board
     */
    public int getHeight() {
        return this.height;
    }

    /**
     * Returns the width (number of columns) of the board.
     *
     * @return the width of the board
     */
    public int getWidth() {
        return this.width;
    }

    /**
     * Retrieves the cell located at the specified coordinates.
     *
     * @param row the row index of the cell
     * @param col the column index of the cell
     * @return the {@link Cell} object at the given position
     */
    public Cell getCell(int row, int col) {
        return this.cells[row][col];
    }

    /**
     * Adds a boat to the board after verifying its position and ensuring no overlap.
     *
     * @param boat the {@link Boat} to be added
     * @throws InvalidPositionException if the boat's position is invalid or overlaps another boat
     */
    public void addBoat(Boat boat) throws InvalidPositionException {
        // Validate coordinates
        if (boat.getRowStart() >= height || boat.getColStart() >= width) {
            throw new InvalidPositionException("Invalid boat position");
        }

        // Check for out-of-bounds and overlapping
        if (boat.getDirection() == Direction.HORIZONTAL) {
            if (boat.getColStart() + boat.getLength() > width) {
                throw new InvalidPositionException("Boat goes out of bounds (horizontal)");
            }
            for (int i = 0; i < boat.getLength(); i++) {
                if (cells[boat.getRowStart()][boat.getColStart() + i].getisInBoatAttr()) {
                    throw new InvalidPositionException("Boat overlaps another boat");
                }
            }

            // Place the boat
            for (int i = 0; i < boat.getLength(); i++) {
                cells[boat.getRowStart()][boat.getColStart() + i].setBoat(boat);
                cells[boat.getRowStart()][boat.getColStart() + i].setIsInBoatAttr();
            }

        } else {
            if (boat.getRowStart() + boat.getLength() > height) {
                throw new InvalidPositionException("Boat goes out of bounds (vertical)");
            }
            for (int i = 0; i < boat.getLength(); i++) {
                if (cells[boat.getRowStart() + i][boat.getColStart()].getisInBoatAttr()) {
                    throw new InvalidPositionException("Boat overlaps another boat");
                }
            }

            for (int i = 0; i < boat.getLength(); i++) {
                cells[boat.getRowStart() + i][boat.getColStart()].setBoat(boat);
                cells[boat.getRowStart() + i][boat.getColStart()].setIsInBoatAttr();
            }
        }

        // Add the boat to the list after validation
        listOfBoats.add(boat);
    }

    /**
     * Fires a shot at the specified coordinates.
     * <p>
     * Updates the state of the targeted cell and handles hit/miss logic.
     * If a boat is completely hit, it is removed from the list of active boats.
     * </p>
     *
     * @param x the row coordinate of the target cell
     * @param y the column coordinate of the target cell
     * @throws InvalidPositionException if the shot position is invalid
     * @throws IndexOutOfBoundsException if the shot is outside the board boundaries
     */
    public void shoot(int x, int y) throws InvalidPositionException, IndexOutOfBoundsException {
        if (x < 0 || x >= height || y < 0 || y >= width) {
            throw new IndexOutOfBoundsException("Shot is out of bounds.");
        }

        Cell cell = cells[x][y];

        if (cell.getCellState() != CellState.EMPTY) {
            System.out.println("Already shot here!");
            return;
        }

        if (cell.getisInBoatAttr()) {
            cell.setState(CellState.HIT);
            Boat b = cell.getBoat();
            b.getBoatCellsState().set(b.getIndexOfCellInBoat(x, y), CellState.HIT);
            System.out.println("Hit!");

            Boat boat = cell.getBoat();
            if (boat.areAllCellsHit()) {
                System.out.println("You sunk a boat!");
                listOfBoats.remove(boat);

                if (listOfBoats.isEmpty()) {
                    System.out.println("All boats sunk. Game over!");
                }
            }

        } else {
            cell.setState(CellState.MISS);
            System.out.println("Miss!");
        }
    }

    /**
     * Displays the board by printing each cell’s display string.
     */
    public void displayBoard() {
        for (int i = 0; i < this.height; i++) {
            for (int j = 0; j < this.width; j++) {
                System.out.print(this.cells[i][j].getCellString() + " ");
            }
            System.out.println();
        }
    }

    /**
     * Displays the state of each cell on the board.
     * <p>
     * Useful for debugging and verifying boat positions.
     * </p>
     */
    public void displayBoardCellsState() {
        for (int i = 0; i < this.height; i++) {
            for (int j = 0; j < this.width; j++) {
                System.out.print(this.cells[i][j].getCellState() + "   ");
            }
            System.out.println();
        }
    }

    /**
     * Updates the string representation of each cell based on its current state.
     * <ul>
     *   <li>{@code .} for empty</li>
     *   <li>{@code *} for miss</li>
     *   <li>{@code ~} for hit</li>
     * </ul>
     */
    public void setCellsStrings() {
        for (int i = 0; i < this.height; i++) {
            for (int j = 0; j < this.width; j++) {
                switch (cells[i][j].getCellState()) {
                    case MISS:
                        cells[i][j].setCellString("*");
                        break;
                    case HIT:
                        cells[i][j].setCellString("~");
                        break;
                    case EMPTY:
                        cells[i][j].setCellString(".");
                        break;
                    default:
                        System.out.println("Unexpected cell state");
                        break;
                }
            }
        }
    }
}
