import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testing suite for the oil tank class
 *
 * @author Loïck Sansen
 */
public class OilTankTest {

// =================================================================================
// Constructor Tests
// =================================================================================

    @Test
    public void testDefaultConstructor(){
        OilTank tank = new OilTank();
        assertEquals(5000, tank.getCapacity());
        assertEquals(0, tank.getContent());
    }

    @Test
    public void testConstructorWithCapacity(){
        OilTank tank = new OilTank(1000);
        assertEquals(1000, tank.getCapacity());
        assertEquals(0, tank.getContent());
    }

    @Test
    public void testConstructorWithCapacityAndContent(){
        OilTank tank = new OilTank(1000, 500);
        assertEquals(1000, tank.getCapacity());
        assertEquals(500, tank.getContent());
    }

// =================================================================================
// Add / Remove Tests
// =================================================================================

    @Test
    public void testAddContents(){
        OilTank tank = new OilTank(1000, 500);
        tank.add(200);
        assertEquals(700, tank.getContent());
    }

    @Test
    public void testAddNegativeContents(){
        OilTank tank = new OilTank(1000, 500);
        tank.add(-200);
        assertEquals(300, tank.getContent());
    }

    @Test
    public void testOverflowContent(){
        OilTank tank = new OilTank(1000, 500);
        tank.add(700);
        assertEquals(1000, tank.getContent());
    }

    @Test
    public void testRemoveContents(){
        OilTank tank = new OilTank(1000, 500);
        tank.remove(200);
        assertEquals(300, tank.getContent());
    }

    @Test
    public void testRemoveNegativeContent(){
        OilTank tank = new OilTank(1000, 500);
        tank.remove(-300);
        assertEquals(800, tank.getContent());
    }

    @Test
    public void testUnderflowContent(){
        OilTank tank = new OilTank(1000, 500);
        tank.remove(700);
        assertEquals(0, tank.getContent());
    }

    @Test
    public void testFillToCapacity(){
        OilTank tank = new OilTank(1000, 500);
        tank.fillToCapacity();
        assertEquals(1000, tank.getContent());
    }

    @Test
    public void testRemoveAll(){
        OilTank tank = new OilTank(1000, 500);
        tank.removeAll();
        assertEquals(0, tank.getContent());
    }

// =================================================================================
// Transfer Tests
// =================================================================================

    @Test
    public void testTransfer(){
        OilTank tank1 = new OilTank(1000, 500);
        OilTank tank2 = new OilTank(1300, 300);
        tank1.transfer(tank2);
        assertEquals(800, tank2.getContent());
        assertEquals(0, tank1.getContent());
    }

    @Test
    public void testTransferMoreThanAllowed(){
        OilTank tank1 = new OilTank(1000, 900);
        OilTank tank2 = new OilTank(500, 300);
        tank1.transfer(tank2);
        assertEquals(500, tank2.getContent());
        assertEquals(700, tank1.getContent());
    }

    @Test
    public void testTransferToNull(){
        OilTank tank = new OilTank(1000, 500);
        tank.transfer(null);
        assertEquals(500, tank.getContent());
    }

// =================================================================================
// isFullerThan Tests
// =================================================================================

    @Test
    public void testIsFullerThan(){
        OilTank tank1 = new OilTank(1000, 900);
        OilTank tank2 = new OilTank(500, 300);
        assertTrue(tank1.isFullerThan(tank2));
    }

    @Test
    public void testIsFullerThanEqual(){ // equal fill percentage should return false
        OilTank tank1 = new OilTank(1000, 500);
        OilTank tank2 = new OilTank(500, 250);
        assertFalse(tank1.isFullerThan(tank2));
    }

    @Test
    public void testIsFullerThanNull(){
        OilTank tank1 = new OilTank(1000, 500);
        assertFalse(tank1.isFullerThan(null));
    }

// =================================================================================
// largestNonFilledCapacity Tests
// =================================================================================

    @Test
    public void testLargestNonFilledCapacity(){
        OilTank tank1 = new OilTank(1000, 900); // free=100
        OilTank tank2 = new OilTank(500, 300);  // free=200
        OilTank tank3 = new OilTank(700, 300);  // free=400
        assertSame(tank3, OilTank.largestNonFilledCapacity(tank1, tank2, tank3));
    }

    @Test
    public void testLargestNonFilledCapacityEqualFreeSpace(){
        OilTank tank1 = new OilTank(700, 300); // free=400
        OilTank tank2 = new OilTank(700, 300); // free=400
        OilTank tank3 = new OilTank(700, 300); // free=400
        assertNull(OilTank.largestNonFilledCapacity(tank1, tank2, tank3));
    }

    @Test
    public void testLargestNonFilledCapacityWithNull(){
        OilTank tank1 = new OilTank(1000, 900);
        OilTank tank2 = new OilTank(500, 300);
        assertNull(OilTank.largestNonFilledCapacity(tank1, null, tank2));
    }

// =================================================================================
// describeOilTank Tests
// =================================================================================

    @Test
    public void testDescribeOilTank(){
        OilTank tank = new OilTank(700, 300);
        String expected = "OilTank[capacity=700, content=300]\nCapacity: 700\nContent: 300";
        assertEquals(expected, OilTank.describeOilTank(tank));
    }

    @Test
    public void testDescribeNullTank(){
        assertEquals("", OilTank.describeOilTank(null));
    }

// =================================================================================
// isEqualTo Tests
// =================================================================================

    @Test
    public void testIsEqualTo(){
        OilTank tank1 = new OilTank(700, 300);
        OilTank tank2 = new OilTank(700, 300);
        assertTrue(tank1.isEqualTo(tank2));
    }

    @Test
    public void testIsEqualToDifferent(){
        OilTank tank1 = new OilTank(700, 300);
        OilTank tank2 = new OilTank(700, 400);
        assertFalse(tank1.isEqualTo(tank2));
    }

    @Test
    public void testIsEqualToNull(){
        OilTank tank = new OilTank(700, 300);
        assertFalse(tank.isEqualTo(null));
    }

// =================================================================================
// createCopy Tests
// =================================================================================

    @Test
    public void testCreateCopy(){
        OilTank tank = new OilTank(700, 300);
        OilTank copy = OilTank.createCopy(tank);
        assertEquals(700, copy.getCapacity());
        assertEquals(300, copy.getContent());
        assertNotSame(tank, copy);
    }

    @Test
    public void testCreateCopyNullTank(){
        assertNull(OilTank.createCopy(null));
    }

}
