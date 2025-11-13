package source.bike;

public class ElectricBike extends Bike {
private static final double PRICE = 3.00;

    public ElectricBike(String id){
        super(id,PRICE);
    }

    @Override
    public String getDescription(){
        return "Electric Bike";
    }
}