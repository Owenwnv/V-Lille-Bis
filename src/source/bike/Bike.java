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
    private boolean rented;
    private final double basePrice;

    /**
     * Construit un nouveau vélo avec ses attributs.
     * @param id L'identifiant du vélo.
     */

    protected Bike(String id, double basePrice) {
        this.id = id;
        this.basePrice = basePrice;
        this.rented = false;
    }
    @Override
    public String getId(){
        return id; 
    }

    @Override
    public boolean isRented(){
        return rented;
    }

    @Override
    public void setRented(boolean rented){
        this.rented = rented;
    }

    @Override
    public double getPrice() {
        return basePrice;
    }
}