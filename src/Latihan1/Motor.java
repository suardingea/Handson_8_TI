package Latihan1;

public class Motor extends Kendaraan {
    // Properties tambahan
    private String jenisMotor; // "sport", "matic", "bebek"
    private boolean hadRemCakram = true; // default: motor modern ada rem cakram

    // Constructor
    public Motor(String merk, String warna, int tahunProduksi, String jenisMotor) {
        super(merk, warna, tahunProduksi); // Panggil constructor parent
        System.out.println("Constructor Motor dipanggil");
        this.jenisMotor = jenisMotor;
    }

    // Override method
    @Override
    public void displayInfo() {
        super.displayInfo(); // Tampilkan info dasar kendaraan
        System.out.println("Jenis Motor: " + jenisMotor);
        System.out.println("Memiliki Rem Cakram: " + (hadRemCakram ? "Ya" : "Tidak"));
    }

    @Override
    public void klakson() {
        System.out.println("Tiiin tiiin! (suara motor)");
    }

    // Method khusus Motor
    public void lakukanWheely() {
        System.out.println(merk + " melakukan wheelie!");
    }
}

