package source.station;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import source.rentable.Rentable;
import source.client.Client;

/**
 * explication blablaaaa
 */
public class Station {


<<<<<<< HEAD
    private final String id;
    private final int capacity;
    private final List<Rentable> bikes;
    private final Random random = new Random();

    public Station(String id, int capacity) {
        this.id = id;
        this.capacity = capacity;
        this.bikes = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getBikeCount() {
        return bikes.size();
    }

    public void addBike(Rentable bike) {
        bike.setRented(false);
        bikes.add(bike);
    }

    public boolean rentRandomBikeTo(Client client) {
        if (bikes.isEmpty()) {
            return false;
        }

        int index = random.nextInt(bikes.size());
        Rentable chosen = bikes.get(index);
        double price = chosen.getPrice();

        // verfier si le client a assez d'argent

        //retirer l'argent au client 
        
        chosen.setRented(true);
        bikes.remove(index);

        System.out.println("Client " + client.getId() + " loue "
                           + chosen.getDescription() + " (" + chosen.getId() + ") à la station "
                           + id + " pour " + price + "€.");
        return true;
    }
}       
=======
 private final String id;
 private final int capacity;
 private final List<Rentable> bikes;
 private final Random random = new Random();

 public Station(String id, int capacity) {
 this.id = id;
 this.capacity = capacity;
 this.bikes = new ArrayList<>();
 }

 public String getId() {
 return id;
 }

 public int getCapacity() {
 return capacity;
 }

 public int getBikeCount() {
 return bikes.size();
 }

 public void addBike(Rentable bike) {
 bike.setRented(false);
 bikes.add(bike);
 }

 public boolean rentRandomBikeTo(Client client) {
 if (bikes.isEmpty()) {
 return false;
 }

 int index = random.nextInt(bikes.size());
 Rentable chosen = bikes.get(index);
 double price = chosen.getPrice();

 // verfier si le client a assez d'argent

 //retirer l'argent au client 
 
 chosen.setRented(true);
 bikes.remove(index);

 System.out.println("Client " + client.getId() + " loue "
 + chosen.getDescription() + " (" + chosen.getId() + ") à la station "
 + id + " pour " + price + "€.");
 return true;
 }
}
>>>>>>> a446a9ab830b831caa112ae0cd6db9053c2dd130
