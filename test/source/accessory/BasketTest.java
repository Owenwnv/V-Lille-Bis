package source.accessory;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import source.rentable.Rentable;

public class BasketTest {

    private Rentable mockRentable;
    private Basket basket;

    private class RentableStub implements Rentable {
        private boolean rented = false;
        public String getId() { return "V123"; }
        public String getDescription() { return "Velo"; }
        public double getPrice() { return 10.0; }
        public boolean isRented() { return rented; }
        public void setRented(boolean r) { this.rented = r; }
        public boolean isAvailableForRent() { return !rented; }
        public void onRented() {}
        public void onStolen() {}
        public void onTimeIntervalPassed() {}
    }

    @Before
    public void setUp() {
        mockRentable = new RentableStub();
        basket = new Basket(mockRentable);
    }

    @Test
    public void testGetPrice() {
        assertEquals(10.5, basket.getPrice(), 0.001);
    }

    @Test
    public void testGetDescription() {
        assertEquals("Velo + Basket", basket.getDescription());
    }

    @Test
    public void testDelegationMethods() {
        assertEquals("V123", basket.getId());
        assertFalse(basket.isRented());
        basket.setRented(true);
        assertTrue(basket.isRented());
    }
}