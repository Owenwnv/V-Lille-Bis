package source.client;

/**
 * Représente un client du service de location de vélos.
 * <p>
 * Un client est identifié par un id et dispose d'un montant d'argent
 * qui lui permet (ou non) de payer une location.
 */
public class Client {

    private final String id;
    private double money;

    /**
     * Crée un nouveau client.
     *
     * @param id    identifiant unique du client
     * @param money montant initial disponible pour ce client (en euros)
     */
    public Client(String id, double money) {
        this.id = id;
        this.money = money;
    }

    /**
     * Retourne l'identifiant du client.
     *
     * @return l'id du client
     */
    public String getId() {
        return id;
    }

    /**
     * Retourne le montant d'argent actuellement disponible pour ce client.
     *
     * @return l'argent disponible, en euros
     */
    public double getMoney() {
        return money;
    }

    /**
     * Indique si le client peut payer un certain montant.
     *
     * @param amount le montant à payer
     * @return {@code true} si {@code amount} est inférieur ou égal
     *         à l'argent disponible, {@code false} sinon
     */
    public boolean canPay(double amount) {
        return money >= amount;
    }

    /**
     * Débite le compte du client du montant indiqué.
     *
     * @param amount montant à débiter (doit être positif)
     * @throws IllegalArgumentException si {@code amount} est négatif
     */
    public void debit(double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Le montant doit être positif.");
        }
        this.money -= amount;
    }

}
