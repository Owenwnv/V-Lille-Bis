package source.strategy;

import java.util.List;

import source.station.Station;
import source.rentable.Rentable;

public class SimpleRedistributionStrategy implements RedistributionStrategy {

    @Override
    public void redistribute(List<Station> stations) {
        if (stations == null || stations.size() < 2) {
            return;
        }

        Station fullest = stations.get(0);
        Station emptiest = stations.get(0);

    }
}
