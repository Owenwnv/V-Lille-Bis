package source.strategy;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import java.util.ArrayList;
import java.util.List;
import source.station.Station;
import source.bike.ClassicBike;

public class SimpleRedistributionStrategyTest {

    private SimpleRedistributionStrategy strategy;
    private List<Station> stations;

    @Before
    public void setUp() {
        strategy = new SimpleRedistributionStrategy();
        stations = new ArrayList<>();
    }

    @Test
    public void testRedistributeSuccessful() {
        Station s1 = new Station("S1", 5);
        Station s2 = new Station("S2", 5);
        
        s1.addBike(new ClassicBike("V1"));
        s1.addBike(new ClassicBike("V2"));

        stations.add(s1);
        stations.add(s2);

        strategy.redistribute(stations);

        assertEquals(1, s1.getBikeCount());
        assertEquals(1, s2.getBikeCount());
    }

    @Test
    public void testRedistributeWithNoAvailableBike() {
        Station s1 = new Station("S1", 5);
        Station s2 = new Station("S2", 5);
        
        ClassicBike b1 = new ClassicBike("V1");
        b1.onStolen();
        s1.addBike(b1);

        stations.add(s1);
        stations.add(s2);

        strategy.redistribute(stations);

        assertEquals(1, s1.getBikeCount());
        assertEquals(0, s2.getBikeCount());
    }

    @Test
    public void testRedistributeSingleStation() {
        Station s1 = new Station("S1", 5);
        s1.addBike(new ClassicBike("V1"));
        stations.add(s1);

        strategy.redistribute(stations);
        assertEquals(1, s1.getBikeCount());
    }
}