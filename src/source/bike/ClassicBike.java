package source.bike;


public class ClassicBike extends Bike {
    private static final double PRICE = 2.00;

    public ClassicBike(String id){
        super(id, PRICE);
    }

    @Override
    public String getDescription(){
        return "Classic Bike";
    }
}