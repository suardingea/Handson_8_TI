package Latihan1;

public class Truk extends Kendaraan {
    // Properties tambahan
    private double kapasitasMuatan; // dalam ton
    private int jumlahRoda;

    // Constructor
    public Truk(String merk, String warna, int tahunProduksi, double kapasitasMuatan, int jumlahRoda) {
        super(merk, warna, tahunProduksi); // panggil constructor parent
        System.out.println("Constructor Truk dipanggil");
        this.kapasitasMuatan = kapasitasMuatan;
        this.jumlahRoda = jumlahRoda;
    }

    // Override method
    @Override
    public void displayInfo() {
        super.displayInfo(); // tampilkan info kendaraan dulu
        System.out.println("Kapasitas Muatan: " + kapasitasMuatan + " ton");
        System.out.println("Jumlah Roda: " + jumlahRoda);
    }

    @Override
    public void klakson() {
        super.klakson(); // panggil klakson parent
        System.out.println("HONK HONK! (suara klakson truk yang lebih keras)");
    }
}

