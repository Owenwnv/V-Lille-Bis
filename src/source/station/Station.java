package source.station;

import java.util.*;

import source.rentable.Rentable;
import source.client.Client;

public class Station {

    private final String id;
    private final int capacity;
    private final List<Rentable> bikes;
    private final Random random = new Random();

    private int intervalsWithOneBike = 0;

    private final List<StationObserver> observers = new ArrayList<>();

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

    public void addObserver(StationObserver observer) {
        if (observer != null) {
            observers.add(observer);
        }
    }

    private void notifyBikeAdded(Rentable bike) {
        for (StationObserver obs : observers) {
            obs.onBikeAdded(this, bike);
        }
    }

    private void notifyBikeRented(Rentable bike) {
        for (StationObserver obs : observers) {
            obs.onBikeRented(this, bike);
        }
    }

    public boolean addBike(Rentable bike) {
        if (bikes.size() >= capacity) {
            System.out.println("Station " + id + " pleine, impossible d'ajouter un vélo.");
            return false;
        }
        bike.setRented(false);
        bikes.add(bike);
        notifyBikeAdded(bike);
        return true;
    }

    public Rentable removeOneBike() {
        if (bikes.isEmpty()) {
            return null;
        }
        return bikes.remove(bikes.size() - 1);
    }

    public Rentable removeOneAvailableBike() {
        for (int i = bikes.size() - 1; i >= 0; i--) {
            Rentable r = bikes.get(i);
            if (r.isAvailableForRent()) {
                bikes.remove(i);
                return r;
            }
        }
        return null;
    }

    public boolean rentRandomBikeTo(Client client) {
        if (bikes.isEmpty()) {
            System.out.println("Station " + id + " : aucun vélo disponible.");
            return false;
        }

        List<Rentable> available = new ArrayList<>();
        for (Rentable r : bikes) {
            if (r.isAvailableForRent()) {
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



        System.out.println("Client " + client.getId() + " loue "
                           + chosen.getDescription() + " (" + chosen.getId() + ") à la station "
                           + id + " pour " + price + " EUR.");
        notifyBikeRented(chosen);
        chosen.onRented();

        bikes.remove(chosen);
        return true;
    }

    public void tick() {
        for (Rentable r : bikes) {
            r.onTimeIntervalPassed();
        }

        int availableCount = 0;
        Rentable lastAvailable = null;
        for (Rentable r : bikes) {
            if (r.isAvailableForRent()) {
                availableCount++;
                lastAvailable = r;
            }
        }

        if (availableCount == 1) {
            intervalsWithOneBike++;
            if (intervalsWithOneBike >= 2 && lastAvailable != null) {
                Rentable stolen = lastAvailable;
                bikes.remove(stolen);
                stolen.onStolen();
                System.out.println(">>> VOL : le vélo "
                        + stolen.getId() + " a été volé à la station " + id
                        + " (seul pendant 2 intervalles).");
                intervalsWithOneBike = 0;
            }
        } else {
            intervalsWithOneBike = 0;
        }
    }
}