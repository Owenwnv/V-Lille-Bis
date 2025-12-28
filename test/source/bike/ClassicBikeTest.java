package source.bike;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

import source.bike.BikeState;
import source.bike.ClassicBike;

public class ClassicBikeTest {

    private ClassicBike bike;

    @Before
    public void setUp() {
        bike = new ClassicBike("B1");
    }

    @Test
    public void testInitialState() {
        assertEquals(2.0, bike.getPrice(), 0.001);
        assertEquals(BikeState.AVAILABLE, bike.getState());
    }

    @Test
    public void testSetRented() {
        bike.setRented(true);
        assertEquals(BikeState.RENTED, bike.getState());
        assertTrue(bike.isRented());
        
        bike.setRented(false);
        assertEquals(BikeState.AVAILABLE, bike.getState());
        assertFalse(bike.isRented());
    }

    @Test
    public void testLifecycleToBroken() {
        bike.onRented();
        bike.onRented();
        bike.onRented();
        assertEquals(BikeState.BROKEN, bike.getState());
        assertFalse(bike.isAvailableForRent());
    }

    @Test
    public void testRepairCycle() {
        bike.setState(BikeState.BROKEN);
        bike.onTimeIntervalPassed();
        assertEquals(BikeState.UNDER_REPAIR, bike.getState());
        
        bike.onTimeIntervalPassed();
        assertEquals(BikeState.AVAILABLE, bike.getState());
        assertEquals(0, bike.getRentalCount());
    }

    @Test
    public void testOnStolen() {
        bike.onStolen();
        assertEquals(BikeState.STOLEN, bike.getState());
        bike.setRented(true);
        assertEquals(BikeState.STOLEN, bike.getState());
    }
}