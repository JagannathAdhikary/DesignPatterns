package vehicle;

import java.util.List;

public class BudgetCar extends Vehicle {
    volatile static BudgetCar instance = new BudgetCar("Budget Car", List.of("AC", "Radio"), "2000RS/day", 10);
    
    private BudgetCar(String name, List<String> features, String rate, int totalAvailability) {
        this.name = name;
        this.features = features;
        this.rate = rate;
        this.availability = totalAvailability;
    }

    public static Vehicle getVehicle() {
        return instance;
    }
}