package app;

import source.station.Station;
import source.bike.*;
import source.accessory.*;
import source.client.Client;
import source.control.ControlCenter;

public class SimulationMain {
    public static void main(String[] args) {

        ControlCenter center = ControlCenter.getInstance();

        Station s1 = new Station("S1", 5);
        Station s2 = new Station("S2", 5);

        center.registerStation(s1);
        center.registerStation(s2);

        // On met plus de vélos sur S1
        s1.addBike(new ClassicBike("A1"));
        s1.addBike(new ClassicBike("A2"));
        s1.addBike(new ElectricBike("A3"));

        s2.addBike(new ClassicBike("B1"));

        Client c = new Client("Alice", 50);

        System.out.println("=== Début simulation ===");
        for (int t = 0; t < 5; t++) {
            System.out.println("\n--- Intervalle t = " + t + " ---");

            // Une tentative de location à S1
            s1.rentRandomBikeTo(c);

            // Centre de contrôle : vol + redistribution si besoin
            center.tick();

            System.out.println("S1 : " + s1.getBikeCount() + " vélos");
            System.out.println("S2 : " + s2.getBikeCount() + " vélos");
        }
        System.out.println("\n=== Fin simulation ===");
    }
}
