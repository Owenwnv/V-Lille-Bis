package source.station;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import source.rentable.Rentable;
import source.client.Client;

public class StationTest {

    private Station station;
    private RentableStub mockBike;

    private class RentableStub implements Rentable {
        private boolean rented = false;
        private boolean stolen = false;
        public String getId() { return "V1"; }
        public String getDescription() { return "VeloTest"; }
        public double getPrice() { return 2.0; }
        public boolean isRented() { return rented; }
        public void setRented(boolean r) { this.rented = r; }
        public boolean isAvailableForRent() { return !rented && !stolen; }
        public void onRented() {}
        public void onStolen() { this.stolen = true; }
        public void onTimeIntervalPassed() {}
    }

    @Before
    public void setUp() {
        station = new Station("S1", 2);
        mockBike = new RentableStub();
    }

    @Test
    public void testAddBike() {
        assertTrue(station.addBike(mockBike));
        assertEquals(1, station.getBikeCount());
    }

    @Test
    public void testStationFull() {
        station.addBike(new RentableStub());
        station.addBike(new RentableStub());
        assertFalse(station.addBike(new RentableStub()));
    }

    @Test
    public void testRentBikeSuccess() {
        station.addBike(mockBike);
        Client client = new Client("C1", 10.0);
        assertTrue(station.rentRandomBikeTo(client));
        assertEquals(8.0, client.getMoney(), 0.001);
        assertEquals(0, station.getBikeCount());
    }

    @Test
    public void testRentBikeNoMoney() {
        station.addBike(mockBike);
        Client client = new Client("C1", 1.0);
        assertFalse(station.rentRandomBikeTo(client));
        assertEquals(1, station.getBikeCount());
    }

    @Test
    public void testTickVol() {
        station.addBike(mockBike);
        station.tick(); // intervalsWithOneBike = 1
        assertEquals(1, station.getBikeCount());
        station.tick(); // intervalsWithOneBike = 2 -> Vol
        assertEquals(0, station.getBikeCount());
    }
}