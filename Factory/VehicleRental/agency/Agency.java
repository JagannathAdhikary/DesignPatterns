package agency;

import vehicle.Vehicle;

public abstract class Agency {
    public void rentVehicle(String type) {
        System.out.println("\n\n");
        Vehicle v = fetchVehicle(type);
        displayVehicleDetails(v);
        if(v.checkAvailability()){
            v.inspectVehicle();
            if(v.completePaperwork())
                v.handoverKey();
        }
    }
    private void displayVehicleDetails(Vehicle v) {
        System.out.println("Name: "+v.getName());
        System.out.println("Features: "+v.getFeatures());
        System.out.println("rent: "+v.getRent());
    }
    protected abstract Vehicle fetchVehicle(String type);
}