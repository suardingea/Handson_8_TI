package Latihan3;
public abstract class Motorcycle extends Vehicle {
    private String jenis;
    public Motorcycle(String nama, int hargaPerHari, String jenis) {
        super(nama, hargaPerHari);
        this.jenis = jenis;
    }

    public String getJenis() {
        return jenis;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Jenis Motor     : " + jenis);
        System.out.println("----------------------------------");
    }

    @Override
    public double hitungBiayaRental(int hari) {
        return hargaPerHari * hari * 0.9; // diskon 10%
    }
}
