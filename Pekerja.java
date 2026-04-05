import java.time.LocalDate;

public class Pekerja extends Manusia {
    protected double gaji;
    protected LocalDate tahunMasuk;
    protected int jumlahAnak;

    public Pekerja(double gaji, int tahun, int bulan, int tanggal, int jumlahAnak,
                   String nama, String nik, boolean jenisKelamin, boolean menikah) {
        super(nama, nik, jenisKelamin, menikah);
        this.gaji = gaji;
        this.tahunMasuk = LocalDate.of(tahun, bulan, tanggal);
        this.jumlahAnak = jumlahAnak;
    }

    public double getGaji() { return gaji; }
    public void setGaji(double gaji) { this.gaji = gaji; }
    public LocalDate getTahunMasuk() { return tahunMasuk; }
    public void setTahunMasuk(LocalDate tahunMasuk) { this.tahunMasuk = tahunMasuk; }
    public int getJumlahAnak() { return jumlahAnak; }
    public void setJumlahAnak(int jumlahAnak) { this.jumlahAnak = jumlahAnak; }

    public double getBonus() {
        int lamaKerja = 2025 - tahunMasuk.getYear();
        if (lamaKerja > 10) return gaji * 0.15;
        else if (lamaKerja > 5) return gaji * 0.10;
        else return gaji * 0.05;
    }

    @Override
    public double getTunjangan() {
        return super.getTunjangan() + (jumlahAnak * 20);
    }

    @Override
    public double getPendapatan() {
        return gaji + getBonus() + getTunjangan();
    }

    @Override
    public String toString() {
        return super.toString() + "\n" +
               "tahun masuk : " + tahunMasuk.getDayOfMonth() + " " + tahunMasuk.getMonthValue() + " " + tahunMasuk.getYear() + "\n" +
               "jumlah anak : " + jumlahAnak + "\n" +
               "gaji : " + gaji;
    }
}
