package source.station;

import java.util.*;

import source.rentable.Rentable;
import source.client.Client;

/**
 * Représente une station de vélos du réseau.
 * Une station possède une capacité maximale et une liste de vélos
 * (disponibles, loués, cassés, volés, etc.). 
 * <p>
 * Elle gère également une logique métier de vol : lorsqu'un seul vélo
 * reste disponible pendant plusieurs intervalles de temps consécutifs,
 * ce vélo est considéré comme volé.
 */
public class Station {

    private final String id;
    private final int capacity;
    private final List<Rentable> bikes;
    private final Random random = new Random();

    private int intervalsWithOneBike = 0;

    private final List<StationObserver> observers = new ArrayList<>();

    /**
     * Crée une nouvelle station de vélos.
     *
     * @param id       identifiant unique de la station
     * @param capacity capacité maximale de la station (nombre de vélos)
     */
    public Station(String id, int capacity) {
        this.id = id;
        this.capacity = capacity;
        this.bikes = new ArrayList<>();
    }

    /**
     * Retourne l'identifiant de la station.
     *
     * @return l'identifiant de la station
     */
    public String getId() {
        return id;
    }

    /**
     * Retourne la capacité maximale de la station.
     *
     * @return le nombre maximal de vélos que la station peut contenir
     */
    public int getCapacity() {
        return capacity;
    }

    /**
     * Retourne le nombre de vélos actuellement présents dans la station,
     * quel que soit leur état (disponible, loué, cassé, etc.).
     *
     * @return le nombre courant de vélos dans la station
     */
    public int getBikeCount() {
        return bikes.size();
    }

    /**
     * Ajoute un observateur qui sera notifié lorsqu'un vélo est ajouté
     * ou loué dans cette station.
     *
     * @param observer l'observateur à enregistrer
     */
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

    /**
     * Tente d'ajouter un vélo dans la station.
     *
     * @param bike le vélo à ajouter
     * @return {@code true} si le vélo a été ajouté,
     *         {@code false} si la station est déjà pleine
     */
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

    /**
     * Retire arbitrairement un vélo de la station (le dernier de la liste)
     * et le retourne.
     *
     * @return le vélo retiré, ou {@code null} si la station est vide
     */
    public Rentable removeOneBike() {
        if (bikes.isEmpty()) {
            return null;
        }
        return bikes.remove(bikes.size() - 1);
    }


    /**
     * Retire et retourne un vélo encore louable (disponible pour la location).
     * Les vélos volés, cassés ou en réparation ne sont pas éligibles.
     *
     * @return un vélo disponible retiré de la station,
     *         ou {@code null} si aucun vélo n'est disponible pour la location
     */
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

    /**
     * Tente de louer un vélo disponible de manière aléatoire à un client.
     * <ul>
     *   <li>choisit un vélo parmi ceux disponibles pour la location ;</li>
     *   <li>vérifie que le client peut payer le prix de location ;</li>
     *   <li>débite le client, marque le vélo comme loué, notifie les observateurs ;</li>
     *   <li>retire le vélo de la station en cas de succès.</li>
     * </ul>
     *
     * @param client le client souhaitant louer un vélo
     * @return {@code true} si la location a réussi,
     *         {@code false} si aucun vélo n'est disponible ou si le client
     *         ne dispose pas de fonds suffisants
     */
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

    /**
     * Simule l'écoulement d'un intervalle de temps pour la station.
     * <ul>
     *   <li>notifie chaque vélo présent via {@code onTimeIntervalPassed()};</li>
     *   <li>compte le nombre de vélos encore louables ;</li>
     *   <li>si un seul vélo reste disponible pendant plusieurs intervalles
     *       consécutifs, ce vélo est marqué comme volé et retiré de la station.</li>
     * </ul>
     */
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