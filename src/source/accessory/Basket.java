public class Basket extends AccessoryDecorator {

    public Basket(Rentable odecorated){
        super(odecorated);
        }

    @Override protected double accessoryCost(int d){
        return 0.01 * d;
        }
}
