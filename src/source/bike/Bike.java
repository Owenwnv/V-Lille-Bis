package source.bike;

import source.rentable.Rentable;
/**
 * Représente l'objet vélo.
 * Cette classe est abstraite et définit la structure de base commune à tous les types de vélos,
 * leur identifiant, leur type et leurs accessoires.
 * Les classes concrètes doivent hériter de celle-ci pour implémenter la logique des tarifs .
 */

public abstract class Bike implements Rentable {

    private final String id;
    private final double basePrice;

    private BikeState state = BikeState.AVAILABLE;

    private int rentalCount = 0;

    /**
     * Construit un nouveau vélo avec ses attributs.
     * @param id L'identifiant du vélo.
     * @param basePrice Le prix de base de la location pour ce vélo.
     */

    protected Bike(String id, double basePrice) {
        this.id = id;
        this.basePrice = basePrice;
    }

    @Override
    public String getId(){
        return id; 
    }

    @Override
    public boolean isRented(){
        return state == BikeState.RENTED;
    }

    @Override
    public void setRented(boolean rented){
        if (state == BikeState.BROKEN || state == BikeState.STOLEN || state == BikeState.UNDER_REPAIR) {
            return;
        }
        this.state = rented ? BikeState.RENTED : BikeState.AVAILABLE;
    }

    @Override
    public double getPrice() {
        return basePrice;
    }

    /**
     * Retourne l'état courant du vélo (disponible, loué, cassé, etc.).
     *
     * @return l'état du vélo
     */
    public BikeState getState() {
        return state;
    }

    /**
     * Modifie l'état courant du vélo.
     *
     * @param newState le nouvel état à appliquer
     */
    public void setState(BikeState newState) {
        this.state = newState;
    }

    /**
     * Retourne le nombre de locations effectuées depuis la dernière réparation.
     *
     * @return le compteur de locations du vélo
     */
    public int getRentalCount() {
        return rentalCount;
    }

    /**
     * Incrémente le compteur de locations et marque le vélo comme cassé
     * si le nombre maximal de locations autorisées est dépassé.
     */
    public void incrementRentalCount() {
        rentalCount++;
        if (rentalCount >= 3 && state != BikeState.STOLEN) {
            state = BikeState.BROKEN;
            System.out.println(">>> Le vélo " + id + " devient HS (cassé) !");
        }
    }

    /**
     * Indique si le vélo est disponible pour une nouvelle location.
     *
     * @return {@code true} si l'état du vélo est {@code AVAILABLE},
     *         {@code false} sinon
     */
    @Override
    public boolean isAvailableForRent() {
        return state == BikeState.AVAILABLE;
    }

    @Override
    public void onRented() {
        incrementRentalCount();
    }

    @Override
    public void onStolen() {
        this.state = BikeState.STOLEN;
    }

    /**
     * Réagit à l'écoulement d'un intervalle de temps :
     * <ul>
     *   <li>si le vélo est cassé, il passe en réparation ;</li>
     *   <li>si le vélo était en réparation, il redevient disponible
     *       et son compteur de locations est réinitialisé.</li>
     * </ul>
     */
    @Override
    public void onTimeIntervalPassed(){
        if(state == BikeState.BROKEN){
            state = BikeState.UNDER_REPAIR;
            System.out.println(">>>Un réparateur contrôle le vélo" + id + " pendant cet intervalle.");
        }
        else if (state== BikeState.UNDER_REPAIR){
            state= BikeState.AVAILABLE;
            rentalCount = 0;
            System.out.println(">>> Le contrôle du vélo " + id + " est terminé, le vélo " + id + " est de nouveau disponible.");
        }
    }
}