package vehicle;

import java.util.List;
import java.util.ArrayList;

public abstract class Vehicle {
    String name;
    List<String> features;
    String rate;
    int availability;

    public boolean checkAvailability(){
        if(this.availability>0) {
            System.out.println("Vehicle Available");
            return true;
        }
        else {
            System.out.println("Vehicle Unavailable");
            return false;
        }
    }

    public void inspectVehicle() {
        System.out.println("Inspecting vehicle...");
    }

    public boolean completePaperwork() {
        synchronized(Vehicle.class) {
            if(this.availability > 0) {
                this.availability --;
                System.out.println("Completed Paperwork");
                return true;
            }
            System.out.println("Paperwork cannot be completed please contact the team");
            return false;
        }
    }

    public void handoverKey() {
        System.out.println("Handedover key");
    }

    public String getName() {
        return this.name;
    }
    public List<String> getFeatures() {
        return this.features;
    }
    public String getRent() {
        return this.rate;
    }
}