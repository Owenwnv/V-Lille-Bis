package source.bike;


public class ClassicBike extends Bike {
private static final double PriceMinute = 0.05;

    public ClassicBike(String id){
        super(id);
    }

    @Override
    protected double baseRatePerMinute(){
        return PriceMinute;
    }

    @Override
    public String getDescription(){
        return "Classic Bike";
    }
}