package app;

import java.util.Arrays;
import java.util.List;

import source.station.Station;
import source.client.Client;
import source.rentable.Rentable;
import source.bike.Bike;
import source.bike.BikeState;
import source.bike.ClassicBike;
import source.bike.ElectricBike;
import source.accessory.Basket;
import source.accessory.LuggageRack;
import source.control.ControlCenter;
import source.strategy.SimpleRedistributionStrategy;

/** Point d'entrée qui teste les principaux aspects du système de vélos. */
public class Main {

    /**
     * Méthode principale qui illustre les différents scénarios du projet :
     * - création du système (centre, stations, stratégie)
     * - création de vélos et d'accessoires (Decorator)
     * - location avec contrôle de l'argent du client
     * - vélo qui devient cassé puis réparé
     * - détection de vol après deux intervalles
     * - redistribution avec une stratégie simple (Strategy).
     */
    public static void main(String[] args) {

        System.out.println("=== DEMO COMPLETE DU SYSTEME DE VELOS ===\n");

        // ============================================================
        // SCENARIO 1 : Mise en place du système (centre + stations)
        // ============================================================
        System.out.println("SCENARIO 1 : Mise en place du centre de contrôle et des stations");
        System.out.println("-> On crée le centre de contrôle, deux stations et on configure la stratégie de redistribution.\n");

        ControlCenter center = ControlCenter.getInstance();
        Station s1 = new Station("S1", 5);
        Station s2 = new Station("S2", 5);

        // Le centre connaît les stations et s'y abonne en tant qu'observateur (Observer)
        center.registerStation(s1);
        center.registerStation(s2);

        // On choisit une stratégie simple de redistribution (Strategy)
        center.setStrategy(new SimpleRedistributionStrategy());

        // ============================================================
        // SCENARIO 2 : Création de vélos et d'accessoires (Decorator)
        // ============================================================
        System.out.println("SCENARIO 2 : Création de vélos et ajout d'accessoires (pattern Decorator)");
        System.out.println("-> On crée des vélos classiques et électriques, avec et sans accessoires.");
        System.out.println("-> On affiche leur description et leur prix pour vérifier le décorateur.\n");

        Rentable simpleClassic = new ClassicBike("C1");
        Rentable classicWithBasket = new Basket(new ClassicBike("C2"));
        Rentable electricWithRack = new LuggageRack(new ElectricBike("E1"));
        Rentable electricFull = new Basket(new LuggageRack(new ElectricBike("E2")));

        System.out.println("Prix et descriptions des vélos :");
        System.out.println(" - " + simpleClassic.getDescription() + " : " + simpleClassic.getPrice() + " EUR");
        System.out.println(" - " + classicWithBasket.getDescription() + " : " + classicWithBasket.getPrice() + " EUR");
        System.out.println(" - " + electricWithRack.getDescription() + " : " + electricWithRack.getPrice() + " EUR");
        System.out.println(" - " + electricFull.getDescription() + " : " + electricFull.getPrice() + " EUR\n");

        // On répartit ces vélos dans les stations
        s1.addBike(simpleClassic);
        s1.addBike(classicWithBasket);
        s1.addBike(electricWithRack);
        s2.addBike(electricFull);

        System.out.println("S1 contient " + s1.getBikeCount() + " vélos.");
        System.out.println("S2 contient " + s2.getBikeCount() + " vélos.\n");

        // ============================================================
        // SCENARIO 3 : Location et contrôle de l'argent du client
        // ============================================================
        System.out.println("SCENARIO 3 : Location avec contrôle de l'argent du client");
        System.out.println("-> On teste un client trop pauvre qui ne peut pas louer, puis un client riche qui réussit.\n");

        Client pauvre = new Client("Pauvre", 1.0);
        Client riche = new Client("Riche", 50.0);

        System.out.println("=== Tentative de location avec un client sans assez d'argent ===");
        s1.rentRandomBikeTo(pauvre);   // doit échouer

        System.out.println("\n=== Tentative de location avec un client riche ===");
        s1.rentRandomBikeTo(riche);    // doit réussir
        System.out.println("Argent restant pour Riche : " + riche.getMoney() + " EUR");
        System.out.println("S1 contient maintenant " + s1.getBikeCount() + " vélos.\n");

        // ============================================================
        // SCENARIO 4 : Vélo qui devient cassé puis réparé
        // ============================================================
        System.out.println("SCENARIO 4 : Vélo qui devient cassé après plusieurs locations puis est réparé");
        System.out.println("-> On loue plusieurs fois le même vélo pour atteindre le seuil de casse.");
        System.out.println("-> On vérifie que son état passe à BROKEN, puis qu'un réparateur le remet en service.\n");

        Station sCass = new Station("SCASS", 1);
        Bike veloFragile = new ClassicBike("T1");
        sCass.addBike(veloFragile);
        Client bob = new Client("Bob", 100.0);

        // 3 locations : le vélo devient cassé
        for (int i = 1; i <= 3; i++) {
            System.out.println("Location n°" + i);
            sCass.rentRandomBikeTo(bob);
            System.out.println("État du vélo après location " + i + " : " + veloFragile.getState());
            // On remet le même vélo dans la station pour la prochaine location
            sCass.addBike(veloFragile);
            System.out.println();
        }

        System.out.println("État final du vélo T1 après 3 locations : " + veloFragile.getState());
        if (veloFragile.getState() == BikeState.BROKEN) {
            System.out.println("=> Le vélo est bien cassé après plusieurs locations.\n");
        }

        System.out.println("Tentative de relouer un vélo cassé :");
        sCass.rentRandomBikeTo(bob);
        System.out.println();

        // Maintenant on montre la réparation sur un intervalle de temps
        System.out.println("On laisse passer un intervalle de temps pour que le réparateur intervienne...");
        sCass.tick(); // le vélo passe de BROKEN à UNDER_REPAIR
        System.out.println("État du vélo T1 après 1 intervalle : " + veloFragile.getState());
        System.out.println();

        System.out.println("On laisse passer un deuxième intervalle de temps pour terminer le contrôle...");
        sCass.tick(); // le vélo passe de UNDER_REPAIR à AVAILABLE
        System.out.println("État du vélo T1 après 2 intervalles : " + veloFragile.getState());
        System.out.println();

        System.out.println("Tentative de relouer le vélo après réparation :");
        sCass.rentRandomBikeTo(bob);
        System.out.println("État du vélo T1 après nouvelle location : " + veloFragile.getState());
        System.out.println();

        // ============================================================
        // SCENARIO 5 : Vol d'un vélo après deux intervalles
        // ============================================================
        System.out.println("SCENARIO 5 : Vol d'un vélo après deux intervalles avec un seul vélo dans la station");
        System.out.println("-> On laisse une station avec un seul vélo pendant deux 'ticks'.");
        System.out.println("-> On vérifie que le vélo est retiré de la station et marqué comme STOLEN.\n");

        Station sVol = new Station("SVOL", 2);
        Bike victim = new ClassicBike("V1");
        sVol.addBike(victim);
        center.registerStation(sVol);  // le centre surveille aussi cette station

        System.out.println("Intervalle 1 (un seul vélo dans la station)...");
        center.tick(); // tick du centre qui propage aux stations

        System.out.println("Intervalle 2 (toujours un seul vélo dans la station)...");
        center.tick(); // doit déclencher la logique de vol

        System.out.println("Nombre de vélos restants dans SVOL : " + sVol.getBikeCount());
        System.out.println("État du vélo V1 : " + victim.getState() + "\n");

        // ============================================================
        // SCENARIO 6 : Redistribution des vélos (Strategy)
        // ============================================================
        System.out.println("SCENARIO 6 : Redistribution des vélos entre deux stations");
        System.out.println("-> On crée deux stations déséquilibrées en nombre de vélos.");
        System.out.println("-> On applique la SimpleRedistributionStrategy pour rééquilibrer.\n");

        Station sA = new Station("SA", 5);
        Station sB = new Station("SB", 5);

        // sA pleine, sB presque vide
        sA.addBike(new ClassicBike("A1"));
        sA.addBike(new ClassicBike("A2"));
        sA.addBike(new ClassicBike("A3"));
        sA.addBike(new ClassicBike("A4"));
        sA.addBike(new ClassicBike("A5"));

        sB.addBike(new ClassicBike("B1"));

        List<Station> toRedistribute = Arrays.asList(sA, sB);

        System.out.println("Avant redistribution :");
        System.out.println("SA : " + sA.getBikeCount() + " vélos");
        System.out.println("SB : " + sB.getBikeCount() + " vélos\n");

        SimpleRedistributionStrategy simpleStrategy = new SimpleRedistributionStrategy();
        simpleStrategy.redistribute(toRedistribute);

        System.out.println("Après redistribution :");
        System.out.println("SA : " + sA.getBikeCount() + " vélos");
        System.out.println("SB : " + sB.getBikeCount() + " vélos\n");

        // ============================================================
        // FIN
        // ============================================================
        System.out.println("=== FIN DE DEMO ===");
    }
}
