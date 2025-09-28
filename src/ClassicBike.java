import java.util.List;

/**
 * Représente un vélo classique.
 * Cette classe définit le type du vélo et doit implémenter la méthode de calcul du tarif.
 */

public class ClassicBike extends Bike {

    /**
     * Construit un vélo Classique.
     * @param id L'identifiant du vélo.
     * @param accessories La liste des accessoires.
     */

    public ClassicBike(String id, List<String> accessories) {
        super(id, "Classic", accessories);
    }

    /**
     * Calcule le coût de base de la location du vélo classique en fonction de la durée.
     * @param durationMinutes La durée totale de la location en minutes.
     * @return Le coût de base de la location.
     */

    @Override
    public double calculateBaseCost(int durationMinutes) {
        //On ne nous donne pas le calcul ??
        return 0.0;
    }
}
