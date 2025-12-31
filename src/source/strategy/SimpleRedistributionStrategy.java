package source.strategy;

import java.util.List;

import source.station.Station;
import source.rentable.Rentable;

/**
 * Implémentation simple de {@link RedistributionStrategy}.
 * <p>
 * À chaque appel, si au moins deux stations existent, cette stratégie cherche
 * la station la plus pleine et la station la plus vide, puis tente de déplacer
 * un seul vélo encore louable de la première vers la seconde.
 */
public class SimpleRedistributionStrategy implements RedistributionStrategy {

    /**
     * Déplace au plus un vélo disponible de la station la plus pleine
     * vers la station la plus vide.
     * <p>
     * Si la liste est {@code null}, contient moins de deux stations, ou si
     * aucun vélo déplaçable n'est trouvé, aucune modification n'est effectuée.
     *
     * @param stations liste de toutes les stations connues du réseau
     */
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