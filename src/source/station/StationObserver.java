package source.station;

import source.rentable.Rentable;

public interface StationObserver {
    void onBikeAdded(Station station, Rentable bike);
    void onBikeRented(Station station, Rentable bike);
}
