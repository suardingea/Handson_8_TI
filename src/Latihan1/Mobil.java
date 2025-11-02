package Latihan1;

public class Mobil extends Kendaraan {
    // Properties tambahan
    private int jumlahPintu;
    private String jenisBahanBakar;

    // Constructor
    public Mobil(String merk, String warna, int tahunProduksi, int jumlahPintu, String jenisBahanBakar) {
        super(merk, warna, tahunProduksi); // Panggil constructor parent
        System.out.println("Constructor Mobil dipanggil");

        this.jumlahPintu = jumlahPintu;
        this.jenisBahanBakar = jenisBahanBakar;
    }

    // Override method displayInfo
    @Override
    public void displayInfo() {
        super.displayInfo(); // Panggil method parent terlebih dahulu
        System.out.println("Jumlah Pintu: " + jumlahPintu);
        System.out.println("Bahan Bakar: " + jenisBahanBakar);
    }

    // Method tambahan khusus Mobil
    public void nyalakanAC() {
        System.out.println("AC menyala");
    }

    // Getter
    public int getJumlahPintu() {
        return jumlahPintu;
    }
}
