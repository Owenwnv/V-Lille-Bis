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
}