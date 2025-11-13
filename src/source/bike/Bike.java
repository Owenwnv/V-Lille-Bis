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

    /**
     * Construit un nouveau vélo avec ses attributs.
     * @param id L'identifiant du vélo.
     */

    public Bike(String id) {
        this.id = id;
    }

    protected abstract double baseRatePerMinute();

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
    public double calculateCost(int durationMinutes){
        return durationMinutes * baseRatePerMinute();
    }

    public String getStatus(){
        if (rented){
            return "RENTED";
        }
        return "AVAILABLE";
    }
}