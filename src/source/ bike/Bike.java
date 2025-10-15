package source.bike;
import java.util.List;
import java.util.ArrayList;
import source.rentable.Rentable;
/**
 * Représente l'objet vélo.
 * Cette classe est abstraite et définit la structure de base commune à tous les types de vélos,
 * leur identifiant, leur type et leurs accessoires.
 * Les classes concrètes doivent hériter de celle-ci pour implémenter la logique des tarifs .
 */

public abstract class Bike implements Rentable {

    private final String id;
    private final List<String> accessories;
    private double price ;
    private boolean rented;

    /**
     * Construit un nouveau vélo avec ses attributs.
     * @param id L'identifiant du vélo.
     * @param type Le type du vélo.
     * @param accessories La liste des accessoires, peut être null.
     */

    public Bike(String id, String type, List<String> accessories, double price, boolean rented) {
        this.id = id;
        this.type = type;
        this.accessories = (accessories != null) ? accessories : new ArrayList<>();
        this.price = price;
        this.rented =  rented;
    
    }

    /**
     * Calcule le coût de base de la location du vélo en fonction de la durée.
     * Cette méthode est abstraite et doit être implémentée par les sous-classes
     * pour définir le tarif à chaque type de vélo.
     *
     * @param durationMinutes La durée de la location en minutes.
     * @return Le coût de base de la location.
     */

    public abstract double calculateBaseCost(int durationMinutes);

    /**
     * Vérifie si le vélo est loué.
     */
    public boolean isRented() {
        return rented;
    }

    /**
     * Change l'état de location du vélo.
     */
    public void setRented(boolean rented) {
        this.rented = rented;
    }

    /**
     * Retourne le numéro de série unique du vélo.
     * @return Le numéro de série.
     */

    public String getId() {
        return id;
    }

    /**
     * Retourne le type du vélo.
     * @return Le type.
     */

    public String getType() {
        return type;
    }

    /**
     * Retourne la liste des accessoires installés sur le vélo.
     * @return La liste des accessoires.
     */
    
    public List<String> getAccessories() {
        return accessories;
    }
}