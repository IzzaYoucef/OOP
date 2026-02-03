package battleship;

import battleship.util.CellState;
import battleship.util.Direction;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class BoatTest {

        Boat horizontalBoat = new Boat(2, 1, 3, Direction.HORIZONTAL); // ligne 2, colonnes 1–3
        Boat verticalBoat = new Boat(0, 4, 4, Direction.VERTICAL);     // colonne 4, lignes 0–3

    @Test
    void testConstructorInitialization() {
        assertEquals(2, horizontalBoat.getRowStart());
        assertEquals(1, horizontalBoat.getColStart());
        assertEquals(3, horizontalBoat.getLength());
        assertEquals(Direction.HORIZONTAL, horizontalBoat.getDirection());
        assertFalse(horizontalBoat.isTheBoatSuncked(), "Boat should not be sunk at creation");
    }

    @Test
    void testBoatCellsStateInitializedToEmpty() {
        ArrayList<CellState> states = horizontalBoat.getBoatCellsState();
        assertEquals(3, states.size());
        for (CellState s : states) {
            assertEquals(CellState.EMPTY, s, "Each cell should start as EMPTY");
        }
    }

    @Test
    void testGetIndexOfCellInBoatHorizontal() {
        assertEquals(0, horizontalBoat.getIndexOfCellInBoat(2, 1));
        assertEquals(1, horizontalBoat.getIndexOfCellInBoat(2, 2));
        assertEquals(2, horizontalBoat.getIndexOfCellInBoat(2, 3));

        // Cas hors du bateau
        assertEquals(-1, horizontalBoat.getIndexOfCellInBoat(2, 4));
        assertEquals(-1, horizontalBoat.getIndexOfCellInBoat(3, 1));
    }

    @Test
    void testGetIndexOfCellInBoatVertical() {
        assertEquals(0, verticalBoat.getIndexOfCellInBoat(0, 4));
        assertEquals(1, verticalBoat.getIndexOfCellInBoat(1, 4));
        assertEquals(2, verticalBoat.getIndexOfCellInBoat(2, 4));
        assertEquals(3, verticalBoat.getIndexOfCellInBoat(3, 4));

        // Cas hors du bateau
        assertEquals(-1, verticalBoat.getIndexOfCellInBoat(4, 4));
        assertEquals(-1, verticalBoat.getIndexOfCellInBoat(0, 3));
    }

    @Test
    void testAreAllCellsHitTrueWhenAllHit() {
        for (int i = 0; i < horizontalBoat.getLength(); i++) {
            horizontalBoat.getBoatCellsState().set(i, CellState.HIT);
        }
        assertTrue(horizontalBoat.areAllCellsHit(), "Boat should be fully hit");
    }

    @Test
    void testAreAllCellsHitFalseWhenNotAllHit() {
        horizontalBoat.getBoatCellsState().set(0, CellState.HIT);
        horizontalBoat.getBoatCellsState().set(1, CellState.MISS);
        horizontalBoat.getBoatCellsState().set(2, CellState.EMPTY);
        assertFalse(horizontalBoat.areAllCellsHit(), "Boat should not be fully hit");
    }

    @Test
    void testSetAndCheckSunked() {
        assertFalse(verticalBoat.isTheBoatSuncked());
        verticalBoat.setSuncked();
        assertTrue(verticalBoat.isTheBoatSuncked());
    }

    @Test
    void testBoatLengthMatchesCellsList() {
        assertEquals(horizontalBoat.getLength(), horizontalBoat.getBoatCellsState().size());
        assertEquals(verticalBoat.getLength(), verticalBoat.getBoatCellsState().size());
    }
}
