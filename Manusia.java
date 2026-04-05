public class Manusia {
    private String nama;
    private boolean jenisKelamin;
    private String nik;
    private boolean menikah;

    public Manusia(String nama, String nik, boolean jenisKelamin, boolean menikah) {
        this.nama = nama;
        this.nik = nik;
        this.jenisKelamin = jenisKelamin;
        this.menikah = menikah;
    }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    public boolean getJenisKelamin() { return jenisKelamin; }
    public void setJenisKelamin(boolean jenisKelamin) { this.jenisKelamin = jenisKelamin; }
    public String getNik() { return nik; }
    public void setNik(String nik) { this.nik = nik; }
    public boolean getMenikah() { return menikah; }
    public void setMenikah(boolean menikah) { this.menikah = menikah; }

    public double getTunjangan() {
        if (menikah) {
            if (jenisKelamin) return 25;
            else return 20;
        }
        return 15;
    }

    public double getPendapatan() {
        return getTunjangan();
    }

    @Override
    public String toString() {
        String jk = jenisKelamin ? "Laki-laki" : "Perempuan";
        return "nama : " + nama + "\n" +
               "nik : " + nik + "\n" +
               "jenisKelamin : " + jk + "\n" +
               "pendapatan : " + getPendapatan();
    }
}
