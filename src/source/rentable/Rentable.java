package source.rentable;


public interface Rentable {
    String getId();
    String getDescription();
    boolean isRented();
    void setRented(boolean rented);

    /**Coût total suivant les minutes */
    double calculateCost(int durationMinutes);
}