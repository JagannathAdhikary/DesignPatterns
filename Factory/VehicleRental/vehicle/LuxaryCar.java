package vehicle;

import java.util.List;

public class LuxaryCar extends Vehicle {
    volatile static LuxaryCar instance = new LuxaryCar("Luxary Car", List.of("Cruise Control", "Sunroof"), "8000RS/day", 10);
    
    private LuxaryCar(String name, List<String> features, String rate, int totalAvailability) {
        this.name = name;
        this.features = features;
        this.rate = rate;
        this.availability = totalAvailability;
    }

    public static Vehicle getVehicle() {
        return instance;
    }
}