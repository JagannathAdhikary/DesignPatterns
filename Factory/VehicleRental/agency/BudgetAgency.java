package agency;

import vehicle.*;

public class BudgetAgency extends Agency {
    @Override
    protected Vehicle fetchVehicle(String type) {
        switch(type) {
            case "car":
                return BudgetCar.getVehicle();
            case "bike":
                return BudgetBike.getVehicle();
            default:
                return null;
        }
    }
}