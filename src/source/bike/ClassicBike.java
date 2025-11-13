package source.bike;


public class ClassicBike extends Bike {
    private static final double PriceMinute = 0.05;

    public ClassicBike(String id){
        super(id, "Classic", null, 0.0, false);
    }

    @Override
    public double calculateBaseCost(int durationMinutes){
        return PriceMinute * durationMinutes;
    }

    @Override
    public String getDescription(){
        return "Classic Bike";
    }
}