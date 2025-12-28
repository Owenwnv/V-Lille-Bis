package source.accessory;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import source.rentable.Rentable;

public class LuggageRackTest {

    private Rentable mockRentable;
    private LuggageRack luggageRack;

    private class RentableStub implements Rentable {
        public String getId() { return "V456"; }
        public String getDescription() { return "Velo"; }
        public double getPrice() { return 10.0; }
        public boolean isRented() { return false; }
        public void setRented(boolean r) {}
        public boolean isAvailableForRent() { return true; }
        public void onRented() {}
        public void onStolen() {}
        public void onTimeIntervalPassed() {}
    }

    @Before
    public void setUp() {
        mockRentable = new RentableStub();
        luggageRack = new LuggageRack(mockRentable);
    }

    @Test
    public void testGetPrice() {
        assertEquals(10.6, luggageRack.getPrice(), 0.001);
    }

    @Test
    public void testGetDescription() {
        assertEquals("Velo + Luggage Rack", luggageRack.getDescription());
    }

    @Test
    public void testRecursiveDecoration() {
        Basket doubleDecorator = new Basket(luggageRack);
        assertEquals(11.1, doubleDecorator.getPrice(), 0.001);
    }
}