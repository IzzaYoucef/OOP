package battleship;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import battleship.util.CellState;
import battleship.util.Direction;

public class BoardTest {



    @Test
    void testBoardInitialization() { 
        Board board = new Board(5 , 5)  ;
        assertEquals(5, board.getHeight());
        assertEquals(5, board.getWidth());
        assertEquals(0, board.getNumberOfBoats());

        // Vérifie que toutes les cellules sont vides
        for (int i = 0; i < board.getHeight(); i++) {
            for (int j = 0; j < board.getWidth(); j++) {
                assertEquals(CellState.EMPTY, board.getCell(i, j).getCellState());
            }
        }
    }

    @Test
    void testAddBoatHorizontally() throws InvalidPositionException {
        Boat boat = new Boat(2, 1, 3, Direction.HORIZONTAL); // ligne 2, colonne 1, longueur 3
        board.addBoat(boat);

        assertEquals(1, board.getNumberOfBoats());
        assertTrue(board.getCell(2, 1).getisInBoatAttr());
        assertTrue(board.getCell(2, 2).getisInBoatAttr());
        assertTrue(board.getCell(2, 3).getisInBoatAttr());
    }

    @Test
    void testAddBoatVertically() throws InvalidPositionException {
        Boat boat = new Boat(0, 0, 4, Direction.VERTICAL);
        board.addBoat(boat);

        assertEquals(1, board.getNumberOfBoats());
        assertTrue(board.getCell(0, 0).getisInBoatAttr());
        assertTrue(board.getCell(1, 0).getisInBoatAttr());
        assertTrue(board.getCell(2, 0).getisInBoatAttr());
        assertTrue(board.getCell(3, 0).getisInBoatAttr());
    }

    @Test
    void testAddBoatOutOfBoundsThrowsException() {
        Boat boat = new Boat(4, 3, 3, Direction.HORIZONTAL); // Dépasse à droite
        assertThrows(InvalidPositionException.class, () -> board.addBoat(boat));
    }

    @Test
    void testAddBoatOverlapThrowsException() throws InvalidPositionException {
        Boat boat1 = new Boat(1, 1, 3, Direction.HORIZONTAL);
        Boat boat2 = new Boat(1, 2, 3, Direction.HORIZONTAL); // chevauche boat1

        board.addBoat(boat1);
        assertThrows(InvalidPositionException.class, () -> board.addBoat(boat2));
    }

    @Test
    void testShootMiss() throws InvalidPositionException {
        Boat boat = new Boat(0, 0, 2, Direction.HORIZONTAL);
        board.addBoat(boat);

        board.shoot(4, 4);
        assertEquals(CellState.MISS, board.getCell(4, 4).getCellState());
    }

    @Test
    void testShootHit() throws InvalidPositionException {
        Boat boat = new Boat(1, 1, 2, Direction.HORIZONTAL);
        board.addBoat(boat);

        board.shoot(1, 1);
        assertEquals(CellState.HIT, board.getCell(1, 1).getCellState());
    }

    @Test
    void testShootOutOfBoundsThrowsException() {
        assertThrows(IndexOutOfBoundsException.class, () -> board.shoot(10, 10));
    }

    @Test
    void testShootSameCellTwice() throws InvalidPositionException {
        Boat boat = new Boat(1, 1, 2, Direction.HORIZONTAL);
        board.addBoat(boat);

        board.shoot(1, 1);
        CellState first = board.getCell(1, 1).getCellState();

        board.shoot(1, 1);
        CellState second = board.getCell(1, 1).getCellState();

        assertEquals(first, second);
    }

    @Test
    void testAllBoatsSunkRemovesFromList() throws InvalidPositionException {
        Boat boat = new Boat(0, 0, 1, Direction.HORIZONTAL);
        board.addBoat(boat);

        board.shoot(0, 0);
        assertEquals(0, board.getNumberOfBoats(), "All boats should be removed when sunk");
    }
}
