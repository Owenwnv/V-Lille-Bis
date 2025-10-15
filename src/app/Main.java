package app;

import source.bike.ClassicBike;
import source.bike.ElectricBike;
import domain.rentable.Rentable;

public class Main {
    public static void main(String[] args) {
        Rentable classic = new ClassicBike("10");
        Rentable electric = new ElectricBike("12");

        int duration = 30;

        System.out.println(classic.getDescription() + " (" + classic.getId() + ")");
        System.out.println("Coût pour " + duration + " min : " + classic.calculateCost(duration) + " €");

        System.out.println();

        System.out.println(electric.getDescription() + " (" + electric.getId() + ")");
        System.out.println("Coût pour " + duration + " min : " + electric.calculateCost(duration) + " €");
    }
}
