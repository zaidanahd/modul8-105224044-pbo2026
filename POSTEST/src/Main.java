public class Main {
    public static void main(String[] args) throws Exception {
        PengirimanDarat darat = new PengirimanDarat("DRT-001", 50, 100, "Tronton");
        PengirimanUdara udara = new PengirimanUdara("UDR-999", 10, 800, "GA-123", 5000000);

        //Update Status Lokasi
        darat.updateStatus("Sedang di jalan tol Cipali");
        udara.updateStatus("Transit di Bandara Soekarno-Hatta");

        //Array Polymorphism
        LayananPengiriman[] daftarPengiriman = {darat, udara};

        System.out.println("LOGISTIK-PRO: SISTEM OPERASIONAL\n");

        for (LayananPengiriman layanan : daftarPengiriman) {
            layanan.cetakResi();
            
            //untuk cek lokasi
            if (layanan instanceof LacakKargo) {
                LacakKargo lk = (LacakKargo) layanan;
                System.out.println("Status Terakhir: " + lk.cekLokasiTerakhir());
            }

            double totalTagihan = layanan.hitungOngkosKirim();
            System.out.println("Ongkos Dasar  : Rp" + totalTagihan);

            // Cek Fasilitas Asuransi pakai instanceof
            if (layanan instanceof Asuransi) {
                Asuransi asuransi = (Asuransi) layanan;
                System.out.println("--- FASILITAS ASURANSI DETECTED ---");
                asuransi.cetakPolis();
                
                // Hitung premi 
                double premi = 0;
                if (layanan instanceof PengirimanUdara) {
                    premi = asuransi.hitungPremi(((PengirimanUdara) layanan).getNilaiBarang());
                }
                
                System.out.println("Biaya Premi   : Rp" + premi);
                totalTagihan += premi;
            }

            System.out.println("TOTAL TAGIHAN : Rp" + totalTagihan);
        }
    }

}
