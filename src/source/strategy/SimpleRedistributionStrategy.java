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

        for (Station s : stations) {
            if (s.getBikeCount() > fullest.getBikeCount()) {
                fullest = s;
            }
            if (s.getBikeCount() < emptiest.getBikeCount()) {
                emptiest = s;
            }
        }

        if (fullest == emptiest || fullest.getBikeCount() <= emptiest.getBikeCount()) {
            return;
        }

        Rentable moved = fullest.removeOneBike();
        if (moved != null) {
            emptiest.addBike(moved);
            System.out.println("REDISTRIBUTION Vélo " + moved.getId() + " déplacé de " + fullest.getId() + " vers " + emptiest.getId());
        }
    }
}
