package Latihan1;

// ===== CLASS MAIN =====
public class BasicInheritancePractice {
    public static void main(String[] args) {

        System.out.println("=== INHERITANCE DASAR ===");

        // Latihan 1
        Mobil mobil = new Mobil("Toyota", "Hitam", 2022, 4, "Bensin");
        mobil.displayInfo();
        mobil.nyalakanAC();

        // Latihan 2
        Motor motor = new Motor("Honda", "Merah", 2023, "Sport");
        motor.displayInfo();
        motor.klakson();
        motor.lakukanWheely();


        System.out.println("\n=== PENGGUNAAN SUPER ===");

        // Latihan 3
        Truk truk = new Truk("Mitsubishi", "Putih", 2021, 5.0, 6);
        truk.displayInfo();

    }
}