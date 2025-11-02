package Latihan3;
public abstract class Car extends Vehicle {
    private int jumlahPenumpang = 5;
    private String tipeTransmisi = "Automatic";
    private boolean acTersedia = true;

    public Car(String nama, int hargaPerHari) {
        super(nama, hargaPerHari);
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Jumlah Penumpang: " + jumlahPenumpang);
        System.out.println("Tipe Transmisi  : " + tipeTransmisi);
        System.out.println("AC Tersedia     : " + (acTersedia ? "Ya" : "Tidak"));
        System.out.println("----------------------------------");
    }

    @Override
    public double hitungBiayaRental(int hari) {
        return hargaPerHari * hari;
    }
}
