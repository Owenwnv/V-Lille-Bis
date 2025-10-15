public class LuggageRack extends AccessoryDecorator {

    public LuggageRack(Rentable odecorated){
        super(odecorated);
        }
    @Override protected double accessoryCost(int d){
        return 0.008 * d;
        }
}
