package source.control;

import java.util.*;
import source.station.*;
import source.rentable.Rentable;
import source.strategy.*;

/**
 * Centre de contrôle global du réseau de stations.
 * <p>
 * Il suit l'état de chaque station, observe les événements (ajout / location
 * de vélos) et déclenche, si nécessaire, une stratégie de redistribution
 * lorsque certaines stations restent vides ou pleines plusieurs intervalles
 * de temps consécutifs.
 * <p>
 * Ce composant est implémenté comme un singleton.
 */
public class ControlCenter implements StationObserver {

    private static ControlCenter instance;

    /**
     * Retourne l'unique instance du centre de contrôle.
     *
     * @return l'instance unique de {@code ControlCenter}
     */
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

    /**
     * Enregistre une nouvelle station auprès du centre de contrôle.
     * <ul>
     *   <li>ajoute la station à la liste des stations connues ;</li>
     *   <li>initialise les compteurs internes (séquences de vide / plein) ;</li>
     *   <li>s'inscrit comme observateur de la station.</li>
     * </ul>
     *
     * @param station la station à enregistrer (ignorée si {@code null})
     */
    public void registerStation(Station station) {
        if (station == null) return;
        stations.add(station);
        emptyStreak.put(station, 0);
        fullStreak.put(station, 0);

        station.addObserver(this);
    }

    /**
     * Définit la stratégie utilisée pour redistribuer les vélos entre les stations
     * lorsque certaines restent trop longtemps vides ou pleines.
     *
     * @param strategy la stratégie de redistribution à utiliser ;
     *                 si {@code null}, l'appel est ignoré
     */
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

    /**
     * Callback appelé lorsqu'un vélo est ajouté dans une station observée.
     *
     * @param station la station concernée
     * @param bike    le vélo qui vient d'être ajouté
     */
    @Override
    public void onBikeAdded(Station station, Rentable bike) {
        System.out.println("[CONTROL] Vélo " + bike.getId() + " ajouté à la station " + station.getId());
    }

    /**
     * Callback appelé lorsqu'un vélo est loué depuis une station observée.
     *
     * @param station la station concernée
     * @param bike    le vélo qui vient d'être loué
     */
    @Override
    public void onBikeRented(Station station, Rentable bike) {
        System.out.println("[CONTROL] Vélo " + bike.getId() + " loué depuis la station " + station.getId());
    }
}
