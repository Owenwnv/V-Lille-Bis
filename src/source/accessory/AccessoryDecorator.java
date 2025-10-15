public abstract class AccessoryDecorator implements Rentable {

    protected final Rentable odecorated;

    protected AccessoryDecorator(Rentable odecorated){
        this.odecorated = odecorated;
        }

    @Override public String getId(){
        return odecorated.getId();
        }

    @Override public boolean isRented(){
        return odecorated.isRented();
        }

    @Override public void setRented(boolean r){
        odecorated.setRented(r);
        }

    @Override
    public double calculateCost(int durationMinutes){
        return odecorated.calculateCost(durationMinutes) + accessoryCost(durationMinutes);
        }

    protected abstract double accessoryCost(int durationMinutes);
}
