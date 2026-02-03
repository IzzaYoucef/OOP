package battleship;

import battleship.util.CellState;
import battleship.util.Direction;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.platform.console.shadow.picocli.CommandLine.Help.TextTable.Cell;

import static org.junit.jupiter.api.Assertions.*;

public class CellTest {

   
    @Test
    void testInitialState() { 
        Cell cell = new Cell(2, 3) ;
        assertEquals(2, cell.getX());
        assertEquals(3, cell.getY());
        assertEquals(CellState.EMPTY, cell.getCellState());
        assertFalse(cell.getisInBoatAttr());
        assertNull(cell.getBoat());
        assertNull(cell.getCellString());
    }

    @Test
    void testSetAndGetCellState() {
        cell.setState(CellState.HIT);
        assertEquals(CellState.HIT, cell.getCellState());

        cell.setState(CellState.MISS);
        assertEquals(CellState.MISS, cell.getCellState());
    }

    @Test
    void testSetAndGetCellString() {
        cell.setCellString("~");
        assertEquals("~", cell.getCellString());

        cell.setCellString("*");
        assertEquals("*", cell.getCellString());
    }

    @Test
    void testSetAndGetBoat() {
        Boat boat = new Boat(1, 1, 3, Direction.HORIZONTAL);
        cell.setBoat(boat);
        assertEquals(boat, cell.getBoat());
    }

    @Test
    void testSetIsInBoatAttrTogglesState() {
        assertFalse(cell.getisInBoatAttr());
        cell.setIsInBoatAttr();
        assertTrue(cell.getisInBoatAttr());
        cell.setIsInBoatAttr();
        assertFalse(cell.getisInBoatAttr());
    }

    @Test
    void testHasBoat() {
        assertFalse(cell.hasBoat());
        cell.setIsInBoatAttr();
        assertTrue(cell.hasBoat());
    }

    @Test
    void testToStringFormat() {
        String str = cell.toString();
        assertTrue(str.contains("2"));
        assertTrue(str.contains("3"));
        assertTrue(str.contains("EMPTY"));
    }
}
