package vehicle;

import java.util.List;

public class BudgetBike extends Vehicle {
    volatile static BudgetBike instance = new BudgetBike("Budget Bike", List.of("Mobile Holder", "Mobile charger"), "300RS/day", 10);
    
    private BudgetBike(String name, List<String> features, String rate, int totalAvailability) {
        this.name = name;
        this.features = features;
        this.rate = rate;
        this.availability = totalAvailability;
    }

    public static Vehicle getVehicle() {
        return instance;
    }
}