package source.rentable;

/**
 * Représente un objet pouvant être loué dans le système.
 * Cette interface définit le contrat métier d'un élément louable
 * (vélo classique, vélo électrique, vélo avec accessoires via décorateurs, etc.)
 */
public interface Rentable {

    String getId();

    String getDescription();

    boolean isRented();

    void setRented(boolean rented);

    double getPrice();

    /**
     * indique si l'objet peut être loué
     */
    default boolean isAvailableForRent() {
        return !isRented();
    }
    
    /**
     * réaction métier lors d'une location
     */
    default void onRented() {
    }

    /**
     * réaction métier lors d'un vol
     */
    default void onStolen() {
    }

    default void onTimeIntervalPassed(){
    }
}
