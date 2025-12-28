package source.bike;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

import source.bike.BikeState;
import source.bike.ElectricBike;

public class ElectricBikeTest {

    private ElectricBike bike;

    @Before
    public void setUp() {
        bike = new ElectricBike("E1");
    }

    @Test
    public void testPriceAndDescription() {
        assertEquals(3.0, bike.getPrice(), 0.001);
        assertEquals("Electric Bike", bike.getDescription());
    }

    @Test
    public void testIsAvailableForRent() {
        assertTrue(bike.isAvailableForRent());
        bike.setRented(true);
        assertFalse(bike.isAvailableForRent());
    }

    @Test
    public void testCannotRentIfBroken() {
        bike.setState(BikeState.BROKEN);
        bike.setRented(true);
        assertEquals(BikeState.BROKEN, bike.getState());
        assertFalse(bike.isRented());
    }
}