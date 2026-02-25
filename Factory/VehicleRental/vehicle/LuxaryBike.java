package vehicle;

import java.util.List;

public class LuxaryBike extends Vehicle {
    volatile static LuxaryBike instance = new LuxaryBike("Luxary Bike", List.of("Traction Control", "USD"), "1000RS/day", 10);
    
    private LuxaryBike(String name, List<String> features, String rate, int totalAvailability) {
        this.name = name;
        this.features = features;
        this.rate = rate;
        this.availability = totalAvailability;
    }

    public static Vehicle getVehicle() {
        return instance;
    }
}