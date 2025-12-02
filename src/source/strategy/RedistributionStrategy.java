package source.strategy;

import java.util.List;
import source.station.Station;

public interface RedistributionStrategy {
    
    /**
     * @param stations liste de toutes les stations connues.
     */
    void redistribute(List<Station> stations);
}
