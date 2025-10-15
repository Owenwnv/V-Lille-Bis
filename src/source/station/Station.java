import java.util.ArrayList;
import java.util.Random;


public class Station {

    private String stationID; 
    private ArrayList<Bike> bikes;
    private static int minCapacity = 10;
    private static int maxCapacity = 20;
    private int capacity;

    public Station(String stationID, ArrayList<Bike> bikes, int capacity) {
    this.stationID = stationID;
    this.bikes = new ArrayList<>(bikes);
    this.capacity= capacity;
    }

    public boolean rent(Client client) {
        if (!bikes.isEmpty()) {
            Random rand = new Random();
            int index = rand.nextInt(bikes.size());  // choisi un vélo au hasard
            Bike rentedBike = bikes.remove(index);   // retire de la liste
            
            client.setHasRented(true);               // client a un vélo
            System.out.printf("Le client a loué le vélo %s à la station %s%n", 
                              rentedBike.getId(), stationID);
            return true;
        } else {
            System.out.println("Désolé, nous n'avons plus de vélo.");
            return false;
        }
    }
}       
