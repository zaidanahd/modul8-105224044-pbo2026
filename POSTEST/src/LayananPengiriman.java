// Abstract Class Dasar
abstract class LayananPengiriman {
    protected String noResi;
    protected double beratBarang; // dalam kg
    protected double jarakTempuh; // dalam km

    public LayananPengiriman(String noResi, double beratBarang, double jarakTempuh) {
        this.noResi = noResi;
        this.beratBarang = beratBarang;
        this.jarakTempuh = jarakTempuh;
    }

    public void cetakResi() {
        System.out.println("Nomor Resi    : " + noResi);
        System.out.println("Berat Barang  : " + beratBarang + " kg");
        System.out.println("Jarak Tempuh  : " + jarakTempuh + " km");
    }

    public abstract double hitungOngkosKirim();
}

//untuk melacak kargo yang sedang berjalan
interface LacakKargo {
    void updateStatus(String status);
    String cekLokasiTerakhir();
}

// Interface Asuransi
interface Asuransi {
    double hitungPremi(double nilaiBarang);

    default void cetakPolis() {
        System.out.println("Polis Asuransi aktif: Menanggung kehilangan dan kerusakan fisik sebesar 100% dari nilai barang.");
    }
}

// Implementasi Pengiriman Darat
class PengirimanDarat extends LayananPengiriman implements LacakKargo {
    private String jenisTruk;
    private String statusSaatIni;

    public PengirimanDarat(String noResi, double berat, double jarak, String jenisTruk) {
        super(noResi, berat, jarak);
        this.jenisTruk = jenisTruk;
        this.statusSaatIni = "Menunggu Kurir";
    }

    @Override
    public double hitungOngkosKirim() {
        double ongkos = (beratBarang * 5000) + (jarakTempuh * 2000);
        // Cek jika truk adalah Tronton (Ignore Case)
        if (jenisTruk.equalsIgnoreCase("Tronton")) {
            ongkos += 150000;
        }
        return ongkos;
    }

    @Override
    public void updateStatus(String status) {
        this.statusSaatIni = status;
    }

    @Override
    public String cekLokasiTerakhir() {
        return this.statusSaatIni;
    }
}

// Implementasi Pengiriman Udara
class PengirimanUdara extends LayananPengiriman implements LacakKargo, Asuransi {
    private String nomorPenerbangan;
    private String statusSaatIni;
    private double nilaiBarang;

    public PengirimanUdara(String noResi, double berat, double jarak, String noFlight, double nilaiBarang) {
        super(noResi, berat, jarak);
        this.nomorPenerbangan = noFlight;
        this.nilaiBarang = nilaiBarang;
        this.statusSaatIni = "Menunggu Jadwal Penerbangan";
    }

    @Override
    public double hitungOngkosKirim() {
        return (beratBarang * 25000) + (jarakTempuh * 5000);
    }

    @Override
    public double hitungPremi(double nilaiBarang) {
        return 0.03 * nilaiBarang; // Premi 3%
    }

    @Override
    public void updateStatus(String status) {
        this.statusSaatIni = status;
    }

    @Override
    public String cekLokasiTerakhir() {
        return this.statusSaatIni;
    }

    // Getter untuk nilai barang agar bisa diakses di Main saat hitung premi
    public double getNilaiBarang() {
        return nilaiBarang;
    }
}