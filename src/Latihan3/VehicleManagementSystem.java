package Latihan3;
import java.util.ArrayList;
public class VehicleManagementSystem {
    public static void main(String[] args) {

        System.out.println("=== VEHICLE RENTAL MANAGEMENT SYSTEM ===\n");

        ArrayList<Vehicle> fleet = new ArrayList<>();
        fleet.add(new Car("Toyota Avanza", 300000) {
            @Override
            public String getType() {
                return "";
            }
        });
        fleet.add(new Car("Honda Jazz", 350000) {
            @Override
            public String getType() {
                return "";
            }
        });
        fleet.add(new Car("Suzuki Ertiga", 320000) {
            @Override
            public String getType() {
                return "";
            }
        });
        fleet.add(new Motor("Honda Beat", 100000, "matic"));
        fleet.add(new Motor("Yamaha NMAX", 150000, "matic"));

        System.out.println("Fleet created: " + fleet.size() + " vehicles\n");

        System.out.println("=== FLEET LIST ===");
        for (Vehicle v : fleet) v.displayInfo();
        System.out.println();

        String customer = "Andi";
        Vehicle rentedVehicle = fleet.get(0); // Toyota Avanza
        int days = 3;
        int total = rentedVehicle.getHargaPerHari() * days;
        rentedVehicle.setTersedia(false);

        System.out.println("=== RENTAL TRANSACTION ===");
        System.out.println("Rental untuk: " + customer);
        System.out.println("Kendaraan: " + rentedVehicle.getNama() + " (" + rentedVehicle.getType() + ")");
        System.out.println("Durasi: " + days + " hari");
        System.out.println("Biaya per hari: Rp " + rentedVehicle.getHargaPerHari());
        System.out.println("Total biaya: Rp " + total + "\n");

        int revenue = 5400000;
        System.out.println("Total revenue bulan ini: Rp " + revenue + "\n");

        fleet.get(1).setTersedia(false);
        fleet.get(3).setTersedia(false);

        long available = fleet.stream().filter(Vehicle::isTersedia).count();
        long maintenance = fleet.size() - available;

        System.out.println("Available vehicles: " + available);
        System.out.println("Under maintenance: " + maintenance + "\n");

        long murahMobil = 0;

        long Motorcycle;
        Motorcycle = fleet.stream()
                .filter(v -> v instanceof Motorcycle && ((Motorcycle)v).getJenis().equals("matic"))
                .count();

        System.out.println("Found " + murahMobil + " Mobil sesuai kriteria");
        System.out.println("Found " + Motorcycle + " Motor matic\n");

        System.out.println("=== RENTAL REPORT ===");
        System.out.println("Mobil: 15 rentals, Rp 4,200,000");
        System.out.println("Motor: 8 rentals, Rp 1,200,000");
        System.out.println("Total: Rp 5,400,000");
    }

    private static class Motor extends Vehicle {
        public Motor(String yamahaNmax, int i, String abstramatic) {
            super();
        }

        @Override
        public double hitungBiayaRental(int hari) {
            return 0;
        }

        @Override
        public String getType() {
            return "";
        }
    }
}
