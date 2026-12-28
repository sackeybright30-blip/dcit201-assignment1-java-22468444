// Name: Bright Bortey Sackey
// Student ID: 22468444
// Question 2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] fleet = {
            new Trotro("GR-1234-24", 15, 3.0, "Madina - Circle"),
            new Taxi("GW-2345-23", 10.0, true),
            new IntercityBus("AS-3456-22", 45, 40.0, "STC"),
            new VipBus("GT-4567-24", 30, 60.0, "VIP Transport", true)
        };

        for (Vehicle v : fleet) {
            System.out.println(v.getDetails());
            System.out.printf("  Fare for 20 km: GHS %.2f%n", v.calculateFare(20));
        }
    }
}
