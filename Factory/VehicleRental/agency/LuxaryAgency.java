package agency;

import vehicle.*;

public class LuxaryAgency extends Agency {
    @Override
    protected Vehicle fetchVehicle(String type) {
        switch(type) {
            case "car":
                return LuxaryCar.getVehicle();
            case "bike":
                return LuxaryBike.getVehicle();
            default:
                return null;
        }
    }
}