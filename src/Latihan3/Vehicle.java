package Latihan3;

public abstract class Vehicle {
    protected String nama;
    protected int hargaPerHari;
    protected boolean tersedia = true;

    public Vehicle(String nama, int hargaPerHari) {
        this.nama = nama;
        this.hargaPerHari = hargaPerHari;
    }

    public Vehicle() {

    }

    public String getNama() { return nama; }
    public int getHargaPerHari() { return hargaPerHari; }

    public boolean isTersedia() { return tersedia; }
    public void setTersedia(boolean t) { tersedia = t; }

    public abstract double hitungBiayaRental(int hari);

    public void displayInfo() {
        System.out.println("Nama Kendaraan  : " + nama);
        System.out.println("Harga / Hari    : " + hargaPerHari);
        System.out.println("Status          : " + (tersedia ? "Tersedia" : "Tidak tersedia"));
    }

    public abstract String getType();
}
