package source.rentable;


public interface Rentable {
    String getId();
    String getDescription();
    boolean isRented();
    void setRented(boolean rented);

    double getPrice();

    default boolean isAvailableForRent() {
        return !isRented();
    }
    
    default void onRented() {
    }

    default void onStolen() {
    }
}
