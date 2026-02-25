import vehicle.*;
import agency.*;

public class App {
    public static void main(String []args) {
        BudgetAgency budgetAgency = new BudgetAgency();
        budgetAgency.rentVehicle("car");

        LuxaryAgency luxaryAgency = new LuxaryAgency();
        luxaryAgency.rentVehicle("bike");
    }
}