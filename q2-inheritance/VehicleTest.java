// Justina Asiedu

// 22471287

// q2-inheritance

public class VehicleTest {

    public static void main(String[] args) {

        // Create one object of each vehicle type
        Vehicle vehicle1 = new Vehicle("GR-1234-24", 15, 10.00);

        Vehicle vehicle2 = new Trotro(
                "GR-5678-24",
                18,
                8.00,
                "Madina - Accra"
        );

        Vehicle vehicle3 = new Taxi(
                "GW-1234-25",
                4.00,
                true
        );

        Vehicle vehicle4 = new IntercityBus(
                "GT-9876-24",
                50,
                20.00,
                "VIP Jeoun"
        );

        Vehicle vehicle5 = new VipBus(
                "GR-4567-25",
                40,
                30.00,
                "STC",
                true
        );

        // Store all vehicles in a Vehicle array
        Vehicle[] vehicles = {
                vehicle1,
                vehicle2,
                vehicle3,
                vehicle4,
                vehicle5
        };

        // Distance for fare calculation
        double distance = 20.0;

        System.out.println("========== VEHICLE TESTING ==========");

        // Loop through all vehicles
        for (Vehicle vehicle : vehicles) {

            System.out.println("\nVehicle Details:");
            System.out.println(vehicle.getDetails());

            System.out.printf(
                    "Fare for %.1f km: GHS %.2f%n",
                    distance,
                    vehicle.calculateFare(distance)
            );

            System.out.println("------------------------------------");
        }

        System.out.println("\n========== TESTING COMPLETED ==========");
    }
}