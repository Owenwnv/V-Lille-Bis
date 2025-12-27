package source.accessory;

import source.rentable.Rentable;

public abstract class AccessoryDecorator implements Rentable {

    protected final Rentable odecorated;

    protected AccessoryDecorator(Rentable odecorated){
        this.odecorated = odecorated;
    }

    @Override
    public String getId(){
        return odecorated.getId();
    }

    @Override
    public String getDescription() {
        return odecorated.getDescription();
    }

    @Override
    public boolean isRented(){
        return odecorated.isRented();
    }

    @Override
    public void setRented(boolean r){
        odecorated.setRented(r);
    }

    @Override
    public double getPrice() {
        return odecorated.getPrice() + extraPrice();
    }

    @Override
    public boolean isAvailableForRent() {
        return odecorated.isAvailableForRent();
    }

    @Override
    public void onRented() {
        odecorated.onRented();
    }

    @Override
    public void onStolen() {
        odecorated.onStolen();
    }

    public void onTimeIntervalPassed() {
        odecorated.onTimeIntervalPassed();
    }
    
    protected abstract double extraPrice();
}
