package source.accessory;

import source.rentable.Rentable;

public class Basket extends AccessoryDecorator {

    private static final double EXTRA = 0.5;

    public Basket(Rentable odecorated){
        super(odecorated);
    }

    @Override
    protected double extraPrice() {
        return EXTRA;
    }

    @Override
    public String getDescription() {
        return odecorated.getDescription() + " + Basket"; // <--- ici aussi
    }
}