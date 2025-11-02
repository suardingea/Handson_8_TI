package Latihan2;
public class Dosen extends Pegawai {
    private String mataKuliah;
    private int pengalamanMengajar;

    public Dosen(String nip, String nama, String jurusan,
                 String mataKuliah, int pengalamanMengajar) {
        super(nip, nama, jurusan); // Panggil constructor parent
        System.out.println("Dosen constructor called");
        this.mataKuliah = mataKuliah;
        this.pengalamanMengajar = pengalamanMengajar;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Mata Kuliah: " + mataKuliah);
        System.out.println("Pengalaman: " + pengalamanMengajar + " tahun");
    }

    @Override
    public Dosen clone() {
        return new Dosen(this.nip, this.nama, this.jurusan, this.mataKuliah, this.pengalamanMengajar);
    }

    @Override
    public void methodProtected() {
        System.out.println("Protected method overridden in Dosen (now public)");
    }
}

