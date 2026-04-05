public class Main {
    public static void main(String[] args) {

        System.out.println("=== Manusia ===");
        Manusia a = new Manusia("Suho", "973", true, true);
        System.out.println(a);
        System.out.println();
        Manusia b = new Manusia("Suy", "484", false, true);
        System.out.println(b);
        System.out.println();
        Manusia c = new Manusia("Chen", "562", true, false);
        System.out.println(c);
        System.out.println();

        System.out.println("=== MahasiswaFILKOM ===");
        MahasiswaFILKOM mhs1 = new MahasiswaFILKOM("255150407111001", 2.8, "Suy", "484", false, false);
        System.out.println(mhs1);
        System.out.println();
        MahasiswaFILKOM mhs2 = new MahasiswaFILKOM("255150207111002", 3.4, "Chen", "562", true, false);
        System.out.println(mhs2);
        System.out.println();
        MahasiswaFILKOM mhs3 = new MahasiswaFILKOM("255150707111003", 3.8, "Adam", "690", true, false);
        System.out.println(mhs3);
        System.out.println();

        System.out.println("=== Pekerja ===");
        Pekerja p1 = new Pekerja(1000, 2023, 4, 3, 2, "Baekhyun", "793", true, true);
        System.out.println(p1);
        System.out.println();
        Pekerja p2 = new Pekerja(1500, 2016, 6, 6, 0, "Sasa", "854", false, false);
        System.out.println(p2);
        System.out.println();
        Pekerja p3 = new Pekerja(2000, 2005, 1, 15, 10, "Suho", "973", true, true);
        System.out.println(p3);
        System.out.println();

        System.out.println("=== Manager ===");
        Manager mgr = new Manager("HRD", 7500, 2010, 6, 1, 2, "Sehun", "475", true, true);
        System.out.println(mgr);
    }
}
