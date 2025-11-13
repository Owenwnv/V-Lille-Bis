package source.client;

public class Client {

    private final String id;
    private double money;

    public Client(String id, double money) {
        this.id = id;
        this.money = money;
    }

    public String getId() {
        return id;
    }

    public double getMoney() {
        return money;
    }

}
