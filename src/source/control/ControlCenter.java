package source.control;

import java.util.*;
import source.station.*;
import source.rentable.Rentable;
import source.strategy.*;

public class ControlCenter implements StationObserver {

    private static ControlCenter instance;

    public static ControlCenter getInstance(){
        if (instance == null) {
            instance = new ControlCenter();
        }
        return instance;
    }

    private final List<Station> stations = new ArrayList<>();
    private final Map<Station, Integer> emptyStreak = new HashMap<>();
    private final Map<Station, Integer> fullStreak  = new HashMap<>();

    private RedistributionStrategy strategy = new SimpleRedistributionStrategy();

    private ControlCenter() {
    }

    public void registerStation(Station station) {
        if (station == null) return;
        stations.add(station);
        emptyStreak.put(station, 0);
        fullStreak.put(station, 0);

        station.addObserver(this);
    }

    public void setStrategy(RedistributionStrategy strategy) {
        if (strategy != null) {
            this.strategy = strategy;
        }
}