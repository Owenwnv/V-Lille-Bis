package source.station;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import source.rentable.Rentable;
import source.client.Client;
import source.bike.Bike;
import source.bike.BikeState;

public class Station {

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

    public boolean addBike(Rentable bike) {
        if (bikes.size() >= capacity) {
            System.out.println("Station " + id + " pleine, impossible d'ajouter un vélo.");
            return false;
        }
        bike.setRented(false);
        bikes.add(bike);
        return true;
    }

    public Rentable removeOneBike() {
        if (bikes.isEmpty()) {
            return null;
        }
        return bikes.remove(bikes.size() - 1);
    }

    public boolean rentRandomBikeTo(Client client) {
        if (bikes.isEmpty()) {
            System.out.println("Station " + id + " : aucun vélo disponible.");
            return false;
        }

        List<Rentable> available = new ArrayList<>();
        for (Rentable r : bikes) {
            if (r instanceof Bike b) {
                if (b.getState() == BikeState.AVAILABLE) {
                    available.add(r);
                }
            } else {
                available.add(r);
            }
        }
        if (available.isEmpty()) {
            System.out.println("Station " + id + " : tous les vélos sont HS / volés / en réparation.");
            return false;
        }
        Rentable chosen = available.get(random.nextInt(available.size()));
        double price = chosen.getPrice();

        if (!client.canPay(price)) {
            System.out.println("Client " + client.getId() + " n'a pas assez d'argent ("
                               + client.getMoney() + " EUR) pour payer " + price + " EUR.");
            return false;
        }

        client.debit(price);

        chosen.setRented(true);

        if (chosen instanceof Bike b) {
            b.incrementRentalCount();
        }

        bikes.remove(chosen);

        System.out.println("Client " + client.getId() + " loue "
                           + chosen.getDescription() + " (" + chosen.getId() + ") à la station "
                           + id + " pour " + price + " EUR.");

        return true;
        
    }
}
