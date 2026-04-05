public class MahasiswaFILKOM extends Manusia {
    private String nim;
    private double ipk;

    public MahasiswaFILKOM(String nim, double ipk, String nama, String nik, boolean jenisKelamin, boolean menikah) {
        super(nama, nik, jenisKelamin, menikah);
        this.nim = nim;
        this.ipk = ipk;
    }

    public String getNim() { return nim; }
    public void setNim(String nim) { this.nim = nim; }
    public double getIpk() { return ipk; }
    public void setIpk(double ipk) { this.ipk = ipk; }

    public String getStatus() {
        String angkatan = "20" + nim.substring(0, 2);
        char kodeProdi = nim.charAt(6);
        String prodi = "";

        if (kodeProdi == '2') prodi = "Teknik Informatika";
        else if (kodeProdi == '3') prodi = "Teknik Komputer";
        else if (kodeProdi == '4') prodi = "Sistem Informasi";
        else if (kodeProdi == '6') prodi = "Pendidikan Teknologi Informasi";
        else if (kodeProdi == '7') prodi = "Teknologi Informasi";

        return prodi + ", " + angkatan;
    }

    public double getBeasiswa() {
        if (ipk >= 3.5) return 75;
        else if (ipk >= 3.0) return 50;
        return 0;
    }

    @Override
    public double getPendapatan() {
        return super.getPendapatan() + getBeasiswa();
    }

    @Override
    public String toString() {
        return super.toString() + "\n" +
               "nim : " + nim + "\n" +
               "ipk : " + ipk + "\n" +
               "status : " + getStatus();
    }
}
