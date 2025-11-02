package Latihan2;
public class MethodOverridingPractice {
    public static void main(String[] args) {

        System.out.println("=== BASIC METHOD OVERRIDING ===");

        Mahasiswa m1 = new Mahasiswa("2024001", "Budi", "Informatika", 3.75);
        System.out.println(m1);

        Mahasiswa m2 = new Mahasiswa("2024001", "Budi Setiawan", "Informatika", 3.60);
        System.out.println("m1.equals(m2): " + m1.equals(m2));
        System.out.println("m1 == m2: " + (m1 == m2));

        System.out.println("\n=== OVERRIDING WITH SUPER ===");
        Dosen d1 = new Dosen("198901001", "Dr. Sarah", "Informatika", "PBO", 10);
        d1.displayInfo();

        System.out.println("\n--- Chain Overriding ---");
        DosenProfessor dp = new DosenProfessor("199001123", "Prof. Andi", "Informatika", "AI", 15, 42);
        dp.displayInfo();

        System.out.println("\n=== COVARIANT RETURN TYPES ===");
        Dosen cloneDosen = d1.clone();
        System.out.println("Clone berhasil: " + (cloneDosen != d1));
        System.out.println("Konten sama: " + cloneDosen.equals(d1));

        System.out.println("\n=== OVERRIDING RULES ===");
        System.out.println("Widening access modifier: ALLOWED");
        System.out.println("Narrowing access modifier: COMPILE ERROR");
        System.out.println("Same return type: VALID");
        System.out.println("Covariant return type: VALID");
        System.out.println("Unrelated return type: COMPILE ERROR");
        System.out.println("Cannot override final method: COMPILE ERROR");
    }
}

