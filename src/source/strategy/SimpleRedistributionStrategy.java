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

        Station fullest = null;
        Station emptiest = null;

        for (Station s : stations) {
            if (fullest == null || s.getBikeCount() > fullest.getBikeCount()) {
                fullest = s;
            }
            if (emptiest == null || s.getBikeCount() < emptiest.getBikeCount()) {
                emptiest = s;
            }
        }

        if (fullest == null || emptiest == null || fullest == emptiest) {
            return;
        }
        
        Rentable toMove = fullest.removeOneAvailableBike();
        if (toMove == null) {
            System.out.println("REDISTRIBUTION : aucun vélo déplaçable depuis " + fullest.getId());
            return;
        }

        emptiest.addBike(toMove);
        System.out.println("REDISTRIBUTION Vélo " + toMove.getId()
                + " déplacé de " + fullest.getId() + " vers " + emptiest.getId());
    }
}