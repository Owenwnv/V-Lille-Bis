package source;

import org.junit.runner.JUnitCore;
import org.junit.runner.Result;
import org.junit.runner.notification.Failure;
import source.accessory.BasketTest;
import source.accessory.LuggageRackTest;
import source.bike.ClassicBikeTest;
import source.bike.ElectricBikeTest;
import source.client.ClientTest;
import source.control.ControlCenterTest;
import source.station.StationTest;
import source.strategy.SimpleRedistributionStrategyTest;

public class AllTests {
    public static void main(String[] args) {
        Class[] testClasses = {
            BasketTest.class,
            LuggageRackTest.class,
            ClassicBikeTest.class,
            ElectricBikeTest.class,
            ClientTest.class,
            ControlCenterTest.class,
            StationTest.class,
            SimpleRedistributionStrategyTest.class
        };

        System.out.println("--- DÉMARRAGE DES TESTS UNITAIRES ---\n");
        int totalTests = 0;
        int totalFailures = 0;

        for (Class testClass : testClasses) {
            Result result = JUnitCore.runClasses(testClass);
            int count = result.getRunCount();
            int fails = result.getFailureCount();
            totalTests += count;
            totalFailures += fails;

            if (result.wasSuccessful()) {
                System.out.println("[ OK ] " + testClass.getSimpleName() + " (" + count + " tests)");
            } else {
                System.out.println("[FAIL] " + testClass.getSimpleName() + " (" + fails + " erreur(s) sur " + count + ")");
                for (Failure failure : result.getFailures()) {
                    System.out.println("    -> " + failure.toString());
                }
            }
        }

        System.out.println("\n--- RÉSUMÉ ---");
        System.out.println("Total : " + totalTests + " tests exécutés.");
        System.out.println("Succès : " + (totalTests - totalFailures));
        System.out.println("Échecs : " + totalFailures);
        
        if (totalFailures > 0) System.exit(1);
    }
}