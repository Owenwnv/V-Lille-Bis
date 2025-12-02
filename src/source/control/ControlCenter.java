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

    /**
     * Appelé à chaque 'intervalle de temps'.
     * - demande à chaque station de faire son tick (vol)
     * - met à jour les compteurs vide/plein
     * - si nécessaire, appelle la strategy de redistribution
     */
    public void tick() {
        for (Station s : stations) {
            s.tick();
        }

        boolean needRedistribution = false;

        for (Station s : stations) {
            int count = s.getBikeCount();
            if (count == 0) {
                int current = emptyStreak.getOrDefault(s, 0) + 1;
                emptyStreak.put(s, current);
                if (current >= 2) {
                    needRedistribution = true;
                }
            } else {
                emptyStreak.put(s, 0);
            }

            if (count == s.getCapacity()) {
                int current = fullStreak.getOrDefault(s, 0) + 1;
                fullStreak.put(s, current);
                if (current >= 2) {
                    needRedistribution = true;
                }
            } else {
                fullStreak.put(s, 0);
            }
        }

        if (needRedistribution && strategy != null) {
            strategy.redistribute(stations);
        }
    }

    @Override
    public void onBikeAdded(Station station, Rentable bike) {
        System.out.println("[CONTROL] Vélo " + bike.getId() + " ajouté à la station " + station.getId());
    }

    @Override
    public void onBikeRented(Station station, Rentable bike) {
        System.out.println("[CONTROL] Vélo " + bike.getId() + " loué depuis la station " + station.getId());
    }
}
