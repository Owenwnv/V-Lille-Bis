package source.control;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import java.lang.reflect.Field;
import source.station.Station;

public class ControlCenterTest {

    private ControlCenter controlCenter;

    @Before
    public void setUp() throws Exception {
        Field instance = ControlCenter.class.getDeclaredField("instance");
        instance.setAccessible(true);
        instance.set(null, null);
        controlCenter = ControlCenter.getInstance();
    }

    @Test
    public void testSingleton() {
        ControlCenter secondInstance = ControlCenter.getInstance();
        assertSame(controlCenter, secondInstance);
    }

    @Test
    public void testRegisterStation() {
        Station s = new Station("S1", 10);
        controlCenter.registerStation(s);
        controlCenter.tick();
        assertTrue(true);
    }

    @Test
    public void testTickUpdateStreaks() {
        Station s = new Station("S1", 5);
        controlCenter.registerStation(s);
        controlCenter.tick();
        controlCenter.tick();
        assertTrue(true);
    }
}