package Latihan1;
public class Kendaraan {
    protected String merk ;
    protected String warna;
    protected int tahunProduksi;
    private String nomorRangka;

    public Kendaraan(String merk, String warna, int tahunProduksi) {
        System.out.println("Constructor Kendaraan dipanggil");
        this.merk = merk;
        this.warna = warna;
        this.tahunProduksi = tahunProduksi;
    }

    public void displayInfo() {
        System.out.println("=== Info Kendaraan ===");
        System.out.println("Merk: " + merk);
        System.out.println("Warna: " + warna);
        System.out.println("Tahun Produksi: " + tahunProduksi);
        System.out.println("Nomor Rangka: " + (nomorRangka != null ? nomorRangka : "Belum di-set"));
    }

    public void klakson() {
        System.out.println("Tin tin!");
    }

    // Method untuk menghitung umur kendaraan
    public int hitungUmur() {
        int tahunSekarang = java.time.Year.now().getValue();
        return tahunSekarang - tahunProduksi;
    }

    // Getter dan Setter
    public String getNomorRangka() {
        return nomorRangka;
    }

    public void setNomorRangka(String nomorRangka) {
        this.nomorRangka = nomorRangka;
    }
}
