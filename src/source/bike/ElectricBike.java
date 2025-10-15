package source.bike;

public class ElectricBike extends Bike {
private static final double PriceMinute = 0.05;

    public ElectricBike(String id){
        super(id);
    }

    @Override
    protected double baseRatePerMinute(){
        return PriceMinute;
    }

    @Override
    public String getDescription(){
        return "Electric Bike";
    }
}