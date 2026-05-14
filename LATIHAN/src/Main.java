import java.util.ArrayList;

public class Main {
    public static void main(String[] args) throws Exception {
        ArrayList<Pembayaran> daftarTransaksi = new ArrayList<>();

        daftarTransaksi.add(new KartuKredit("Ahmad Zaidan", 500000, "4512-xxxx-xxxx-1234"));
        daftarTransaksi.add(new EWallet("Zaidan Ahmad", 150000, "081234567890"));

        System.out.println(" SISTEM TRANSAKSI DIGITAL \n");

        for (Pembayaran p : daftarTransaksi) {
            p.tampilkanDetail();

            if (p instanceof Keamanan) {
                Keamanan k = (Keamanan) p;
                
                if (k.autentikasi()) {
                    p.prosesPembayaran();
                }
            }
    }
    }
}
