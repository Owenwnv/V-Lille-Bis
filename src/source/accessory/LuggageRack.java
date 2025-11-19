package source.accessory;

import source.rentable.Rentable;

public class LuggageRack extends AccessoryDecorator {

    private static final double EXTRA = 0.6;

    public LuggageRack(Rentable odecorated){
        super(odecorated);
    }

    @Override
    protected double extraPrice() {
        return EXTRA;
    }
    
    @Override
    public String getDescription() {
        return odecorated.getDescription() + " + Luggage Rack";  // <--- idem
    }
}
