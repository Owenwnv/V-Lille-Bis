package app;

import source.station.Station;
import source.client.Client;
import source.rentable.Rentable;
import source.bike.*;
import source.accessory.*;

public class Main {
    public static void main(String[] args) {

        Station s1 = new Station("S1", 10);

        Rentable c1 = new ClassicBike("C1");
        Rentable e1 = new ElectricBike("E1");

        Rentable c2 = new Basket(new ClassicBike("C2"));
        Rentable e2 = new LuggageRack(new ElectricBike("E2"));

        // --- Ajout des vélos à la station ---
        s1.addBike(c1);
        s1.addBike(e1);
        s1.addBike(c2);
        s1.addBike(e2);

        // --- Création des clients ---
        Client alice = new Client("Alice", 10.0);
        Client bob   = new Client("Bob",   3.5);

        // --- Affichage de l'état initial ---
        System.out.println("----- Avant location -----");
        System.out.println("Station " + s1.getId() + " a " + s1.getBikeCount() + " vélos.");
        System.out.println("Alice a " + alice.getMoney() + " €.");
        System.out.println("Bob a " + bob.getMoney() + " €.");

        // --- Tentatives de location ---
        System.out.println("\n----- Locations -----");
        s1.rentRandomBikeTo(alice);
        s1.rentRandomBikeTo(bob);

        // --- État final ---
        System.out.println("\n----- Après location -----");
        System.out.println("Station " + s1.getId() + " a " + s1.getBikeCount() + " vélos.");
        System.out.println("Alice a " + alice.getMoney() + " €.");
        System.out.println("Bob a " + bob.getMoney() + " €.");

        System.out.println("\n //TEST ÉTAT DES VÉLOS// ");

        Station s2 = new Station("S2", 10);

        Rentable trentable = new ClassicBike("T1");

        Bike velo1 = (Bike) trentable;

        Client Alice = new Client("test", 100);

        s2.addBike(trentable);

        for (int i = 1; i <= 3; i++) {
            System.out.println("\n Location n" + i);
            s2.rentRandomBikeTo(Alice);

            System.out.println("État du vélo après location " + i + " : " + velo1.getState());
            s2.addBike(trentable);
        }

        System.out.println("\nÉtat final du vélo T1 : " + velo1.getState());

        System.out.println("\nTentative de location d'un vélo cassé");
        s2.rentRandomBikeTo(Alice);
    }
}
