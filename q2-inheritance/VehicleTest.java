public class VehicleTest {
    
    public static void main(String[] args) {

        // Create one of each vehicle
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.00, "Madina to Legon"),

            new Taxi("GW-2345-25", 10.00, true),

            new IntercityBus("GT-3456-26", 45, 20.00, "STC"),

            new VipBus("GP-4567-27", 30, 25.00, "VIP Jeoun", true)
        };

        // Display details and calculate fares
        System.out.println("===== TRANSPORT FARE SYSTEM =====");

        for (Vehicle vehicle : vehicles) {

            System.out.println("\n" + vehicle.getDetails());

            double fare = vehicle.calculateFare(20);

            System.out.printf("Fare for 20 km: GHS %.2f%n", fare);
        }
    }
}
